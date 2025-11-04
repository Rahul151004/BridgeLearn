package rbhat.bridgelearn.io.data.models

data class Quiz(
    val id: String,
    val title: String,
    val subject: String,
    val difficulty: QuizDifficulty,
    val questions: List<QuizQuestion>,
    val timeLimit: Int? = null, // in minutes
    val description: String
)

data class QuizQuestion(
    val id: String,
    val question: String,
    val options: List<String>,
    val correctAnswer: String,
    val explanation: String,
    val difficulty: QuestionDifficulty,
    val topic: String
)

enum class QuizDifficulty {
    BEGINNER,
    INTERMEDIATE,
    ADVANCED
}

enum class QuestionDifficulty {
    EASY,
    MEDIUM,
    HARD
}

data class QuizResult(
    val quizId: String,
    val score: Int,
    val totalQuestions: Int,
    val timeSpent: Long, // in milliseconds
    val correctAnswers: List<String>,
    val wrongAnswers: List<String>,
    val completedAt: Long = System.currentTimeMillis()
)

data class QuizProgress(
    val userId: String,
    val subjectScores: Map<String, SubjectProgress>
)

data class SubjectProgress(
    val subject: String,
    val averageScore: Float,
    val quizzesCompleted: Int,
    val totalQuizzes: Int,
    val lastQuizDate: Long,
    val strongTopics: List<String>,
    val weakTopics: List<String>
)

data class SubjectStats(
    val subject: String,
    val quizzesTaken: Int,
    val averageScore: Float
)

data class DetailedUserStats(
    val totalQuizzes: Int,
    val averageScore: Float,
    val learningStreak: Int,
    val completedLessons: Int,
    val subjectStats: Map<String, SubjectStats>
)
