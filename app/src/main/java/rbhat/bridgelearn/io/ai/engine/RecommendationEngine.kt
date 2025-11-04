package rbhat.bridgelearn.io.ai.engine

import android.content.Context
import rbhat.bridgelearn.io.ai.models.*
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.data.repository.QuizStatsRepository
import rbhat.bridgelearn.io.data.repository.QuizRepository
import kotlin.math.max
import kotlin.math.min

class RecommendationEngine(private val context: Context) {
    
    private val quizStatsRepository = QuizStatsRepository(context)
    private val quizRepository = QuizRepository()
    
    fun generateRecommendations(userId: String): List<LearningRecommendation> {
        val recommendations = mutableListOf<LearningRecommendation>()
        
        // Get user's quiz performance data
        val userStats = quizStatsRepository.getDetailedStats(userId)
        
        // Analyze performance by subject
        userStats.subjectStats.forEach { (subject, stats) ->
            val subjectRecommendations = analyzeSubjectPerformance(subject, stats, userId)
            recommendations.addAll(subjectRecommendations)
        }
        
        // Add general recommendations for new users
        if (userStats.totalQuizzes < 3) {
            recommendations.addAll(generateNewUserRecommendations())
        }
        
        // Sort by priority and confidence
        return recommendations.sortedWith(
            compareByDescending<LearningRecommendation> { it.priority.ordinal }
                .thenByDescending { it.confidenceScore }
        ).take(10) // Limit to top 10 recommendations
    }
    
    private fun analyzeSubjectPerformance(
        subject: String, 
        stats: SubjectStats, 
        userId: String
    ): List<LearningRecommendation> {
        val recommendations = mutableListOf<LearningRecommendation>()
        
        when {
            stats.averageScore < 50f -> {
                // Critical - needs foundational help
                recommendations.add(createFoundationalRecommendation(subject, stats))
            }
            stats.averageScore < 70f -> {
                // Needs improvement
                recommendations.add(createImprovementRecommendation(subject, stats))
            }
            stats.averageScore >= 80f -> {
                // Doing well - suggest advanced content
                recommendations.add(createAdvancedRecommendation(subject, stats))
            }
        }
        
        // If user hasn't taken many quizzes in this subject
        if (stats.quizzesTaken < 2) {
            recommendations.add(createExplorationRecommendation(subject))
        }
        
        return recommendations
    }
    
    private fun createFoundationalRecommendation(
        subject: String, 
        stats: SubjectStats
    ): LearningRecommendation {
        return LearningRecommendation(
            id = "foundation_${subject.lowercase()}_${System.currentTimeMillis()}",
            contentId = getFoundationalContentId(subject),
            contentType = ContentType.READING,
            title = "$subject Fundamentals",
            description = "Build a strong foundation in $subject basics",
            reason = "Your average score of ${stats.averageScore.toInt()}% suggests reviewing fundamentals would help",
            priority = RecommendationPriority.CRITICAL,
            estimatedTime = 30,
            difficulty = QuizDifficulty.BEGINNER,
            subject = subject,
            topics = getFoundationalTopics(subject),
            confidenceScore = 0.9f
        )
    }
    
    private fun createImprovementRecommendation(
        subject: String, 
        stats: SubjectStats
    ): LearningRecommendation {
        return LearningRecommendation(
            id = "improve_${subject.lowercase()}_${System.currentTimeMillis()}",
            contentId = getIntermediateContentId(subject),
            contentType = ContentType.SIMULATION,
            title = "$subject Practice Lab",
            description = "Interactive practice to strengthen your understanding",
            reason = "Score of ${stats.averageScore.toInt()}% shows good progress - practice will help you excel",
            priority = RecommendationPriority.HIGH,
            estimatedTime = 25,
            difficulty = QuizDifficulty.INTERMEDIATE,
            subject = subject,
            topics = getIntermediateTopics(subject),
            confidenceScore = 0.8f
        )
    }
    
    private fun createAdvancedRecommendation(
        subject: String, 
        stats: SubjectStats
    ): LearningRecommendation {
        return LearningRecommendation(
            id = "advanced_${subject.lowercase()}_${System.currentTimeMillis()}",
            contentId = getAdvancedContentId(subject),
            contentType = ContentType.VIDEO,
            title = "Advanced $subject Concepts",
            description = "Challenge yourself with advanced topics",
            reason = "Excellent ${stats.averageScore.toInt()}% average! Ready for advanced challenges",
            priority = RecommendationPriority.MEDIUM,
            estimatedTime = 35,
            difficulty = QuizDifficulty.ADVANCED,
            subject = subject,
            topics = getAdvancedTopics(subject),
            confidenceScore = 0.85f
        )
    }
    
