package rbhat.bridgelearn.io.ai.engine

import android.content.Context
import rbhat.bridgelearn.io.ai.models.AIResponse
import rbhat.bridgelearn.io.data.state.ChatContext
import rbhat.bridgelearn.io.data.repository.QuizRepository
import rbhat.bridgelearn.io.data.repository.QuizStatsRepository

class ChatEngine(private val context: Context) {
    
    private val quizRepository = QuizRepository()
    private val quizStatsRepository = QuizStatsRepository(context)
    
    // Comprehensive educational responses
    private val responses = mapOf(
        // Physics
        "force" to AIResponse(
            message = "Force is a push or pull that can change an object's motion. It's measured in Newtons (N). Newton's laws describe how forces affect motion.",
            confidence = 0.9f,
            sources = listOf("Newton's Laws of Motion"),
            suggestedActions = listOf("Take the Forces and Motion quiz", "Try the Pendulum simulation"),
            relatedTopics = listOf("Motion", "Acceleration", "Newton's Laws")
        ),
        
        "energy" to AIResponse(
            message = "Energy is the ability to do work. There are many forms: kinetic (motion), potential (position), thermal (heat), and more. Energy cannot be created or destroyed, only transformed.",
            confidence = 0.9f,
            sources = listOf("Conservation of Energy"),
            suggestedActions = listOf("Explore Energy Conservation simulation", "Take Energy and Work quiz"),
            relatedTopics = listOf("Work", "Power", "Conservation Laws")
        ),
        
        // Chemistry
        "atom" to AIResponse(
            message = "An atom is the smallest unit of matter that retains the properties of an element. It consists of protons, neutrons (in the nucleus), and electrons (orbiting the nucleus).",
            confidence = 0.95f,
            sources = listOf("Atomic Theory"),
            suggestedActions = listOf("Study the Periodic Table", "Take Atomic Structure quiz"),
            relatedTopics = listOf("Elements", "Periodic Table", "Chemical Bonding")
        ),
        
        "acid" to AIResponse(
            message = "Acids are substances that release hydrogen ions (H+) in water. They have a pH less than 7, taste sour, and can react with metals and bases.",
            confidence = 0.9f,
            sources = listOf("Acid-Base Chemistry"),
            suggestedActions = listOf("Try the Acids and Bases simulator", "Take the pH quiz"),
            relatedTopics = listOf("Bases", "pH", "Chemical Reactions")
        ),
        
        // Biology
        "cell" to AIResponse(
            message = "Cells are the basic units of life. They contain organelles like the nucleus (control center), mitochondria (powerhouse), and cell membrane (boundary).",
            confidence = 0.95f,
            sources = listOf("Cell Biology"),
            suggestedActions = listOf("Explore Cell Structure simulation", "Take Cell Biology quiz"),
            relatedTopics = listOf("Organelles", "Cell Division", "Life Processes")
        ),
        
        "dna" to AIResponse(
            message = "DNA (Deoxyribonucleic Acid) carries genetic information. It's made of four bases: A, T, G, C. DNA determines traits and is passed from parents to offspring.",
            confidence = 0.9f,
            sources = listOf("Genetics"),
            suggestedActions = listOf("Study Genetics and DNA", "Take Heredity quiz"),
            relatedTopics = listOf("Genes", "Heredity", "Chromosomes")
        ),
        
        // Computer Science
        "algorithm" to AIResponse(
            message = "An algorithm is a step-by-step procedure to solve a problem. Good algorithms are efficient, clear, and produce correct results for all valid inputs.",
            confidence = 0.9f,
            sources = listOf("Computer Science Fundamentals"),
            suggestedActions = listOf("Learn Programming Basics", "Take Algorithms quiz"),
            relatedTopics = listOf("Programming", "Data Structures", "Problem Solving")
        ),
        
        "binary" to AIResponse(
            message = "Binary is the base-2 number system using only 0s and 1s. Computers use binary because electronic circuits can easily represent two states: on (1) and off (0).",
            confidence = 0.9f,
            sources = listOf("Number Systems"),
            suggestedActions = listOf("Try Binary Converter simulation", "Take Computer Basics quiz"),
            relatedTopics = listOf("Number Systems", "Computer Hardware", "Digital Logic")
        ),
        
        // App Help Responses
        "quiz" to AIResponse(
            message = "BridgeLearn has 28 quizzes across 4 subjects! Each subject has 7 quizzes with different difficulty levels. You can track your progress and get personalized recommendations based on your performance.",
            confidence = 0.95f,
            sources = listOf("App Features"),
            suggestedActions = listOf("Go to Quiz section", "Check your quiz statistics", "View AI recommendations"),
            relatedTopics = listOf("Assessment", "Progress Tracking", "Learning Analytics")
        ),
        
        "simulation" to AIResponse(
            message = "Our interactive simulations let you experiment with concepts! We have physics simulations (pendulum, springs), chemistry labs (acids & bases), biology models (cell structure), and computer science tools (binary converter).",
            confidence = 0.9f,
            sources = listOf("Interactive Learning"),
            suggestedActions = listOf("Try a simulation", "Explore different subjects", "Practice with hands-on learning"),
            relatedTopics = listOf("Interactive Learning", "Experimentation", "Visual Learning")
        ),
        
        "community" to AIResponse(
            message = "The Community section lets you discuss topics with other learners! You can ask questions, share insights, like posts, and comment on discussions. It's a great place to learn from peers.",
            confidence = 0.9f,
            sources = listOf("Social Learning"),
            suggestedActions = listOf("Visit Community section", "Ask a question", "Help other students"),
            relatedTopics = listOf("Peer Learning", "Discussion", "Collaboration")
        ),
        
        "profile" to AIResponse(
            message = "Your Profile shows your learning progress! You can see quiz statistics, completed lessons, learning streaks, and subject-wise performance. You can also toggle dark/light mode and manage your account.",
            confidence = 0.9f,
            sources = listOf("User Profile"),
            suggestedActions = listOf("Check your Profile", "Review your progress", "Update your preferences"),
            relatedTopics = listOf("Progress Tracking", "Statistics", "Account Management")
        ),
        
        "ai" to AIResponse(
            message = "I'm your AI learning assistant! I analyze your quiz performance to give personalized recommendations, answer questions about subjects, help with app features, and provide study tips. I learn from your progress to help you succeed!",
            confidence = 0.95f,
            sources = listOf("AI Assistant"),
            suggestedActions = listOf("Ask me about any subject", "Get personalized recommendations", "Ask for study tips"),
            relatedTopics = listOf("Personalized Learning", "AI Recommendations", "Study Assistance")
        ),
        
        // Study Tips
        "study" to AIResponse(
            message = "Effective studying tips: 1) Take quizzes to identify weak areas, 2) Use simulations for hands-on learning, 3) Join community discussions, 4) Follow AI recommendations, 5) Study consistently with short sessions, 6) Review explanations for wrong answers.",
            confidence = 0.9f,
            sources = listOf("Learning Science"),
            suggestedActions = listOf("Create a study schedule", "Take a diagnostic quiz", "Try active learning methods"),
            relatedTopics = listOf("Study Strategies", "Learning Techniques", "Academic Success")
        ),
        
        "score" to AIResponse(
            message = "Your quiz scores help me understand your strengths and areas for improvement! Scores below 50% suggest reviewing fundamentals, 50-70% means you're progressing well, and 80%+ shows mastery. I use these to recommend personalized content.",
            confidence = 0.9f,
            sources = listOf("Learning Analytics"),
            suggestedActions = listOf("Check your Profile for detailed stats", "Take quizzes in weak areas", "Follow AI recommendations"),
            relatedTopics = listOf("Performance Analysis", "Progress Tracking", "Personalized Learning")
        )
    )
    
