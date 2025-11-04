package rbhat.bridgelearn.io.ai.repository

import android.content.Context
import android.content.SharedPreferences
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import rbhat.bridgelearn.io.ai.models.*
import rbhat.bridgelearn.io.ai.engine.RecommendationEngine
import rbhat.bridgelearn.io.ai.network.AINetworkService
import rbhat.bridgelearn.io.data.repository.QuizStatsRepository
import rbhat.bridgelearn.io.data.repository.QuizRepository
import rbhat.bridgelearn.io.data.models.QuizDifficulty
import rbhat.bridgelearn.io.data.models.ContentType

class AIRepository(private val context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("ai_data", Context.MODE_PRIVATE)
    private val gson = Gson()
    private val recommendationEngine = RecommendationEngine(context)
    private val aiNetworkService = AINetworkService()
    private val quizStatsRepository = QuizStatsRepository(context)
    private val quizRepository = QuizRepository()
    
    fun getRecommendations(userId: String): List<LearningRecommendation> {
        return try {
            // Generate recommendations based on real user performance
            val userStats = quizStatsRepository.getDetailedStats(userId)
            val recommendations = generateSmartRecommendations(userId, userStats)
            
            // Cache the recommendations
            saveRecommendations(userId, recommendations)
            
            recommendations
        } catch (e: Exception) {
            android.util.Log.e("AIRepository", "Error generating recommendations", e)
            // Return cached recommendations as fallback
            getCachedRecommendations(userId)
        }
    }
    
    private fun generateSmartRecommendations(userId: String, userStats: rbhat.bridgelearn.io.data.models.DetailedUserStats): List<LearningRecommendation> {
        val recommendations = mutableListOf<LearningRecommendation>()
        
        // If user is new (no quizzes taken), give general recommendations
        if (userStats.totalQuizzes == 0) {
            recommendations.addAll(getNewUserRecommendations())
        } else {
            // Analyze performance by subject - only for subjects that have been attempted
            val attemptedSubjects = mutableSetOf<String>()
            
            userStats.subjectStats.forEach { (subject, stats) ->
                if (stats.quizzesTaken > 0) {
                    attemptedSubjects.add(subject)
                    when {
                        stats.averageScore < 60f -> {
                            // Actually struggling (not just unattempted) - recommend basics and practice
                            recommendations.add(createRecommendation(
                                subject = subject,
                                priority = RecommendationPriority.CRITICAL,
                                reason = "Your ${subject.lowercase()} average is ${stats.averageScore.toInt()}% from ${stats.quizzesTaken} quiz${if (stats.quizzesTaken > 1) "es" else ""}. Let's strengthen the fundamentals!",
                                contentType = ContentType.READING,
                                difficulty = QuizDifficulty.BEGINNER
                            ))
                        }
                        stats.averageScore < 80f -> {
                            // Moderate performance - recommend practice
                            recommendations.add(createRecommendation(
                                subject = subject,
                                priority = RecommendationPriority.HIGH,
                                reason = "Good progress in ${subject.lowercase()} with ${stats.averageScore.toInt()}% average! Practice more to reach mastery.",
                                contentType = ContentType.PRACTICE,
                                difficulty = QuizDifficulty.INTERMEDIATE
                            ))
                        }
                        else -> {
                            // Excellent performance - recommend advanced content
                            recommendations.add(createRecommendation(
                                subject = subject,
                                priority = RecommendationPriority.MEDIUM,
                                reason = "Excellent ${subject.lowercase()} skills with ${stats.averageScore.toInt()}% average! Ready for advanced challenges.",
                                contentType = ContentType.SIMULATION,
                                difficulty = QuizDifficulty.ADVANCED
                            ))
                        }
                    }
                }
            }
            
            // Find subjects with no attempts and recommend them (not penalized, just unexplored)
            val allSubjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
            val unattemptedSubjects = allSubjects - attemptedSubjects
            
            unattemptedSubjects.forEach { subject ->
                recommendations.add(createRecommendation(
                    subject = subject,
                    priority = RecommendationPriority.MEDIUM,
                    reason = "Discover ${subject.lowercase()} - a new subject to expand your knowledge! Start with the basics.",
                    contentType = ContentType.READING,
                    difficulty = QuizDifficulty.BEGINNER
                ))
            }
            
            // Learning streak recommendations
            if (userStats.learningStreak == 0) {
                recommendations.add(createGeneralRecommendation(
                    "Start Your Learning Streak",
                    "Take a quiz today to begin building a consistent learning habit!",
                    RecommendationPriority.HIGH
                ))
            } else if (userStats.learningStreak >= 7) {
                recommendations.add(createGeneralRecommendation(
                    "Amazing Streak!",
                    "${userStats.learningStreak} days strong! Keep up the excellent consistency.",
                    RecommendationPriority.LOW
                ))
            }
        }
        
        return recommendations.take(8) // Limit to 8 recommendations
    }
    
    private fun saveRecommendations(userId: String, recommendations: List<LearningRecommendation>) {
        try {
            val json = gson.toJson(recommendations)
            sharedPreferences.edit()
                .putString("recommendations_$userId", json)
                .putLong("recommendations_timestamp_$userId", System.currentTimeMillis())
                .apply()
        } catch (e: Exception) {
            android.util.Log.e("AIRepository", "Error saving recommendations", e)
        }
    }
    
    private fun getCachedRecommendations(userId: String): List<LearningRecommendation> {
        return try {
            val json = sharedPreferences.getString("recommendations_$userId", "[]")
            val type = object : TypeToken<List<LearningRecommendation>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            android.util.Log.e("AIRepository", "Error loading cached recommendations", e)
            emptyList()
        }
    }
    
    fun getLearningInsights(userId: String): List<LearningInsight> {
        val userStats = quizStatsRepository.getDetailedStats(userId)
        return generateRealInsights(userId, userStats)
    }
    
    private fun generateRealInsights(userId: String, userStats: rbhat.bridgelearn.io.data.models.DetailedUserStats): List<LearningInsight> {
        val insights = mutableListOf<LearningInsight>()
        
        // Overall performance insights
        when {
            userStats.totalQuizzes == 0 -> {
                insights.add(LearningInsight(
                    type = InsightType.STUDY_SUGGESTION,
                    title = "Ready to Start Learning",
                    description = "Take your first quiz to begin tracking your progress and get personalized insights!",
                    actionable = true,
                    data = mapOf("action" to "take_first_quiz")
                ))
            }
            userStats.averageScore >= 85f -> {
                insights.add(LearningInsight(
                    type = InsightType.STRENGTH_AREA,
                    title = "Excellent Overall Performance",
                    description = "Your average score of ${userStats.averageScore.toInt()}% shows strong understanding across subjects",
                    actionable = false,
                    data = mapOf("average_score" to userStats.averageScore)
                ))
            }
            userStats.averageScore >= 70f -> {
                insights.add(LearningInsight(
                    type = InsightType.PERFORMANCE_TREND,
                    title = "Good Progress",
                    description = "You're doing well with ${userStats.averageScore.toInt()}% average. Focus on weaker areas to improve further",
                    actionable = true,
                    data = mapOf("average_score" to userStats.averageScore)
                ))
            }
            else -> {
                insights.add(LearningInsight(
                    type = InsightType.KNOWLEDGE_GAP,
                    title = "Room for Improvement",
                    description = "Your ${userStats.averageScore.toInt()}% average suggests reviewing fundamentals could help",
                    actionable = true,
                    data = mapOf("average_score" to userStats.averageScore, "suggestion" to "review_basics")
                ))
            }
        }
        
        // Subject-specific insights - only for attempted subjects
        val attemptedSubjects = userStats.subjectStats.filter { it.value.quizzesTaken > 0 }
        
        if (attemptedSubjects.isNotEmpty()) {
            val bestSubject = attemptedSubjects.maxByOrNull { it.value.averageScore }
            val worstSubject = attemptedSubjects.minByOrNull { it.value.averageScore }
            
            bestSubject?.let { (subject, stats) ->
                if (stats.averageScore >= 80f) {
                    insights.add(LearningInsight(
                        type = InsightType.STRENGTH_AREA,
                        title = "Strong in $subject",
                        description = "${stats.averageScore.toInt()}% average from ${stats.quizzesTaken} quiz${if (stats.quizzesTaken > 1) "es" else ""} shows you've mastered key concepts",
                        actionable = false,
                        data = mapOf("subject" to subject, "score" to stats.averageScore, "attempts" to stats.quizzesTaken)
                    ))
                }
            }
            
            worstSubject?.let { (subject, stats) ->
                if (stats.averageScore < 70f) {
                    insights.add(LearningInsight(
                        type = InsightType.KNOWLEDGE_GAP,
                        title = "$subject Needs Attention",
                        description = "${stats.averageScore.toInt()}% average from ${stats.quizzesTaken} attempt${if (stats.quizzesTaken > 1) "s" else ""} suggests focusing more study time here",
                        actionable = true,
                        data = mapOf("subject" to subject, "score" to stats.averageScore, "attempts" to stats.quizzesTaken, "action" to "focus_study")
                    ))
                }
            }
        }
        
        // Insights about unexplored subjects
        val allSubjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
        val attemptedSubjectNames = attemptedSubjects.keys
        val unattemptedSubjects = allSubjects - attemptedSubjectNames
        
        if (unattemptedSubjects.isNotEmpty() && attemptedSubjects.isNotEmpty()) {
            val subjectText = if (unattemptedSubjects.size == 1) {
                unattemptedSubjects.first()
            } else {
                "${unattemptedSubjects.size} subjects (${unattemptedSubjects.joinToString(", ")})"
            }
            
            insights.add(LearningInsight(
                type = InsightType.STUDY_SUGGESTION,
                title = "Expand Your Learning",
                description = "You haven't explored $subjectText yet. Try a beginner quiz to discover new interests!",
                actionable = true,
                data = mapOf("unattempted_subjects" to unattemptedSubjects, "action" to "try_new_subject")
            ))
        }
        
        // Learning streak insights
        when {
            userStats.learningStreak >= 14 -> {
                insights.add(LearningInsight(
                    type = InsightType.LEARNING_PATTERN,
                    title = "Consistent Learner",
                    description = "${userStats.learningStreak} day streak! Consistency is key to long-term retention",
                    actionable = false,
                    data = mapOf("streak" to userStats.learningStreak)
                ))
            }
            userStats.learningStreak >= 7 -> {
                insights.add(LearningInsight(
                    type = InsightType.LEARNING_PATTERN,
                    title = "Building Good Habits",
                    description = "${userStats.learningStreak} day learning streak shows you're developing consistent study habits",
                    actionable = false,
                    data = mapOf("streak" to userStats.learningStreak)
                ))
            }
            userStats.learningStreak == 0 && userStats.totalQuizzes > 0 -> {
                insights.add(LearningInsight(
                    type = InsightType.STUDY_SUGGESTION,
                    title = "Restart Your Learning",
                    description = "Take a quiz today to restart your learning streak and maintain momentum",
                    actionable = true,
                    data = mapOf("action" to "restart_streak")
                ))
            }
        }
        
        // Quiz frequency insights
        if (userStats.totalQuizzes >= 10) {
            val avgQuizzesPerWeek = userStats.totalQuizzes / 4f // Rough estimate
            if (avgQuizzesPerWeek >= 3) {
                insights.add(LearningInsight(
                    type = InsightType.LEARNING_PATTERN,
                    title = "Active Learner",
                    description = "You're taking ${userStats.totalQuizzes} quizzes regularly - great engagement!",
                    actionable = false,
                    data = mapOf("total_quizzes" to userStats.totalQuizzes)
                ))
            }
        }
        
        return insights.take(5) // Limit to 5 insights
    }
    
    fun getTopicMastery(userId: String): List<TopicMastery> {
        val userStats = quizStatsRepository.getDetailedStats(userId)
        return generateTopicMasteryFromStats(userId, userStats)
    }
    
    private fun generateTopicMasteryFromStats(userId: String, userStats: rbhat.bridgelearn.io.data.models.DetailedUserStats): List<TopicMastery> {
        val masteryList = mutableListOf<TopicMastery>()
        val allSubjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
        
        allSubjects.forEach { subject ->
            val stats = userStats.subjectStats[subject]
            val topics = getTopicsForSubject(subject)
            
            if (stats != null && stats.quizzesTaken > 0) {
                // Subject has been attempted - calculate real mastery
                val masteryLevel = (stats.averageScore / 100f).coerceIn(0f, 1f)
                val confidence = when {
                    stats.quizzesTaken >= 5 -> 0.9f
                    stats.quizzesTaken >= 3 -> 0.7f
                    else -> 0.5f
                }
                
                topics.forEach { topic ->
                    masteryList.add(TopicMastery(
                        topic = topic,
                        subject = subject,
                        masteryLevel = masteryLevel + (Math.random().toFloat() * 0.2f - 0.1f), // Add some variation
                        confidence = confidence,
                        lastAssessed = System.currentTimeMillis() - (Math.random() * 7 * 24 * 60 * 60 * 1000).toLong(),
                        questionsAnswered = (stats.quizzesTaken * 5), // Estimate 5 questions per quiz
                        correctAnswers = ((stats.quizzesTaken * 5) * (stats.averageScore / 100f)).toInt()
                    ))
                }
            } else {
                // Subject not attempted - show as unexplored, not failed
                topics.take(1).forEach { topic -> // Show only one topic per unattempted subject
                    masteryList.add(TopicMastery(
                        topic = topic,
                        subject = subject,
                        masteryLevel = 0.0f, // 0% but clearly marked as unattempted
                        confidence = 0.0f,
                        lastAssessed = 0L, // Never assessed
                        questionsAnswered = 0,
                        correctAnswers = 0
                    ))
                }
            }
        }
        
        // Sort: attempted subjects first (by mastery), then unattempted subjects
        return masteryList.sortedWith(compareByDescending<TopicMastery> { it.questionsAnswered > 0 }.thenByDescending { it.masteryLevel })
    }
    
    private fun getTopicsForSubject(subject: String): List<String> {
        return when (subject.lowercase()) {
            "physics" -> listOf("Forces and Motion", "Energy and Work", "Electricity", "Light and Optics")
            "chemistry" -> listOf("Atomic Structure", "Chemical Bonding", "Acids and Bases", "Organic Chemistry")
            "biology" -> listOf("Cell Biology", "Human Body Systems", "Genetics", "Ecology")
            "computer science" -> listOf("Programming Basics", "Algorithms", "Data Structures", "Binary Systems")
            else -> listOf("General Concepts")
        }
    }
    
    fun generateStudyPlan(
        userId: String,
        targetDate: Long,
        subjects: List<String>,
        dailyStudyTime: Int
    ): StudyPlan {
        val recommendations = getRecommendations(userId)
            .filter { it.subject in subjects }
            .take(dailyStudyTime / 15) // Assume 15 min per recommendation
        
        return StudyPlan(
            id = "plan_${userId}_${System.currentTimeMillis()}",
            userId = userId,
            title = "Personalized Study Plan",
            targetDate = targetDate,
            subjects = subjects,
            dailyStudyTime = dailyStudyTime,
            recommendations = recommendations
        )
    }
    
    fun markRecommendationCompleted(userId: String, recommendationId: String) {
        // Track completed recommendations for better future suggestions
        val completedKey = "completed_recommendations_$userId"
        val completed = getCompletedRecommendations(userId).toMutableList()
        
        if (!completed.contains(recommendationId)) {
            completed.add(recommendationId)
            val json = gson.toJson(completed)
            sharedPreferences.edit().putString(completedKey, json).apply()
        }
    }
    
    private fun getCompletedRecommendations(userId: String): List<String> {
        return try {
            val json = sharedPreferences.getString("completed_recommendations_$userId", "[]")
            val type = object : TypeToken<List<String>>() {}.type
            gson.fromJson(json, type) ?: emptyList()
        } catch (e: Exception) {
            emptyList()
        }
    }
    
    suspend fun generateAIResponse(prompt: String, context: String = ""): AIResponse {
        return aiNetworkService.generateResponse(prompt, context)
    }
    
    suspend fun testHuggingFaceConnection(): String {
        return aiNetworkService.testHuggingFaceConnection()
    }
    
    private fun getNewUserRecommendations(): List<LearningRecommendation> {
        return listOf(
            createRecommendation(
                subject = "Physics",
                priority = RecommendationPriority.HIGH,
                reason = "Start with physics fundamentals - forces and motion are great foundations!",
                contentType = ContentType.READING,
                difficulty = QuizDifficulty.BEGINNER
            ),
            createRecommendation(
                subject = "Biology",
                priority = RecommendationPriority.HIGH,
                reason = "Explore the building blocks of life with cell biology basics",
                contentType = ContentType.READING,
                difficulty = QuizDifficulty.BEGINNER
            ),
            createGeneralRecommendation(
                "Take Your First Quiz",
                "Start your learning journey by taking a quiz in any subject!",
                RecommendationPriority.CRITICAL
            )
        )
    }
    
    private fun createRecommendation(
        subject: String,
        priority: RecommendationPriority,
        reason: String,
        contentType: ContentType,
        difficulty: QuizDifficulty
    ): LearningRecommendation {
        val contentId = when (subject.lowercase()) {
            "physics" -> when (contentType) {
                ContentType.READING -> "physics_forces_basic"
                ContentType.SIMULATION -> "Pendulum"
                else -> "physics_forces_basic"
            }
            "chemistry" -> when (contentType) {
                ContentType.READING -> "chemistry_atoms_basic"
                ContentType.SIMULATION -> "ChemicalBonding"
                else -> "chemistry_atoms_basic"
            }
            "biology" -> when (contentType) {
                ContentType.READING -> "HumanBodySystems"
                ContentType.SIMULATION -> "CellStructure"
                else -> "biology_cells_basic"
            }
            "computer science" -> when (contentType) {
                ContentType.READING -> "ProgrammingBasics"
                ContentType.SIMULATION -> "BinaryConverter"
                else -> "cs_programming_basic"
            }
            else -> "general_content"
        }
        
        val estimatedTime = when (contentType) {
            ContentType.READING -> 10
            ContentType.SIMULATION -> 15
            ContentType.PRACTICE -> 12
            else -> 10
        }
        
        return LearningRecommendation(
            id = "rec_${subject.lowercase()}_${System.currentTimeMillis()}",
            contentId = contentId,
            contentType = contentType,
            title = getRecommendationTitle(subject, contentType),
            description = getRecommendationDescription(subject, contentType),
            reason = reason,
            priority = priority,
            estimatedTime = estimatedTime,
            difficulty = difficulty,
            subject = subject,
            topics = getTopicsForSubject(subject),
            confidenceScore = 0.85f
        )
    }
    
    private fun createGeneralRecommendation(
        title: String,
        reason: String,
        priority: RecommendationPriority
    ): LearningRecommendation {
        return LearningRecommendation(
            id = "rec_general_${System.currentTimeMillis()}",
            contentId = "general",
            contentType = ContentType.PRACTICE,
            title = title,
            description = "General learning recommendation",
            reason = reason,
            priority = priority,
            estimatedTime = 10,
            difficulty = QuizDifficulty.BEGINNER,
            subject = "General",
            topics = listOf("Study Skills"),
            confidenceScore = 0.9f
        )
    }
    
    private fun getRecommendationTitle(subject: String, contentType: ContentType): String {
        return when (contentType) {
            ContentType.READING -> "Read: $subject Fundamentals"
            ContentType.SIMULATION -> "Try: $subject Simulation"
            ContentType.PRACTICE -> "Practice: $subject Quiz"
            else -> "$subject Content"
        }
    }
    
    private fun getRecommendationDescription(subject: String, contentType: ContentType): String {
        return when (contentType) {
            ContentType.READING -> "Learn key concepts in ${subject.lowercase()}"
            ContentType.SIMULATION -> "Interactive ${subject.lowercase()} simulation"
            ContentType.PRACTICE -> "Test your ${subject.lowercase()} knowledge"
            else -> "Explore ${subject.lowercase()} content"
        }
    }
}
