package rbhat.bridgelearn.io.data.models

data class Course(
    val id: String,
    val title: String,
    val subject: String,
    val description: String,
    val difficulty: CourseDifficulty,
    val modules: List<CourseModule>,
    val estimatedDuration: Int, // in minutes
    val prerequisites: List<String> = emptyList(),
    val imageUrl: String? = null,
    val tags: List<String> = emptyList()
)

data class CourseModule(
    val id: String,
    val title: String,
    val description: String,
    val type: ModuleType,
    val content: ModuleContent,
    val duration: Int, // in minutes
    val isCompleted: Boolean = false,
    val progress: Float = 0f
)

sealed class ModuleContent {
    data class VideoContent(
        val videoUrl: String,
        val transcript: String? = null,
        val keyPoints: List<String> = emptyList()
    ) : ModuleContent()
    
    data class ReadingContent(
        val text: String,
        val images: List<String> = emptyList(),
        val keyTerms: Map<String, String> = emptyMap()
    ) : ModuleContent()
    
    data class SimulationContent(
        val simulationType: String,
        val parameters: Map<String, Any> = emptyMap(),
        val instructions: String
    ) : ModuleContent()
    
    data class InteractiveContent(
        val activities: List<Activity>,
        val instructions: String
    ) : ModuleContent()
    
    data class AssessmentContent(
        val questions: List<QuizQuestion>,
        val passingScore: Int = 70
    ) : ModuleContent()
}

data class Activity(
    val id: String,
    val title: String,
    val description: String,
    val type: ActivityType,
    val data: Map<String, Any> = emptyMap()
)

enum class ModuleType {
    VIDEO,
    READING,
    SIMULATION,
    INTERACTIVE,
    ASSESSMENT,
    PRACTICE
}

enum class ActivityType {
    DRAG_DROP,
    MATCHING,
    FILL_BLANKS,
    SORTING,
    LABELING
}

enum class CourseDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

data class UserProgress(
    val userId: String,
    val courseProgress: Map<String, CourseProgress>
)

data class CourseProgress(
    val courseId: String,
    val completedModules: List<String>,
    val currentModule: String?,
    val overallProgress: Float,
    val timeSpent: Long, // in milliseconds
    val lastAccessed: Long,
    val certificateEarned: Boolean = false
)