    fun processQuery(query: String, userId: String? = null, chatContext: ChatContext = ChatContext.GENERAL): AIResponse {
        val lowercaseQuery = query.lowercase()
        
        // Context-aware processing
        return when {
            // Quiz-specific help
            isQuizQuestion(lowercaseQuery) -> handleQuizQuestion(lowercaseQuery, userId)
            
            // App feature questions
            isAppFeatureQuestion(lowercaseQuery) -> handleAppFeatureQuestion(lowercaseQuery)
            
            // Subject-specific questions
            isSubjectQuestion(lowercaseQuery) -> handleSubjectQuestion(lowercaseQuery)
            
            // Study tips and strategies
            isStudyTipQuestion(lowercaseQuery) -> handleStudyTipQuestion(lowercaseQuery)
            
            // Personal progress questions
            isProgressQuestion(lowercaseQuery) -> handleProgressQuestion(lowercaseQuery, userId)
            
            // Find matching educational content
            else -> {
                val matchingResponse = responses.entries.find { (keyword, _) ->
                    lowercaseQuery.contains(keyword)
                }?.value
                
                matchingResponse ?: generateGenericResponse(query)
            }
        }
    }
    
    private fun isQuizQuestion(query: String): Boolean {
        return query.contains("quiz") || query.contains("test") || query.contains("question") || 
               query.contains("answer") || query.contains("score") || query.contains("wrong")
    }
    
