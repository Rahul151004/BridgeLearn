package rbhat.bridgelearn.io.ai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.ai.repository.AIRepository
import rbhat.bridgelearn.io.data.state.*

class ChatViewModel(application: Application) : AndroidViewModel(application) {
    
    private val aiRepository = AIRepository(application)
    
    private val _promptState = MutableStateFlow<PromptState>(PromptState.Idle)
    val promptState = _promptState.asStateFlow()
    
    private val _currentSession = MutableStateFlow(ChatSession())
    val currentSession = _currentSession.asStateFlow()
    
    private val _chatContext = MutableStateFlow(ChatContext.GENERAL)
    val chatContext = _chatContext.asStateFlow()
    
    private val _suggestedQuestions = MutableStateFlow(getInitialSuggestedQuestions())
    val suggestedQuestions = _suggestedQuestions.asStateFlow()
    
    fun sendMessage(message: String) {
        if (message.isBlank()) return
        
        viewModelScope.launch {
            // Add user message
            val userMessage = ChatMessage(
                content = message,
                isFromUser = true
            )
            
            val updatedMessages = _currentSession.value.messages + userMessage
            _currentSession.value = _currentSession.value.copy(messages = updatedMessages)
            
            // Set loading state
            _promptState.value = PromptState.Loading
            
            try {
                // Generate AI response
                val aiResponse = aiRepository.generateAIResponse(
                    prompt = message,
                    context = _chatContext.value.name
                )
                
                // Add AI message
                val aiMessage = ChatMessage(
                    content = aiResponse.message,
                    isFromUser = false,
                    aiResponse = aiResponse
                )
                
                val finalMessages = _currentSession.value.messages + aiMessage
                _currentSession.value = _currentSession.value.copy(messages = finalMessages)
                
                _promptState.value = PromptState.Success(aiResponse)
                
                // Update suggested questions based on conversation
                updateSuggestedQuestions(message)
                
            } catch (e: Exception) {
                _promptState.value = PromptState.Error(e.message ?: "Failed to get response")
            }
        }
    }
    
    fun selectSuggestedQuestion(question: String) {
        sendMessage(question)
    }
    
    fun clearChat() {
        _currentSession.value = ChatSession()
        _promptState.value = PromptState.Idle
        _suggestedQuestions.value = getInitialSuggestedQuestions()
    }
    
    fun clearError() {
        _promptState.value = PromptState.Idle
    }
    
    fun setChatContext(context: ChatContext) {
        _chatContext.value = context
        updateSuggestedQuestions("")
    }
    
    private fun getInitialSuggestedQuestions(): List<String> {
        return listOf(
            "How can I improve my study habits?",
            "Explain Newton's laws of motion",
            "What are the main parts of a cell?",
            "How do chemical bonds form?",
            "What is binary code?",
            "Help me prepare for a quiz"
        )
    }
    
    private fun updateSuggestedQuestions(lastMessage: String) {
        val newSuggestions = when {
            lastMessage.contains("physics", ignoreCase = true) -> listOf(
                "Explain energy conservation",
                "What is momentum?",
                "How do forces work?",
                "Tell me about waves",
                "What is gravity?"
            )
            lastMessage.contains("chemistry", ignoreCase = true) -> listOf(
                "Explain the periodic table",
                "What are acids and bases?",
                "How do reactions occur?",
                "What is molecular structure?",
                "Tell me about chemical bonds"
            )
            lastMessage.contains("biology", ignoreCase = true) -> listOf(
                "How does photosynthesis work?",
                "What is DNA?",
                "Explain cell division",
                "How does the heart work?",
                "What is evolution?"
            )
            lastMessage.contains("computer", ignoreCase = true) -> listOf(
                "What are algorithms?",
                "How do computers work?",
                "Explain programming basics",
                "What is data structure?",
                "How does the internet work?"
            )
            else -> listOf(
                "Give me study tips",
                "How to take better notes?",
                "What's the best way to memorize?",
                "How to manage time while studying?",
                "Help me stay motivated"
            )
        }
        
        _suggestedQuestions.value = newSuggestions
    }
}
