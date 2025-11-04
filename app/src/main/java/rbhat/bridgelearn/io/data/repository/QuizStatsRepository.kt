package rbhat.bridgelearn.io.data.repository

import android.content.Context
import android.content.SharedPreferences
import rbhat.bridgelearn.io.data.models.QuizResult
import rbhat.bridgelearn.io.data.models.SubjectStats
import rbhat.bridgelearn.io.data.models.DetailedUserStats

class QuizStatsRepository(private val context: Context) {
    
    private val sharedPreferences: SharedPreferences = 
        context.getSharedPreferences("quiz_stats", Context.MODE_PRIVATE)
    
    fun saveQuizResult(userId: String, result: QuizResult) {
        val editor = sharedPreferences.edit()
        
        // Calculate current quiz score as percentage
        val currentQuizScore = (result.score.toFloat() / result.totalQuestions.toFloat()) * 100f
        
        // Update total quizzes taken
        val currentQuizzesTaken = getQuizzesTaken(userId)
        val newQuizzesTaken = currentQuizzesTaken + 1
        editor.putInt("quizzes_taken_$userId", newQuizzesTaken)
        
        // Calculate new average score using proper averaging
        val currentAverageScore = getAverageScore(userId)
        val newAverageScore = if (currentQuizzesTaken == 0) {
            currentQuizScore
        } else {
            ((currentAverageScore * currentQuizzesTaken) + currentQuizScore) / (currentQuizzesTaken + 1)
        }
        editor.putFloat("average_score_$userId", newAverageScore)
        
        // Update subject-specific stats
        val subject = getSubjectFromQuizId(result.quizId)
        if (subject.isNotEmpty()) {
            val subjectQuizzesTaken = sharedPreferences.getInt("${subject}_quizzes_taken_$userId", 0)
            val newSubjectQuizzesTaken = subjectQuizzesTaken + 1
            val currentSubjectAverage = sharedPreferences.getFloat("${subject}_average_score_$userId", 0f)
            
            val newSubjectAverage = if (subjectQuizzesTaken == 0) {
                currentQuizScore
            } else {
                ((currentSubjectAverage * subjectQuizzesTaken) + currentQuizScore) / (subjectQuizzesTaken + 1)
            }
            
            editor.putInt("${subject}_quizzes_taken_$userId", newSubjectQuizzesTaken)
            editor.putFloat("${subject}_average_score_$userId", newSubjectAverage)
        }
        
        // Update learning streak (simplified - increment if quiz taken today)
        val lastQuizDate = sharedPreferences.getLong("last_quiz_date_$userId", 0)
        val today = System.currentTimeMillis() / (1000 * 60 * 60 * 24) // Days since epoch
        val lastQuizDay = lastQuizDate / (1000 * 60 * 60 * 24)
        
        val currentStreak = sharedPreferences.getInt("learning_streak_$userId", 0)
        if (today == lastQuizDay) {
            // Same day, don't change streak
        } else if (today == lastQuizDay + 1) {
            // Next day, increment streak
            editor.putInt("learning_streak_$userId", currentStreak + 1)
        } else {
            // Gap in days, reset streak to 1
            editor.putInt("learning_streak_$userId", 1)
        }
        
        editor.putLong("last_quiz_date_$userId", System.currentTimeMillis())
        editor.apply()
    }
    
    fun getQuizzesTaken(userId: String): Int {
        return sharedPreferences.getInt("quizzes_taken_$userId", 0)
    }
    
    fun getAverageScore(userId: String): Float {
        return sharedPreferences.getFloat("average_score_$userId", 0f)
    }
    
    fun getLearningStreak(userId: String): Int {
        return sharedPreferences.getInt("learning_streak_$userId", 0)
    }
    
    fun getSubjectStats(userId: String, subject: String): SubjectStats {
        val quizzesTaken = sharedPreferences.getInt("${subject}_quizzes_taken_$userId", 0)
        val averageScore = sharedPreferences.getFloat("${subject}_average_score_$userId", 0f)
        
        return SubjectStats(
            subject = subject,
            quizzesTaken = quizzesTaken,
            averageScore = averageScore
        )
    }
    
    fun getAllSubjectStats(userId: String): Map<String, SubjectStats> {
        val subjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
        return subjects.associate { subject ->
            val subjectKey = when (subject) {
                "Computer Science" -> "computer"  // Map to the key used in storage
                else -> subject.lowercase()
            }
            val stats = getSubjectStats(userId, subjectKey)
            subject to stats.copy(subject = subject) // Use proper capitalized subject name
        }
    }
    
    private fun getSubjectFromQuizId(quizId: String): String {
        val subject = when {
            quizId.startsWith("physics_") -> "physics"
            quizId.startsWith("chemistry_") -> "chemistry"
            quizId.startsWith("biology_") -> "biology"
            quizId.startsWith("cs_") || quizId.startsWith("computer_") -> "computer"
            else -> ""
        }
        
        // Debug logging - remove in production
        android.util.Log.d("QuizStats", "Quiz ID: $quizId -> Subject: $subject")
        
        return subject
    }
    
    fun incrementCompletedLessons(userId: String) {
        val current = sharedPreferences.getInt("completed_lessons_$userId", 0)
        sharedPreferences.edit()
            .putInt("completed_lessons_$userId", current + 1)
            .apply()
    }
    
    fun getCompletedLessons(userId: String): Int {
        return sharedPreferences.getInt("completed_lessons_$userId", 0)
    }
    
    fun resetUserStats(userId: String) {
        val editor = sharedPreferences.edit()
        
        // Reset overall stats
        editor.remove("quizzes_taken_$userId")
        editor.remove("average_score_$userId")
        editor.remove("learning_streak_$userId")
        editor.remove("last_quiz_date_$userId")
        editor.remove("completed_lessons_$userId")
        
        // Reset subject-specific stats
        val subjects = listOf("physics", "chemistry", "biology", "computer")
        subjects.forEach { subject ->
            editor.remove("${subject}_quizzes_taken_$userId")
            editor.remove("${subject}_average_score_$userId")
        }
        
        editor.apply()
    }
    
    fun getDetailedStats(userId: String): DetailedUserStats {
        return DetailedUserStats(
            totalQuizzes = getQuizzesTaken(userId),
            averageScore = getAverageScore(userId),
            learningStreak = getLearningStreak(userId),
            completedLessons = getCompletedLessons(userId),
            subjectStats = getAllSubjectStats(userId)
        )
    }
}