    private fun isAppFeatureQuestion(query: String): Boolean {
        return query.contains("how to") || query.contains("where is") || query.contains("how do i") ||
               query.contains("feature") || query.contains("section") || query.contains("navigate")
    }
    
    private fun isSubjectQuestion(query: String): Boolean {
        val subjects = listOf("physics", "chemistry", "biology", "computer", "science", "math")
        return subjects.any { query.contains(it) }
    }
    
    private fun isStudyTipQuestion(query: String): Boolean {
        return query.contains("study") || query.contains("learn") || query.contains("improve") ||
               query.contains("better") || query.contains("tips") || query.contains("strategy")
    }
    
    private fun isProgressQuestion(query: String): Boolean {
        return query.contains("progress") || query.contains("stats") || query.contains("performance") ||
               query.contains("how am i doing") || query.contains("my score")
    }
    
    private fun handleQuizQuestion(query: String, userId: String?): AIResponse {
        return when {
            query.contains("wrong") || query.contains("incorrect") -> AIResponse(
                message = "When you get a question wrong, read the explanation carefully! It shows why the correct answer is right. Then try similar questions or review the topic. I can recommend specific content based on your weak areas.",
                confidence = 0.9f,
                suggestedActions = listOf("Review explanations", "Take related quizzes", "Check AI recommendations"),
                relatedTopics = listOf("Learning from Mistakes", "Concept Review", "Targeted Practice")
            )
            
            query.contains("improve") || query.contains("better score") -> AIResponse(
                message = "To improve quiz scores: 1) Review explanations for wrong answers, 2) Study recommended content, 3) Take practice quizzes, 4) Use simulations for hands-on learning, 5) Join community discussions for peer help.",
                confidence = 0.9f,
                suggestedActions = listOf("Follow AI recommendations", "Practice with simulations", "Study weak topics"),
                relatedTopics = listOf("Score Improvement", "Targeted Learning", "Practice Strategies")
            )
            
            else -> AIResponse(
                message = "I can help with quiz strategies! Take quizzes to identify knowledge gaps, review explanations for wrong answers, and follow my personalized recommendations. What specific quiz topic would you like help with?",
                confidence = 0.8f,
                suggestedActions = listOf("Take a diagnostic quiz", "Ask about specific topics", "Check your progress"),
                relatedTopics = listOf("Quiz Strategy", "Assessment", "Learning Support")
            )
        }
    }
    
    private fun handleAppFeatureQuestion(query: String): AIResponse {
        return when {
            query.contains("community") -> responses["community"]!!
            query.contains("simulation") -> responses["simulation"]!!
            query.contains("profile") -> responses["profile"]!!
            query.contains("quiz") -> responses["quiz"]!!
            
            else -> AIResponse(
                message = "BridgeLearn has 5 main sections: Home (overview & AI recommendations), Quiz (28 quizzes across 4 subjects), Learn (readings, simulations, videos), Community (discussions with peers), and Profile (your progress & settings). What would you like to know about?",
                confidence = 0.9f,
                suggestedActions = listOf("Explore each section", "Ask about specific features", "Check the navigation bar"),
                relatedTopics = listOf("App Navigation", "Features Overview", "Getting Started")
            )
        }
    }
    
    private fun handleSubjectQuestion(query: String): AIResponse {
        val subject = when {
            query.contains("physics") -> "Physics"
            query.contains("chemistry") -> "Chemistry"
            query.contains("biology") -> "Biology"
            query.contains("computer") -> "Computer Science"
            else -> "Science"
        }
        
        return AIResponse(
            message = "$subject is fascinating! We have comprehensive content including quizzes, interactive simulations, readings, and videos. Each subject has 7 quizzes from beginner to advanced levels. What specific $subject topic interests you?",
            confidence = 0.8f,
            suggestedActions = listOf("Take a $subject quiz", "Try $subject simulations", "Explore $subject topics"),
            relatedTopics = listOf("$subject Fundamentals", "Interactive Learning", "Subject Mastery")
        )
    }
    
    private fun handleStudyTipQuestion(query: String): AIResponse {
        return responses["study"] ?: AIResponse(
            message = "Great question about studying! Effective learning involves active engagement. Use our quizzes for self-assessment, simulations for hands-on practice, and community discussions for peer learning. I'll give you personalized recommendations based on your progress!",
            confidence = 0.8f,
            suggestedActions = listOf("Take a diagnostic quiz", "Try interactive simulations", "Join community discussions"),
            relatedTopics = listOf("Study Strategies", "Active Learning", "Personalized Education")
        )
    }
    