    private fun createExplorationRecommendation(subject: String): LearningRecommendation {
        return LearningRecommendation(
            id = "explore_${subject.lowercase()}_${System.currentTimeMillis()}",
            contentId = getIntroContentId(subject),
            contentType = ContentType.VIDEO,
            title = "Introduction to $subject",
            description = "Discover what $subject is all about",
            reason = "New to $subject? Start with this engaging introduction",
            priority = RecommendationPriority.HIGH,
            estimatedTime = 20,
            difficulty = QuizDifficulty.BEGINNER,
            subject = subject,
            topics = getIntroTopics(subject),
            confidenceScore = 0.7f
        )
    }
    
    private fun generateNewUserRecommendations(): List<LearningRecommendation> {
        return listOf(
            LearningRecommendation(
                id = "welcome_${System.currentTimeMillis()}",
                contentId = "welcome_tour",
                contentType = ContentType.READING,
                title = "Welcome to BridgeLearn!",
                description = "Learn how to make the most of your learning journey",
                reason = "New to BridgeLearn? This guide will help you get started",
                priority = RecommendationPriority.HIGH,
                estimatedTime = 10,
                difficulty = QuizDifficulty.BEGINNER,
                subject = "General",
                topics = listOf("Getting Started", "Study Tips"),
                confidenceScore = 1.0f
            )
        )
    }
    
    // Helper functions to map subjects to content
    private fun getFoundationalContentId(subject: String): String = when (subject) {
        "Physics" -> "physics_forces_basic"
        "Chemistry" -> "chemistry_atoms_basic"
        "Biology" -> "biology_cells_basic"
        "Computer Science" -> "computer_basics"
        else -> "general_intro"
    }
    
    private fun getIntermediateContentId(subject: String): String = when (subject) {
        "Physics" -> "physics_energy_work"
        "Chemistry" -> "chemistry_acids_bases"
        "Biology" -> "biology_genetics_dna"
        "Computer Science" -> "cs_programming_basics"
        else -> "general_intermediate"
    }
    
    private fun getAdvancedContentId(subject: String): String = when (subject) {
        "Physics" -> "physics_electricity_magnetism"
        "Chemistry" -> "chemistry_reactions"
        "Biology" -> "biology_evolution_selection"
        "Computer Science" -> "cs_data_structures"
        else -> "general_advanced"
    }
    
    private fun getIntroContentId(subject: String): String = when (subject) {
        "Physics" -> "Introduction to Forces"
        "Chemistry" -> "Atomic Structure"
        "Biology" -> "Cell Structure"
        "Computer Science" -> "Computer Basics"
        else -> "General Introduction"
    }
    
    private fun getFoundationalTopics(subject: String): List<String> = when (subject) {
        "Physics" -> listOf("Forces", "Motion", "Energy")
        "Chemistry" -> listOf("Atoms", "Elements", "Periodic Table")
        "Biology" -> listOf("Cells", "Life Processes", "Basic Biology")
        "Computer Science" -> listOf("Hardware", "Software", "Basic Concepts")
        else -> listOf("Fundamentals")
    }
    
    private fun getIntermediateTopics(subject: String): List<String> = when (subject) {
        "Physics" -> listOf("Work", "Power", "Energy Conservation")
        "Chemistry" -> listOf("Acids", "Bases", "pH", "Reactions")
        "Biology" -> listOf("DNA", "Genetics", "Heredity")
        "Computer Science" -> listOf("Programming", "Algorithms", "Logic")
        else -> listOf("Intermediate Concepts")
    }
    
    private fun getAdvancedTopics(subject: String): List<String> = when (subject) {
        "Physics" -> listOf("Electricity", "Magnetism", "Fields")
        "Chemistry" -> listOf("Complex Reactions", "Organic Chemistry")
        "Biology" -> listOf("Evolution", "Natural Selection", "Adaptation")
        "Computer Science" -> listOf("Data Structures", "Complexity", "Advanced Programming")
        else -> listOf("Advanced Concepts")
    }
    
    private fun getIntroTopics(subject: String): List<String> = when (subject) {
        "Physics" -> listOf("What is Physics", "Basic Concepts")
        "Chemistry" -> listOf("What is Chemistry", "Matter", "Elements")
        "Biology" -> listOf("What is Biology", "Living Things", "Life")
        "Computer Science" -> listOf("What is Computing", "Technology", "Digital World")
        else -> listOf("Introduction")
    }
}
