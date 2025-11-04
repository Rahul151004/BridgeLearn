package rbhat.bridgelearn.io.ui.screens.quiz

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import rbhat.bridgelearn.io.R
import rbhat.bridgelearn.io.data.models.*
import rbhat.bridgelearn.io.domain.viewmodels.QuizViewModel
import rbhat.bridgelearn.io.theme.AfacadFontFamily
import rbhat.bridgelearn.io.ui.screens.Question

@Composable
fun QuizScreen(
    modifier: Modifier = Modifier
) {
    val context = androidx.compose.ui.platform.LocalContext.current
    val viewModel: QuizViewModel = viewModel(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                @Suppress("UNCHECKED_CAST")
                return QuizViewModel(context.applicationContext as android.app.Application) as T
            }
        }
    )
    val currentQuiz by viewModel.currentQuiz.collectAsState()
    val quizResult by viewModel.quizResult.collectAsState()
    val availableQuizzes by viewModel.availableQuizzes.collectAsState()

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        when {
            quizResult != null -> {
                QuizResultScreen(
                    result = quizResult!!,
                    onRetryClick = { viewModel.resetQuiz() },
                    onBackToQuizzes = { viewModel.resetQuiz() }
                )
            }
            currentQuiz != null -> {
                ActiveQuizScreen(viewModel = viewModel)
            }
            else -> {
                QuizSelectionScreen(
                    availableQuizzes = availableQuizzes,
                    onQuizSelected = { quiz -> viewModel.startQuiz(quiz.id) }
                )
            }
        }
    }
}

@Composable
fun QuizSelectionScreen(
    availableQuizzes: Map<String, List<Quiz>>,
    onQuizSelected: (Quiz) -> Unit
) {
    var selectedSubject by remember { mutableStateOf<String?>(null) }
    
    if (selectedSubject == null) {
        // Subject selection screen
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Text(
                    text = "Choose Your Subject",
                    style = MaterialTheme.typography.headlineMedium,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
            }

            items(availableQuizzes.keys.toList()) { subject ->
                val quizCount = availableQuizzes[subject]?.size ?: 0
                SubjectSelectionCard(
                    subject = subject,
                    quizCount = quizCount,
                    onClick = { selectedSubject = subject }
                )
            }
        }
    } else {
        // Quiz selection for selected subject
        val subjectQuizzes = availableQuizzes[selectedSubject] ?: emptyList()
        val groupedByDifficulty = subjectQuizzes.groupBy { it.difficulty }
        
        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    IconButton(onClick = { selectedSubject = null }) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                    Text(
                        text = "$selectedSubject Quizzes",
                        style = MaterialTheme.typography.headlineMedium,
                        modifier = Modifier.padding(start = 8.dp)
                    )
                }
            }

            // Group quizzes by difficulty
            QuizDifficulty.values().forEach { difficulty ->
                val quizzesForDifficulty = groupedByDifficulty[difficulty] ?: emptyList()
                if (quizzesForDifficulty.isNotEmpty()) {
                    item {
                        DifficultySection(
                            difficulty = difficulty,
                            quizCount = quizzesForDifficulty.size
                        )
                    }

                    items(quizzesForDifficulty) { quiz ->
                        QuizCard(
                            quiz = quiz,
                            onClick = { onQuizSelected(quiz) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectSelectionCard(
    subject: String,
    quizCount: Int,
    onClick: () -> Unit
) {
    val (backgroundColor, iconRes) = when (subject) {
        "Physics" -> Color(0xFF2196F3) to R.drawable.ic_launcher_foreground // Blue
        "Chemistry" -> Color(0xFF4CAF50) to R.drawable.ic_launcher_foreground // Green
        "Biology" -> Color(0xFFFF9800) to R.drawable.ic_launcher_foreground // Orange
        "Computer Science" -> Color(0xFF9C27B0) to R.drawable.ic_launcher_foreground // Purple
        else -> Color.Gray to R.drawable.ic_launcher_foreground
    }
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp),
        onClick = onClick,
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    painter = painterResource(id = iconRes),
                    contentDescription = "$subject Icon",
                    modifier = Modifier.size(48.dp),
                    tint = Color.White
                )
                Spacer(modifier = Modifier.width(16.dp))
                Column {
                    Text(
                        text = subject,
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "$quizCount quizzes available",
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.8f)
                    )
                }
            }
            
            Icon(
                Icons.Default.ArrowForward,
                contentDescription = "Enter",
                tint = Color.White,
                modifier = Modifier.size(24.dp)
            )
        }
    }
}

