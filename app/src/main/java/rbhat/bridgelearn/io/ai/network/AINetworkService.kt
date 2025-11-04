package rbhat.bridgelearn.io.ai.network

import android.util.Log
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONArray
import org.json.JSONObject
import rbhat.bridgelearn.io.ai.models.AIResponse
import java.io.BufferedReader
import java.io.InputStreamReader
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

class AINetworkService {
    
    companion object {
        // New Hugging Face OpenAI-compatible endpoint
        private const val HF_CHAT_URL = "https://router.huggingface.co/v1/chat/completions"
        
        // Using a good model for educational content
        private const val MODEL = "openai/gpt-oss-safeguard-20b:groq"
        
        // Hugging Face API key loaded from secure configuration
        private val API_KEY = rbhat.bridgelearn.io.BuildConfig.HF_API_KEY
        
        private const val TAG = "🤖 AINetworkService"
    }
    
    // Debug function to test API connectivity
    suspend fun testHuggingFaceConnection(): String {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Testing HF connection...")
                
                val url = URL(HF_CHAT_URL)
                val connection = url.openConnection() as HttpURLConnection
                
                connection.requestMethod = "POST"
                connection.setRequestProperty("Authorization", "Bearer $API_KEY")
                connection.setRequestProperty("Content-Type", "application/json")
                connection.connectTimeout = 10000
                connection.readTimeout = 15000
                connection.doOutput = true
                
                val testBody = JSONObject().apply {
                    put("model", MODEL)
                    put("messages", JSONArray().apply {
                        put(JSONObject().apply {
                            put("role", "user")
                            put("content", "Hello, how are you?")
                        })
                    })
                    put("max_tokens", 30)
                }
                
                val writer = OutputStreamWriter(connection.outputStream)
                writer.write(testBody.toString())
                writer.flush()
                writer.close()
                
                val responseCode = connection.responseCode
                val reader = if (responseCode == 200) {
                    BufferedReader(InputStreamReader(connection.inputStream))
                } else {
                    BufferedReader(InputStreamReader(connection.errorStream))
                }
                
                val response = reader.readText()
                reader.close()
                
                val shortResponse = if (response.length > 300) {
                    response.take(300) + "..."
                } else {
                    response
                }
                
                "API Test Result:\nStatus: $responseCode\nResponse: $shortResponse"
                
            } catch (e: Exception) {
                "Test failed: ${e.message}"
            }
        }
    }
    
    suspend fun generateResponse(prompt: String, context: String = ""): AIResponse {
        return withContext(Dispatchers.IO) {
            try {
                Log.d(TAG, "Starting AI request")
                
                // Focus on Hugging Face API first
                if (API_KEY != "hf_your_api_key_here" && API_KEY.isNotBlank()) {
                    Log.d(TAG, "Trying Hugging Face API")
                    val hfResponse = tryHuggingFaceAPI(prompt, context)
                    if (hfResponse != null) {
                        Log.d(TAG, "✅ Got AI response")
                        return@withContext hfResponse
                    } else {
                        Log.d(TAG, "API failed, using local response")
                    }
                } else {
                    Log.d(TAG, "No API key, using local response")
                }
                
                // Fallback to enhanced local response
                Log.d(TAG, "Using local AI response")
                return@withContext generateEnhancedLocalResponse(prompt, context)
                
            } catch (e: Exception) {
                Log.e(TAG, "Network error: ${e.message}", e)
                generateLocalResponse(prompt, context, "I'm having trouble connecting right now, but I can still help:")
            }
        }
    }
    

    
    private suspend fun tryHuggingFaceAPI(prompt: String, context: String): AIResponse? {
        return try {
            Log.d(TAG, "Calling HF Chat API")
            
            val url = URL(HF_CHAT_URL)
            val connection = url.openConnection() as HttpURLConnection
            
            connection.requestMethod = "POST"
            connection.setRequestProperty("Authorization", "Bearer $API_KEY")
            connection.setRequestProperty("Content-Type", "application/json")
            connection.setRequestProperty("User-Agent", "BridgeLearn-Android-App/1.0")
            connection.connectTimeout = 15000
            connection.readTimeout = 20000
            connection.doOutput = true
            
            // OpenAI-compatible format for chat completions
            val requestBody = JSONObject().apply {
                put("model", MODEL)
                put("messages", JSONArray().apply {
                    put(JSONObject().apply {
                        put("role", "system")
                        put("content", "You are a helpful educational AI assistant for 7th grade students. Give clear, concise explanations in 2-3 sentences using plain text only. Be encouraging and age-appropriate. Do not use markdown formatting, asterisks, or special characters.")
                    })
                    put(JSONObject().apply {
                        put("role", "user")
                        put("content", prompt)
                    })
                })
                put("max_tokens", 300) // Allow longer responses
                put("temperature", 0.6) // More focused responses
            }
            
            Log.d(TAG, "Sending request to model: $MODEL")
            
            val writer = OutputStreamWriter(connection.outputStream)
            writer.write(requestBody.toString())
            writer.flush()
            writer.close()
            
            val responseCode = connection.responseCode
            Log.d(TAG, "Response code: $responseCode")
            
            val reader = if (responseCode == 200) {
                BufferedReader(InputStreamReader(connection.inputStream))
            } else {
                BufferedReader(InputStreamReader(connection.errorStream))
            }
            
            val response = reader.readText()
            reader.close()
            
            // Only log first 200 characters of response to avoid spam
            val shortResponse = if (response.length > 200) {
                response.take(200) + "..."
            } else {
                response
            }
            Log.d(TAG, "Response: $shortResponse")
            
            when (responseCode) {
                200 -> {
                    val parsedResponse = parseOpenAIChatResponse(response, prompt)
                    Log.d(TAG, "✅ Successfully parsed AI response")
                    parsedResponse
                }
                401 -> {
                    Log.e(TAG, "Invalid API key")
                    null
                }
                429 -> {
                    Log.w(TAG, "Rate limit exceeded")
                    null
                }
                503 -> {
                    Log.w(TAG, "Service unavailable")
                    null
                }
                else -> {
                    Log.e(TAG, "API error: $responseCode")
                    null
                }
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "API call failed: ${e.message}")
            null
        }
    }
    

    
    private fun parseOpenAIChatResponse(response: String, originalPrompt: String): AIResponse {
        return try {
            val jsonObject = JSONObject(response)
            val choices = jsonObject.getJSONArray("choices")
            
            if (choices.length() > 0) {
                val firstChoice = choices.getJSONObject(0)
                
                // Check if response was truncated
                if (firstChoice.has("finish_reason")) {
                    val finishReason = firstChoice.getString("finish_reason")
                    Log.d(TAG, "Finish reason: $finishReason")
                    if (finishReason == "length") {
                        Log.w(TAG, "Response was truncated due to length limit")
                    }
                }
                
                val message = firstChoice.getJSONObject("message")
                val content = message.getString("content").trim()
                
                Log.d(TAG, "Raw content length: ${content.length}")
                Log.d(TAG, "Raw content: ${content.take(100)}...")
                
                // Clean up the content and remove markdown formatting
                val cleanContent = cleanMarkdownFormatting(content)
                
                Log.d(TAG, "Clean content length: ${cleanContent.length}")
                Log.d(TAG, "✅ Got AI response: ${cleanContent.take(50)}...")
                
                // Check if response seems incomplete (ends abruptly)
                val finalContent = if (cleanContent.isNotEmpty() && 
                    !cleanContent.endsWith(".") && 
                    !cleanContent.endsWith("!") && 
                    !cleanContent.endsWith("?") &&
                    cleanContent.length > 50) {
                    "$cleanContent..." // Add ellipsis to indicate continuation
                } else {
                    cleanContent
                }
                
                AIResponse(
                    message = finalContent,
                    confidence = 0.95f,
                    sources = listOf("AI Assistant"),
                    suggestedActions = generateSuggestedActions(originalPrompt),
                    relatedTopics = generateRelatedTopics(originalPrompt)
                )
            } else {
                throw Exception("No response choices available")
            }
            
        } catch (e: Exception) {
            Log.e(TAG, "Failed to parse AI response: ${e.message}")
            throw e
        }
    }
    
    // Keep the old parser as backup
    private fun parseHuggingFaceResponse(response: String, originalPrompt: String): AIResponse {
        return try {
            Log.d(TAG, "🔍 Parsing HF response: $response")
            
            // Handle different response formats from Hugging Face
            val cleanResponse = when {
                response.startsWith("[") -> {
                    // Array format: [{"generated_text": "..."}]
                    val jsonArray = JSONArray(response)
                    if (jsonArray.length() > 0) {
                        val firstResult = jsonArray.getJSONObject(0)
                        when {
                            firstResult.has("generated_text") -> {
                                val fullText = firstResult.getString("generated_text")
                                // Remove the original prompt if it's included
                                val cleanText = if (fullText.startsWith(originalPrompt)) {
                                    fullText.substring(originalPrompt.length).trim()
                                } else {
                                    fullText.trim()
                                }
                                cleanText
                            }
                            firstResult.has("text") -> {
                                firstResult.getString("text").trim()
                            }
                            else -> {
                                Log.w(TAG, "Unknown response format in array: $firstResult")
                                ""
                            }
                        }
                    } else {
                        Log.w(TAG, "Empty array response")
                        ""
                    }
                }
                response.startsWith("{") -> {
                    // Object format: {"generated_text": "..."}
                    val jsonObject = JSONObject(response)
                    when {
                        jsonObject.has("generated_text") -> {
                            val fullText = jsonObject.getString("generated_text")
                            if (fullText.startsWith(originalPrompt)) {
                                fullText.substring(originalPrompt.length).trim()
                            } else {
                                fullText.trim()
                            }
                        }
                        jsonObject.has("text") -> {
                            jsonObject.getString("text").trim()
                        }
                        jsonObject.has("error") -> {
                            Log.e(TAG, "HF API returned error: ${jsonObject.getString("error")}")
                            ""
                        }
                        else -> {
                            Log.w(TAG, "Unknown response format in object: $jsonObject")
                            ""
                        }
                    }
                }
                else -> {
                    // Plain text response (unlikely but possible)
                    response.trim()
                }
            }
            
            // Validate the response
            val finalResponse = if (cleanResponse.isNotEmpty() && cleanResponse.length > 5) {
                // Clean up common artifacts
                cleanResponse
                    .replace(Regex("^[\\s\\n]+"), "") // Remove leading whitespace
                    .replace(Regex("[\\s\\n]+$"), "") // Remove trailing whitespace
                    .replace(Regex("\\n{3,}"), "\n\n") // Replace multiple newlines
                    .takeIf { it.isNotBlank() } ?: "I understand your question. Let me help you with that."
            } else {
                Log.w(TAG, "Response too short or empty: '$cleanResponse'")
                "I understand your question about ${extractSubject(originalPrompt)}. Let me provide you with a helpful response!"
            }
            
            Log.d(TAG, "✅ Final parsed response: $finalResponse")
            
            AIResponse(
                message = "🤖 AI Response: $finalResponse", // Mark as AI response
                confidence = 0.95f,
                sources = listOf("Hugging Face AI", "DialoGPT Model"),
                suggestedActions = generateSuggestedActions(originalPrompt),
                relatedTopics = generateRelatedTopics(originalPrompt)
            )
        } catch (e: Exception) {
            Log.e(TAG, "💥 Error parsing HF response: ${e.message}", e)
            throw e // Re-throw to trigger fallback
        }
    }
    
    private fun extractSubject(prompt: String): String {
        return when {
            prompt.contains("physics", ignoreCase = true) -> "physics"
            prompt.contains("chemistry", ignoreCase = true) -> "chemistry"
            prompt.contains("biology", ignoreCase = true) -> "biology"
            prompt.contains("computer", ignoreCase = true) -> "computer science"
            else -> "learning"
        }
    }
    
    private fun cleanMarkdownFormatting(text: String): String {
        var cleanText = text
        
        try {
            cleanText = cleanText
                // Remove bold formatting (be more careful with asterisks)
                .replace(Regex("\\*\\*([^*]+)\\*\\*"), "$1")
                .replace(Regex("__([^_]+)__"), "$1")
                
                // Remove italic formatting (only if clearly markdown)
                .replace(Regex("\\*([^*\\s][^*]*[^*\\s])\\*"), "$1")
                .replace(Regex("_([^_\\s][^_]*[^_\\s])_"), "$1")
                
                // Remove spoiler tags
                .replace(Regex("\\|\\|([^|]+)\\|\\|"), "$1")
                
                // Remove strikethrough
                .replace(Regex("~~([^~]+)~~"), "$1")
                
                // Remove inline code (but preserve content)
                .replace(Regex("`([^`]+)`"), "$1")
                
                // Remove headers (# symbols)
                .replace(Regex("^#{1,6}\\s*", RegexOption.MULTILINE), "")
                
                // Clean up bullet points
                .replace(Regex("^\\s*[-*+]\\s+", RegexOption.MULTILINE), "• ")
                .replace(Regex("^\\s*\\d+\\.\\s+", RegexOption.MULTILINE), "")
                
                // Remove links but keep the text
                .replace(Regex("\\[([^\\]]+)\\]\\([^)]+\\)"), "$1")
                
                // Clean up excessive whitespace (but preserve structure)
                .replace(Regex("\\n{3,}"), "\n\n")
                .replace(Regex("[ \\t]{2,}"), " ")
                
                .trim()
                
        } catch (e: Exception) {
            Log.w(TAG, "Error cleaning markdown, returning original text: ${e.message}")
            // If cleaning fails, return original text
            return text.trim()
        }
        
        // Ensure we didn't accidentally remove all content
        return if (cleanText.isBlank() || cleanText.length < text.length / 3) {
            Log.w(TAG, "Cleaning removed too much content, returning original")
            text.trim()
        } else {
            cleanText
        }
    }
    
    private fun generateLocalResponse(prompt: String, context: String, prefix: String = ""): AIResponse {
        val response = when {
            prompt.contains("physics", ignoreCase = true) -> {
                "Physics is fascinating! I can help you understand concepts like forces, energy, motion, and more. What specific physics topic would you like to explore?"
            }
            prompt.contains("chemistry", ignoreCase = true) -> {
                "Chemistry is all about understanding matter and reactions! I can help with topics like atomic structure, chemical bonds, reactions, and the periodic table. What would you like to learn?"
            }
            prompt.contains("biology", ignoreCase = true) -> {
                "Biology is the study of life! I can help you understand cells, genetics, human body systems, ecology, and evolution. What biology topic interests you?"
            }
            prompt.contains("computer", ignoreCase = true) || prompt.contains("programming", ignoreCase = true) -> {
                "Computer science and programming are exciting fields! I can help with programming basics, algorithms, data structures, and computer systems. What would you like to learn?"
            }
            prompt.contains("quiz", ignoreCase = true) -> {
                "I can help you prepare for quizzes! I can explain concepts, provide study tips, and help you understand difficult topics. What subject quiz are you preparing for?"
            }
            prompt.contains("study", ignoreCase = true) || prompt.contains("learn", ignoreCase = true) -> {
                "Great question about studying! Here are some effective study strategies: 1) Break topics into smaller chunks, 2) Practice active recall, 3) Use spaced repetition, 4) Take regular breaks. What specific study challenge are you facing?"
            }
            else -> {
                "I'm here to help you learn! I can assist with Physics, Chemistry, Biology, Computer Science, study strategies, and quiz preparation. What would you like to explore today?"
            }
        }
        
        return AIResponse(
            message = if (prefix.isNotEmpty()) "$prefix\n\n$response" else response,
            confidence = 0.85f,
            sources = listOf("BridgeLearn Knowledge Base"),
            suggestedActions = generateSuggestedActions(prompt),
            relatedTopics = generateRelatedTopics(prompt)
        )
    }
    
    private fun generateEnhancedLocalResponse(prompt: String, context: String): AIResponse {
        val response = when {
            // Physics responses
            prompt.contains("newton", ignoreCase = true) || prompt.contains("force", ignoreCase = true) -> {
                "Newton's laws are fundamental to understanding motion! The first law states that objects at rest stay at rest unless acted upon by a force. The second law gives us F=ma, showing how force relates to acceleration. The third law tells us that for every action, there's an equal and opposite reaction. Would you like me to explain any of these with examples?"
            }
            prompt.contains("energy", ignoreCase = true) -> {
                "Energy is the ability to do work! There are two main types: kinetic energy (energy of motion) and potential energy (stored energy). The law of conservation of energy tells us that energy cannot be created or destroyed, only transformed from one type to another. Think of a roller coaster - at the top it has potential energy, which converts to kinetic energy as it goes down!"
            }
            prompt.contains("gravity", ignoreCase = true) -> {
                "Gravity is the force that attracts objects toward each other! On Earth, gravity pulls everything toward the center at 9.8 m/s². This is why objects fall down and why we stay on the ground. The strength of gravity depends on the mass of objects and the distance between them. Fun fact: you weigh slightly less on a mountain top than at sea level!"
            }
            
            // Chemistry responses
            prompt.contains("atom", ignoreCase = true) || prompt.contains("element", ignoreCase = true) -> {
                "Atoms are the building blocks of everything around us! Each atom has a nucleus (containing protons and neutrons) surrounded by electrons. The number of protons determines what element it is. For example, hydrogen has 1 proton, carbon has 6, and oxygen has 8. When atoms bond together, they form molecules like water (H₂O)!"
            }
            prompt.contains("periodic table", ignoreCase = true) -> {
                "The periodic table is like a map of all known elements! It's organized by atomic number (number of protons). Elements in the same column (group) have similar properties. For instance, all noble gases (like helium and neon) are in the rightmost column and don't react easily with other elements. It's a powerful tool for predicting how elements will behave!"
            }
            prompt.contains("chemical reaction", ignoreCase = true) || prompt.contains("reaction", ignoreCase = true) -> {
                "Chemical reactions happen when atoms rearrange to form new substances! The reactants (starting materials) transform into products (new substances). For example, when hydrogen and oxygen react, they form water: 2H₂ + O₂ → 2H₂O. The atoms aren't destroyed - they just rearrange into new combinations!"
            }
            
            // Biology responses
            prompt.contains("cell", ignoreCase = true) -> {
                "Cells are the basic units of life! All living things are made of cells. Plant cells have a cell wall and chloroplasts for photosynthesis, while animal cells have different organelles. The nucleus controls the cell, mitochondria provide energy, and the cell membrane controls what goes in and out. It's like a tiny factory with different departments!"
            }
            prompt.contains("photosynthesis", ignoreCase = true) -> {
                "Photosynthesis is how plants make their own food using sunlight! The equation is: 6CO₂ + 6H₂O + light energy → C₆H₁₂O₆ + 6O₂. Plants take in carbon dioxide and water, use sunlight energy, and produce glucose (sugar) and oxygen. This process happens in chloroplasts and is why plants are green!"
            }
            prompt.contains("dna", ignoreCase = true) || prompt.contains("genetic", ignoreCase = true) -> {
                "DNA is like the instruction manual for life! It's made of four bases (A, T, G, C) that pair up in a double helix structure. DNA contains genes, which are instructions for making proteins. Every cell in your body has the same DNA, but different genes are 'turned on' in different cell types. That's how a heart cell knows to be different from a brain cell!"
            }
            
            // Computer Science responses
            prompt.contains("algorithm", ignoreCase = true) -> {
                "An algorithm is a step-by-step set of instructions to solve a problem! Think of it like a recipe - you follow specific steps in order to get the desired result. Algorithms are everywhere: GPS uses algorithms to find the shortest route, search engines use them to find relevant websites, and even simple tasks like sorting a list use algorithms!"
            }
            prompt.contains("binary", ignoreCase = true) -> {
                "Binary is the language computers use - just 0s and 1s! Each digit represents a power of 2. For example, 1011 in binary equals 8+0+2+1 = 11 in decimal. Computers use binary because they work with electrical signals - 0 means 'off' and 1 means 'on'. Everything you see on a computer screen is ultimately made of millions of these 0s and 1s!"
            }
            prompt.contains("programming", ignoreCase = true) || prompt.contains("code", ignoreCase = true) -> {
                "Programming is like giving instructions to a computer! You write code using a programming language (like Python, Java, or JavaScript) to tell the computer what to do. Programs are made of variables (to store data), functions (to perform tasks), and logic (to make decisions). It's creative problem-solving - breaking big problems into smaller, manageable steps!"
            }
            
            // Study and learning responses
            prompt.contains("study", ignoreCase = true) || prompt.contains("learn", ignoreCase = true) -> {
                "Great question about learning! Here are some proven study techniques: 1) Active recall - test yourself instead of just re-reading, 2) Spaced repetition - review material at increasing intervals, 3) The Feynman technique - explain concepts in simple terms, 4) Practice problems - apply what you've learned. Remember, understanding is more important than memorizing!"
            }
            prompt.contains("memory", ignoreCase = true) || prompt.contains("remember", ignoreCase = true) -> {
                "Memory works best when you make connections! Try these techniques: create mental images, use acronyms or rhymes, connect new information to what you already know, and practice retrieval (testing yourself). Sleep is also crucial - your brain consolidates memories while you sleep. Regular review is better than cramming!"
            }
            
            // General encouraging responses
            else -> {
                val subjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
                val randomSubject = subjects.random()
                "That's a great question! I'm here to help you learn about $randomSubject and other subjects. I can explain concepts, help with homework, provide study tips, and guide you through practice problems. What specific topic would you like to explore? Feel free to ask about anything you're curious about!"
            }
        }
        
        return AIResponse(
            message = response,
            confidence = 0.92f,
            sources = listOf("BridgeLearn AI Assistant", "Educational Knowledge Base"),
            suggestedActions = generateSuggestedActions(prompt),
            relatedTopics = generateRelatedTopics(prompt)
        )
    }
    
    private fun formatPromptForEducation(prompt: String, context: String): String {
        val educationalContext = """
            You are an educational AI assistant helping students learn Physics, Chemistry, Biology, and Computer Science.
            Provide clear, helpful, and encouraging responses. Keep answers concise but informative.
            Context: $context
            Student question: $prompt
            Response:
        """.trimIndent()
        
        return educationalContext
    }
    
    private fun generateSuggestedActions(prompt: String): List<String> {
        return when {
            prompt.contains("physics", ignoreCase = true) -> listOf(
                "Try a physics simulation",
                "Take a physics quiz",
                "Read about forces and motion"
            )
            prompt.contains("chemistry", ignoreCase = true) -> listOf(
                "Explore the periodic table",
                "Try chemical bonding simulation",
                "Take a chemistry quiz"
            )
            prompt.contains("biology", ignoreCase = true) -> listOf(
                "Explore cell structure simulation",
                "Read about human body systems",
                "Take a biology quiz"
            )
            prompt.contains("computer", ignoreCase = true) -> listOf(
                "Try binary converter tool",
                "Read programming basics",
                "Practice coding concepts"
            )
            else -> listOf(
                "Explore learning content",
                "Take a practice quiz",
                "Visit the community section"
            )
        }
    }
    
    private fun generateRelatedTopics(prompt: String): List<String> {
        return when {
            prompt.contains("physics", ignoreCase = true) -> listOf(
                "Forces and Motion", "Energy Conservation", "Newton's Laws"
            )
            prompt.contains("chemistry", ignoreCase = true) -> listOf(
                "Periodic Table", "Chemical Bonding", "Acid-Base Reactions"
            )
            prompt.contains("biology", ignoreCase = true) -> listOf(
                "Cell Biology", "Human Body Systems", "Genetics"
            )
            prompt.contains("computer", ignoreCase = true) -> listOf(
                "Programming Basics", "Binary Systems", "Algorithms"
            )
            else -> listOf(
                "Study Strategies", "Learning Techniques", "Academic Success"
            )
        }
    }
}
