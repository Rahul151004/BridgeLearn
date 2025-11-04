package rbhat.bridgelearn.io.domain.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.R
import rbhat.bridgelearn.io.ui.screens.Subject
import rbhat.bridgelearn.io.data.state.PromptState
import rbhat.bridgelearn.io.ai.models.AIResponse
import rbhat.bridgelearn.io.ai.repository.AIRepository

class HomeViewModel(application: Application) : AndroidViewModel(application) {
    private val aiRepository = AIRepository(application)
    
    private val _subjects = MutableStateFlow<List<Subject>>(emptyList())
    val subjects = _subjects.asStateFlow()

    private val _promptState = MutableStateFlow<PromptState>(PromptState.Idle)
    val promptState = _promptState.asStateFlow()

    init {
        // Initialize with dummy data for now
        _subjects.value = listOf(
            Subject("physics", "Physics", "Learn about forces and energy", R.drawable.magnet_straight),
            Subject("chemistry", "Chemistry", "Explore matter and reactions", R.drawable.flask),
            Subject("biology", "Biology", "Study life and living organisms", R.drawable.flower),
            Subject("computer", "Computer", "Learn about different computer tools", R.drawable.math_operations)
        )
    }

    fun sendPrompt(prompt: String) {
        viewModelScope.launch {
            _promptState.value = PromptState.Loading
            try {
                val response = aiRepository.generateAIResponse(prompt, "home_screen")
                _promptState.value = PromptState.Success(response)
            } catch (e: Exception) {
                _promptState.value = PromptState.Error(e.message ?: "Unknown error")
            }
        }
    }
    
    fun clearPromptState() {
        _promptState.value = PromptState.Idle
    }
    
    // Debug function to test HF API
    fun testHuggingFaceAPI() {
        viewModelScope.launch {
            _promptState.value = PromptState.Loading
            try {
                val testResult = aiRepository.testHuggingFaceConnection()
                val response = AIResponse(
                    message = "HF API Test Result:\n$testResult",
                    confidence = 1.0f,
                    sources = listOf("Debug Test"),
                    suggestedActions = emptyList(),
                    relatedTopics = emptyList()
                )
                _promptState.value = PromptState.Success(response)
            } catch (e: Exception) {
                _promptState.value = PromptState.Error("Test failed: ${e.message}")
            }
        }
    }
}
