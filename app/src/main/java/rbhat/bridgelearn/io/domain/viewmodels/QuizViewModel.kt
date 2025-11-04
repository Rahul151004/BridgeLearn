package rbhat.bridgelearn.io.domain.viewmodels

import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.data.repository.QuizRepository

class QuizViewModel(application: android.app.Application) : AndroidViewModel(application) {
    private val context = application
    private val quizRepository = QuizRepository()
    private val quizStatsRepository = rbhat.bridgelearn.io.data.repository.QuizStatsRepository(context)
    private val authRepository = rbhat.bridgelearn.io.data.repository.AuthRepository(context)
    
    private val _currentQuiz = MutableStateFlow<Quiz?>(null)
    val currentQuiz = _currentQuiz.asStateFlow()
    
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex = _currentQuestionIndex.asStateFlow()
    
    private val _selectedAnswer = MutableStateFlow<String?>(null)
    val selectedAnswer = _selectedAnswer.asStateFlow()
    
    private val _showExplanation = MutableStateFlow(false)
    val showExplanation = _showExplanation.asStateFlow()
    
    private val _quizResult = MutableStateFlow<QuizResult?>(null)
    val quizResult = _quizResult.asStateFlow()
    
    private val _timeRemaining = MutableStateFlow<Long?>(null)
    val timeRemaining = _timeRemaining.asStateFlow()
    
    private val _userAnswers = MutableStateFlow<MutableList<String>>(mutableListOf())
    val userAnswers = _userAnswers.asStateFlow()
    
    private val _quizStartTime = MutableStateFlow<Long?>(null)
    
    // Available quizzes by subject
    private val _availableQuizzes = MutableStateFlow<Map<String, List<Quiz>>>(emptyMap())
    val availableQuizzes = _availableQuizzes.asStateFlow()
    
    init {
        loadAvailableQuizzes()
    }
    
    private fun loadAvailableQuizzes() {
        viewModelScope.launch {
            val allQuizzes = quizRepository.getAllQuizzes()
            val groupedQuizzes = allQuizzes.groupBy { it.subject }
            _availableQuizzes.value = groupedQuizzes
        }
    }
    
    fun startQuiz(quizId: String) {
        viewModelScope.launch {
            val quiz = quizRepository.getQuizById(quizId)
            quiz?.let {
                _currentQuiz.value = it
                _currentQuestionIndex.value = 0
                _selectedAnswer.value = null
                _showExplanation.value = false
                _quizResult.value = null
                _userAnswers.value = MutableList(it.questions.size) { "" }
                _quizStartTime.value = System.currentTimeMillis()
                
                // Start timer if quiz has time limit
                it.timeLimit?.let { timeLimit ->
                    _timeRemaining.value = timeLimit * 60 * 1000L // Convert to milliseconds
                    startTimer()
                }
            }
        }
    }
    
    fun selectAnswer(answer: String) {
        _selectedAnswer.value = answer
        val currentAnswers = _userAnswers.value.toMutableList()
        currentAnswers[_currentQuestionIndex.value] = answer
        _userAnswers.value = currentAnswers
    }
    
    fun submitAnswer() {
        _showExplanation.value = true
    }
    
    fun nextQuestion() {
        val quiz = _currentQuiz.value ?: return
        val currentIndex = _currentQuestionIndex.value
        
        if (currentIndex < quiz.questions.size - 1) {
            _currentQuestionIndex.value = currentIndex + 1
            _selectedAnswer.value = _userAnswers.value[currentIndex + 1].takeIf { it.isNotEmpty() }
            _showExplanation.value = false
        } else {
            finishQuiz()
        }
    }
    
    fun previousQuestion() {
        val currentIndex = _currentQuestionIndex.value
        if (currentIndex > 0) {
            _currentQuestionIndex.value = currentIndex - 1
            _selectedAnswer.value = _userAnswers.value[currentIndex - 1].takeIf { it.isNotEmpty() }
            _showExplanation.value = false
        }
    }
    
    fun finishQuiz() {
        val quiz = _currentQuiz.value ?: return
        val answers = _userAnswers.value
        val startTime = _quizStartTime.value ?: System.currentTimeMillis()
        
        var correctCount = 0
        val correctAnswers = mutableListOf<String>()
        val wrongAnswers = mutableListOf<String>()
        
        quiz.questions.forEachIndexed { index, question ->
            val userAnswer = answers.getOrNull(index) ?: ""
            if (userAnswer == question.correctAnswer) {
                correctCount++
                correctAnswers.add(question.id)
            } else {
                wrongAnswers.add(question.id)
            }
        }
        
        val result = QuizResult(
            quizId = quiz.id,
            score = correctCount,
            totalQuestions = quiz.questions.size,
            timeSpent = System.currentTimeMillis() - startTime,
            correctAnswers = correctAnswers,
            wrongAnswers = wrongAnswers
        )
        
        // Save quiz result to statistics
        val currentUser = authRepository.getCurrentUser()
        if (currentUser != null) {
            quizStatsRepository.saveQuizResult(currentUser.id, result)
        }
        
        _quizResult.value = result
    }
    
    fun resetQuiz() {
        _currentQuiz.value = null
        _currentQuestionIndex.value = 0
        _selectedAnswer.value = null
        _showExplanation.value = false
        _quizResult.value = null
        _timeRemaining.value = null
        _userAnswers.value = mutableListOf()
        _quizStartTime.value = null
    }
    
    fun getQuizzesBySubject(subject: String): List<Quiz> {
        return quizRepository.getQuizzesBySubject(subject)
    }
    
    private fun startTimer() {
        // Timer implementation would go here
        // For now, we'll keep it simple without actual countdown
    }
    
    fun getCurrentQuestion(): QuizQuestion? {
        val quiz = _currentQuiz.value ?: return null
        val index = _currentQuestionIndex.value
        return quiz.questions.getOrNull(index)
    }
    
    fun getProgressPercentage(): Float {
        val quiz = _currentQuiz.value ?: return 0f
        val current = _currentQuestionIndex.value + 1
        return (current.toFloat() / quiz.questions.size.toFloat()) * 100f
    }
}