    private fun handleProgressQuestion(query: String, userId: String?): AIResponse {
        return if (userId != null) {
            val stats = quizStatsRepository.getDetailedStats(userId)
            AIResponse(
                message = "You've taken ${stats.totalQuizzes} quizzes with an average score of ${stats.averageScore.toInt()}%! You have a ${stats.learningStreak}-day learning streak and completed ${stats.completedLessons} lessons. Check your Profile for detailed subject-wise stats!",
                confidence = 0.95f,
                suggestedActions = listOf("View detailed stats in Profile", "Take more quizzes", "Follow AI recommendations"),
                relatedTopics = listOf("Progress Tracking", "Performance Analysis", "Learning Goals")
            )
        } else {
            AIResponse(
                message = "Your progress is tracked in the Profile section! You can see quiz statistics, learning streaks, completed lessons, and subject-wise performance. Take quizzes to start building your learning profile!",
                confidence = 0.8f,
                suggestedActions = listOf("Check your Profile", "Take some quizzes", "Set learning goals"),
                relatedTopics = listOf("Progress Tracking", "Learning Analytics", "Goal Setting")
            )
        }
    }
    
    private fun generateGenericResponse(query: String): AIResponse {
        return when {
            query.contains("help", ignoreCase = true) -> AIResponse(
                message = "I'm here to help you learn! You can ask me about physics, chemistry, biology, or computer science topics. Try asking about forces, atoms, cells, or algorithms!",
                confidence = 0.8f,
                suggestedActions = listOf("Take a quiz to get personalized recommendations", "Explore simulations"),
                relatedTopics = listOf("Physics", "Chemistry", "Biology", "Computer Science")
            )
            
            query.contains("quiz", ignoreCase = true) -> AIResponse(
                message = "Quizzes are a great way to test your knowledge! We have quizzes in Physics, Chemistry, Biology, and Computer Science with different difficulty levels.",
                confidence = 0.8f,
                suggestedActions = listOf("Go to Quiz section", "Check your quiz statistics"),
                relatedTopics = listOf("Assessment", "Learning Progress", "Knowledge Testing")
            )
            
            query.contains("study", ignoreCase = true) -> AIResponse(
                message = "Effective studying involves active learning! Try our simulations, take quizzes, and review topics where you scored lower. Consistent practice is key!",
                confidence = 0.7f,
                suggestedActions = listOf("Create a study plan", "Review weak topics", "Practice with simulations"),
                relatedTopics = listOf("Study Techniques", "Learning Strategies", "Time Management")
            )
            
            else -> AIResponse(
                message = "I'd love to help you learn! Could you ask about a specific topic in physics, chemistry, biology, or computer science? For example, try asking about 'What is force?' or 'How do cells work?'",
                confidence = 0.6f,
                suggestedActions = listOf("Browse learning topics", "Take a subject quiz", "Try a simulation"),
                relatedTopics = listOf("Physics", "Chemistry", "Biology", "Computer Science")
            )
        }
    }
    
    fun getSuggestedQuestions(): List<String> {
        return listOf(
            // Subject questions
            "What is force?",
            "How do atoms work?",
            "What is DNA?",
            "What is an algorithm?",
            "Explain photosynthesis",
            
            // App help questions
            "How do I improve my quiz scores?",
            "What are simulations?",
            "How does the community work?",
            "What can the AI assistant do?",
            "How do I track my progress?",
            
            // Study tips
            "How should I study effectively?",
            "What should I do when I get questions wrong?",
            "How can I learn better?",
            
            // Progress questions
            "How am I doing in my studies?",
            "What are my weak areas?",
            "What should I study next?"
        )
    }
    
    fun getContextualSuggestions(chatContext: ChatContext): List<String> {
        return when (chatContext) {
            ChatContext.QUIZ_HELP -> listOf(
                "How do I improve my quiz scores?",
                "What should I do when I get questions wrong?",
                "How are quiz difficulties determined?",
                "Can you explain this quiz topic?"
            )
            
            ChatContext.APP_HELP -> listOf(
                "How do I navigate the app?",
                "What are simulations?",
                "How does the community work?",
                "Where can I see my progress?"
            )
            
            ChatContext.SUBJECT_HELP -> listOf(
                "Explain this physics concept",
                "Help me understand chemistry",
                "What is this biology term?",
                "How does this computer science topic work?"
            )
            
            ChatContext.STUDY_TIPS -> listOf(
                "How should I study effectively?",
                "What's the best learning strategy?",
                "How can I remember better?",
                "How do I stay motivated?"
            )
            
            ChatContext.GENERAL -> getSuggestedQuestions()
        }
    }
}
