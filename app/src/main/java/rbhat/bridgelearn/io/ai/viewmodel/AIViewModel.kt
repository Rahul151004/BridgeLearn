package rbhat.bridgelearn.io.ai.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.ai.models.*
import rbhat.bridgelearn.io.ai.repository.AIRepository
import rbhat.bridgelearn.io.data.repository.AuthRepository

class AIViewModel(application: Application) : AndroidViewModel(application) {
    
    private val aiRepository = AIRepository(application)
    private val authRepository = AuthRepository(application)
    
    private val _recommendations = MutableStateFlow<List<LearningRecommendation>>(emptyList())
    val recommendations = _recommendations.asStateFlow()
    
    private val _insights = MutableStateFlow<List<LearningInsight>>(emptyList())
    val insights = _insights.asStateFlow()
    
    private val _topicMastery = MutableStateFlow<List<TopicMastery>>(emptyList())
    val topicMastery = _topicMastery.asStateFlow()
    
    private val _studyPlan = MutableStateFlow<StudyPlan?>(null)
    val studyPlan = _studyPlan.asStateFlow()
    
    private val _isLoading = MutableStateFlow(false)
    val isLoading = _isLoading.asStateFlow()
    
    private val _error = MutableStateFlow<String?>(null)
    val error = _error.asStateFlow()
    
    init {
        loadAIData()
    }
    
    private fun loadAIData() {
        viewModelScope.launch {
            _isLoading.value = true
            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    // Load recommendations
                    _recommendations.value = aiRepository.getRecommendations(currentUser.id)
                    
                    // Load insights
                    _insights.value = aiRepository.getLearningInsights(currentUser.id)
                    
                    // Load topic mastery
                    _topicMastery.value = aiRepository.getTopicMastery(currentUser.id)
                }
            } catch (e: Exception) {
                _error.value = "Failed to load AI recommendations: ${e.message}"
                android.util.Log.e("AIViewModel", "Error loading AI data", e)
            } finally {
                _isLoading.value = false
            }
        }
    }
    
    fun refreshRecommendations() {
        loadAIData()
    }
    
    fun markRecommendationCompleted(recommendationId: String) {
        viewModelScope.launch {
            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    aiRepository.markRecommendationCompleted(currentUser.id, recommendationId)
                    
                    // Remove from current recommendations
                    _recommendations.value = _recommendations.value.filter { it.id != recommendationId }
                    
                    // Refresh to get new recommendations
                    refreshRecommendations()
                }
            } catch (e: Exception) {
                _error.value = "Failed to update recommendation: ${e.message}"
            }
        }
    }
    
    fun generateStudyPlan(
        targetDate: Long,
        subjects: List<String>,
        dailyStudyTime: Int
    ) {
        viewModelScope.launch {
            try {
                val currentUser = authRepository.getCurrentUser()
                if (currentUser != null) {
                    _studyPlan.value = aiRepository.generateStudyPlan(
                        currentUser.id,
                        targetDate,
                        subjects,
                        dailyStudyTime
                    )
                }
            } catch (e: Exception) {
                _error.value = "Failed to generate study plan: ${e.message}"
            }
        }
    }
    
    fun clearError() {
        _error.value = null
    }
    
    fun getRecommendationsByPriority(priority: RecommendationPriority): List<LearningRecommendation> {
        return _recommendations.value.filter { it.priority == priority }
    }
    
    fun getRecommendationsBySubject(subject: String): List<LearningRecommendation> {
        return _recommendations.value.filter { it.subject == subject }
    }
    
    fun getMasteryBySubject(subject: String): List<TopicMastery> {
        return _topicMastery.value.filter { it.subject == subject }
    }
}
