package rbhat.bridgelearn.io.data.state

import rbhat.bridgelearn.io.ai.models.AIResponse

sealed class PromptState {
    object Idle : PromptState()
    object Loading : PromptState()
    data class Success(val response: AIResponse) : PromptState()
    data class Error(val message: String) : PromptState()
}

data class ChatMessage(
    val id: String = java.util.UUID.randomUUID().toString(),
    val content: String,
    val isFromUser: Boolean,
    val timestamp: Long = System.currentTimeMillis(),
    val aiResponse: AIResponse? = null // For AI messages with additional data
)

data class ChatSession(
    val id: String = java.util.UUID.randomUUID().toString(),
    val messages: List<ChatMessage> = emptyList(),
    val startTime: Long = System.currentTimeMillis(),
    val context: ChatContext = ChatContext.GENERAL
)

enum class ChatContext {
    GENERAL,        // General questions about learning
    QUIZ_HELP,      // Help with specific quiz questions
    SUBJECT_HELP,   // Subject-specific questions
    APP_HELP,       // Questions about app features
    STUDY_TIPS      // Study strategies and tips
}
