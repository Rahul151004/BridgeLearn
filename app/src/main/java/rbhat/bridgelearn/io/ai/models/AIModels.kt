package rbhat.bridgelearn.io.ai.models

import rbhat.bridgelearn.io.data.models.ContentType
import rbhat.bridgelearn.io.data.models.QuizDifficulty

data class LearningRecommendation(
    val id: String,
    val contentId: String,
    val contentType: ContentType,
    val title: String,
    val description: String,
    val reason: String, // Why this is recommended
    val priority: RecommendationPriority,
    val estimatedTime: Int, // in minutes
    val difficulty: QuizDifficulty,
    val subject: String,
    val topics: List<String>,
    val confidenceScore: Float // 0.0 to 1.0
)

enum class RecommendationPriority {
    CRITICAL,    // Major knowledge gaps
    HIGH,        // Important for progression
    MEDIUM,      // Helpful for understanding
    LOW          // Nice to have
}

data class LearningInsight(
    val type: InsightType,
    val title: String,
    val description: String,
    val actionable: Boolean,
    val data: Map<String, Any> = emptyMap()
)

enum class InsightType {
    KNOWLEDGE_GAP,
    STRENGTH_AREA,
    LEARNING_PATTERN,
    PERFORMANCE_TREND,
    STUDY_SUGGESTION
}

data class TopicMastery(
    val topic: String,
    val subject: String,
    val masteryLevel: Float, // 0.0 to 1.0
    val confidence: Float,
    val lastAssessed: Long,
    val questionsAnswered: Int,
    val correctAnswers: Int
)

data class LearningPath(
    val id: String,
    val title: String,
    val description: String,
    val subject: String,
    val estimatedDuration: Int, // in hours
    val difficulty: QuizDifficulty,
    val prerequisites: List<String>,
    val steps: List<LearningStep>
)

data class LearningStep(
    val id: String,
    val title: String,
    val contentType: ContentType,
    val contentId: String,
    val estimatedTime: Int,
    val isCompleted: Boolean = false,
    val isOptional: Boolean = false
)

data class AIResponse(
    val message: String,
    val confidence: Float,
    val sources: List<String> = emptyList(),
    val suggestedActions: List<String> = emptyList(),
    val relatedTopics: List<String> = emptyList()
)

data class StudyPlan(
    val id: String,
    val userId: String,
    val title: String,
    val targetDate: Long,
    val subjects: List<String>,
    val dailyStudyTime: Int, // in minutes
    val recommendations: List<LearningRecommendation>,
    val createdAt: Long = System.currentTimeMillis()
)