@Composable
fun DifficultySection(
    difficulty: QuizDifficulty,
    quizCount: Int
) {
    val (color, text) = when (difficulty) {
        QuizDifficulty.BEGINNER -> Color(0xFF4CAF50) to "Beginner"
        QuizDifficulty.INTERMEDIATE -> Color(0xFFFF9800) to "Intermediate"
        QuizDifficulty.ADVANCED -> Color(0xFFF44336) to "Advanced"
    }
    
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Surface(
            color = color,
            shape = RoundedCornerShape(16.dp)
        ) {
            Text(
                text = text,
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                style = MaterialTheme.typography.titleMedium,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
        }
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Text(
            text = "$quizCount quiz${if (quizCount != 1) "es" else ""}",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
        )
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun QuizCard(
    quiz: Quiz,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = quiz.title,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                DifficultyChip(difficulty = quiz.difficulty)
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = quiz.description,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Quiz,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${quiz.questions.size} questions",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                }
                
                quiz.timeLimit?.let { timeLimit ->
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            Icons.Default.Timer,
                            contentDescription = null,
                            tint = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f),
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(4.dp))
                        Text(
                            text = "$timeLimit min",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun DifficultyChip(difficulty: QuizDifficulty) {
    val (color, text) = when (difficulty) {
        QuizDifficulty.BEGINNER -> Color(0xFF4CAF50) to "Beginner"
        QuizDifficulty.INTERMEDIATE -> Color(0xFFFF9800) to "Intermediate"
        QuizDifficulty.ADVANCED -> Color(0xFFF44336) to "Advanced"
    }
    
    Surface(
        color = color,
        shape = RoundedCornerShape(12.dp),
        modifier = Modifier.padding(4.dp)
    ) {
        Text(
            text = text,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
            style = MaterialTheme.typography.labelSmall,
            color = Color.White,
            fontWeight = FontWeight.Bold
        )
    }
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ActiveQuizScreen(
    viewModel: QuizViewModel
) {
    val currentQuiz by viewModel.currentQuiz.collectAsState()
    val currentQuestionIndex by viewModel.currentQuestionIndex.collectAsState()
    val selectedAnswer by viewModel.selectedAnswer.collectAsState()
    val showExplanation by viewModel.showExplanation.collectAsState()
    
    val quiz = currentQuiz ?: return
    val currentQuestion = viewModel.getCurrentQuestion() ?: return
    val progress = viewModel.getProgressPercentage()

    Column(
        modifier = Modifier.fillMaxSize()
    ) {
        // Header with progress
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primaryContainer)
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = quiz.title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold
                    )
                    
                    IconButton(onClick = { viewModel.resetQuiz() }) {
                        Icon(Icons.Default.Close, contentDescription = "Close Quiz")
                    }
                }
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Question ${currentQuestionIndex + 1} of ${quiz.questions.size}",
                    style = MaterialTheme.typography.bodyMedium
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                LinearProgressIndicator(
                    progress = progress / 100f,
                    modifier = Modifier.fillMaxWidth()
                )
            }
        }
        
        Spacer(modifier = Modifier.height(16.dp))
        
        // Question Card
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = MaterialTheme.colorScheme.surfaceVariant
            )
        ) {
            Column(
                modifier = Modifier.padding(16.dp)
            ) {
                Text(
                    text = currentQuestion.question,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.padding(bottom = 16.dp)
                )
                
                currentQuestion.options.forEach { option ->
                    val isSelected = selectedAnswer == option
                    val isCorrect = option == currentQuestion.correctAnswer
                    val showCorrectAnswer = showExplanation && isCorrect
                    val showWrongAnswer = showExplanation && isSelected && !isCorrect
                    
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp)
                            .clickable(enabled = !showExplanation) {
                                viewModel.selectAnswer(option)
                            },
                        colors = CardDefaults.cardColors(
                            containerColor = when {
                                showCorrectAnswer -> Color(0xFF4CAF50)
                                showWrongAnswer -> Color(0xFFF44336)
                                isSelected -> MaterialTheme.colorScheme.surfaceVariant
                                else -> MaterialTheme.colorScheme.surface
                            }
                        )
                    ) {
                        Text(
                            text = option,
                            modifier = Modifier.padding(16.dp),
                            color = when {
                                showCorrectAnswer -> Color.White
                                showWrongAnswer -> Color.White
                                isSelected -> MaterialTheme.colorScheme.onSurfaceVariant
                                else -> MaterialTheme.colorScheme.onSurface
                            },
                            fontFamily = AfacadFontFamily
                        )
                    }
                }
                
                if (showExplanation) {
                    Spacer(modifier = Modifier.height(16.dp))
                    
                    Card(
                        colors = CardDefaults.cardColors(
                            containerColor = MaterialTheme.colorScheme.secondaryContainer
                        )
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp)
                        ) {
                            Text(
                                text = "Explanation",
                                style = MaterialTheme.typography.titleSmall,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = currentQuestion.explanation,
                                style = MaterialTheme.typography.bodyMedium
                            )
                        }
                    }
                }
            }
        }
        
        Spacer(modifier = Modifier.weight(1f))
        
        // Navigation buttons
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween
        ) {
            if (currentQuestionIndex > 0) {
                OutlinedButton(
                    onClick = { viewModel.previousQuestion() }
                ) {
                    Icon(Icons.Default.ArrowBack, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("Previous")
                }
            } else {
                Spacer(modifier = Modifier.width(1.dp))
            }
            
            if (!showExplanation && selectedAnswer != null) {
                Button(
                    onClick = { viewModel.submitAnswer() }
                ) {
                    Text("Submit")
                }
            } else if (showExplanation) {
                Button(
                    onClick = { 
                        if (currentQuestionIndex < quiz.questions.size - 1) {
                            viewModel.nextQuestion()
                        } else {
                            viewModel.finishQuiz()
                        }
                    }
                ) {
                    Text(if (currentQuestionIndex < quiz.questions.size - 1) "Next" else "Finish")
                    if (currentQuestionIndex < quiz.questions.size - 1) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Icon(Icons.Default.ArrowForward, contentDescription = null)
                    }
                }
            }
        }
    }
}

@Composable
fun QuizResultScreen(
    result: QuizResult,
    onRetryClick: () -> Unit,
    onBackToQuizzes: () -> Unit
) {
    val percentage = (result.score.toFloat() / result.totalQuestions.toFloat() * 100).toInt()
    val timeSpentMinutes = (result.timeSpent / 60000).toInt()
    val timeSpentSeconds = ((result.timeSpent % 60000) / 1000).toInt()
    
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Card(
            modifier = Modifier.fillMaxWidth(),
            colors = CardDefaults.cardColors(
                containerColor = when {
                    percentage >= 80 -> Color(0xFF4CAF50)
                    percentage >= 60 -> Color(0xFFFF9800)
                    else -> Color(0xFFF44336)
                }
            )
        ) {
            Column(
                modifier = Modifier.padding(24.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(
                    text = "Quiz Complete!",
                    style = MaterialTheme.typography.headlineMedium,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "${result.score}/${result.totalQuestions}",
                    style = MaterialTheme.typography.displayLarge,
                    color = Color.White,
                    fontWeight = FontWeight.Bold
                )
                
                Text(
                    text = "$percentage%",
                    style = MaterialTheme.typography.titleLarge,
                    color = Color.White
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = when {
                        percentage >= 80 -> "Excellent! 🎉"
                        percentage >= 60 -> "Good job! 👍"
                        else -> "Keep practicing! 📚"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = Color.White,
                    textAlign = TextAlign.Center
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "Time: ${timeSpentMinutes}m ${timeSpentSeconds}s",
                    style = MaterialTheme.typography.bodyMedium,
                    color = Color.White.copy(alpha = 0.8f)
                )
            }
        }
        
        Spacer(modifier = Modifier.height(24.dp))
        
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            OutlinedButton(
                onClick = onBackToQuizzes,
                modifier = Modifier.weight(1f)
            ) {
                Text("Back to Quizzes")
            }
            
            Button(
                onClick = onRetryClick,
                modifier = Modifier.weight(1f)
            ) {
                Text("Try Another Quiz")
            }
        }
    }
}

@Composable
fun SubjectCardQuiz(subject: String, iconResId: Int, backgroundColor: Color) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .height(84.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(id = iconResId),
                contentDescription = "$subject Icon",
                modifier = Modifier
                    .size(48.dp)
                    .padding(end = 16.dp),
                tint = Color.Unspecified
            )
            Text(
                text = subject,
                style = MaterialTheme.typography.titleMedium,
                color = Color.Black
            )
        }
    }
}
