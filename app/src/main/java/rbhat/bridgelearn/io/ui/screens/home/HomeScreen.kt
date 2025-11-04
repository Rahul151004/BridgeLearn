package rbhat.bridgelearn.io.ui.screens.home

import android.app.Activity
import androidx.activity.compose.BackHandler
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import rbhat.bridgelearn.io.ui.components.AIPromptCard
import rbhat.bridgelearn.io.domain.viewmodels.HomeViewModel
import rbhat.bridgelearn.io.R
import rbhat.bridgelearn.io.ui.components.SubjectCardRow
import rbhat.bridgelearn.io.ui.screens.Subject
import rbhat.bridgelearn.io.data.models.ContentType


@Composable
fun HomeScreen(
    onSubjectClick: (String) -> Unit,
    onNavigateToAIChat: () -> Unit = {},
    onNavigateToAIDashboard: () -> Unit = {},
    onRecommendationClick: (rbhat.bridgelearn.io.ai.models.LearningRecommendation) -> Unit = {},
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = viewModel(),
    authViewModel: rbhat.bridgelearn.io.domain.viewmodels.AuthViewModel? = null
) {
    val subjects = remember { listOf(
        Subject(
            "physics",
            "Physics",
            "Learn about forces and energy",
            R.drawable.magnet_straight
        ),
        Subject(
            "chemistry",
            "Chemistry",
            "Explore matter and reactions",
            R.drawable.flask
        ),
        Subject(
            "biology",
            "Biology",
            "Study life and living organisms",
            R.drawable.flower
        ),
        Subject(
            "computer",
            "Computer",
            "Explore different computer tools",
            R.drawable.math_operations
        )
    )}
    var showExitDialog by remember { mutableStateOf(false) }
    val activity = LocalContext.current as? Activity

    BackHandler {
        showExitDialog = true
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        Spacer(modifier = Modifier.height(56.dp))

        val userName = authViewModel?.getCurrentUser()?.name?.split(" ")?.firstOrNull() ?: "Student"
        Text(
            text = "Hello $userName",
            style = MaterialTheme.typography.headlineMedium,
            fontSize = 56.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = "Glad to see you here again!",
            style = MaterialTheme.typography.titleLarge,
            fontSize = 32.sp,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "General Science Quiz Topics",
            style = MaterialTheme.typography.titleLarge,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        LazyColumn(
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            items(subjects.chunked(2)) { subjectPair ->
                SubjectCardRow(
                    subjects = subjectPair,
                    onClick = { subject -> onSubjectClick(subject.id) }
                )
            }
            
            item {
                Spacer(modifier = Modifier.height(8.dp))
                
                // AI Recommendations Section
                AIRecommendationsSection(
                    onNavigateToAIDashboard = onNavigateToAIDashboard,
                    onRecommendationClick = onRecommendationClick
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = "Ask your doubts",
                    style = MaterialTheme.typography.titleLarge,
                    modifier = Modifier.padding(bottom = 8.dp)
                )

                val promptState by viewModel.promptState.collectAsState()
                
                AIPromptCard(
                    onPromptSubmit = { prompt ->
                        viewModel.sendPrompt(prompt)
                    },
                    promptState = promptState,
                    onClearState = { viewModel.clearPromptState() },
                    onNavigateToChat = onNavigateToAIChat
                )
            }
        }
        if (showExitDialog) {
            AlertDialog(
                onDismissRequest = { showExitDialog = false },
                title = { Text("Exit App") },
                text = { Text("Are you sure you want to exit?") },
                confirmButton = {
                    TextButton(onClick = {
                        activity?.finish()
                    }) {
                        Text("Yes")
                    }
                },
                dismissButton = {
                    TextButton(onClick = { showExitDialog = false }) {
                        Text("No")
                    }
                }
            )
        }
    }
}

@Composable
fun AIRecommendationsSection(
    onNavigateToAIDashboard: () -> Unit = {},
    onRecommendationClick: (rbhat.bridgelearn.io.ai.models.LearningRecommendation) -> Unit = {}
) {
    val aiViewModel: rbhat.bridgelearn.io.ai.viewmodel.AIViewModel = viewModel()
    val recommendations by aiViewModel.recommendations.collectAsState()
    
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "AI Recommendations",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(bottom = 8.dp)
            )
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                TextButton(onClick = onNavigateToAIDashboard) {
                    Icon(
                        Icons.Default.AutoAwesome,
                        contentDescription = "AI Dashboard",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(16.dp)
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text("View All")
                }
            }
        }
        
        if (recommendations.isNotEmpty()) {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(recommendations.take(3)) { recommendation ->
                    HomeRecommendationCard(
                        recommendation = recommendation,
                        onClick = { onRecommendationClick(recommendation) }
                    )
                }
            }
        } else {
            Card(
                modifier = Modifier.fillMaxWidth(),
                colors = CardDefaults.cardColors(
                    containerColor = MaterialTheme.colorScheme.surfaceVariant
                )
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Icon(
                        Icons.Default.Psychology,
                        contentDescription = "AI",
                        modifier = Modifier.size(48.dp),
                        tint = MaterialTheme.colorScheme.primary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Take a few quizzes to get personalized AI recommendations!",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    TextButton(onClick = onNavigateToAIDashboard) {
                        Text("Explore AI Features")
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeRecommendationCard(
    recommendation: rbhat.bridgelearn.io.ai.models.LearningRecommendation,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(200.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = when (recommendation.priority) {
                rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.errorContainer
                rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> MaterialTheme.colorScheme.primaryContainer
                else -> MaterialTheme.colorScheme.secondaryContainer
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Text(
                    text = recommendation.title,
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.weight(1f),
                    color = when (recommendation.priority) {
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer
                        else -> MaterialTheme.colorScheme.onSecondaryContainer
                    }
                )
                
                Surface(
                    color = when (recommendation.priority) {
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> Color.Red
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> Color(0xFFFF9800) //Orange
                        else -> Color.Blue
                    },
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = recommendation.priority.name.take(1),
                        modifier = Modifier.padding(horizontal = 4.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(4.dp))
            
            Text(
                text = recommendation.subject,
                style = MaterialTheme.typography.bodySmall,
                color = when (recommendation.priority) {
                    rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                    rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    else -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                }
            )
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Row(
                verticalAlignment = Alignment.CenterVertically
            ) {
                Icon(
                    Icons.Default.Schedule,
                    contentDescription = "Time",
                    modifier = Modifier.size(14.dp),
                    tint = when (recommendation.priority) {
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.7f)
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    }
                )
                Spacer(modifier = Modifier.width(4.dp))
                Text(
                    text = "${recommendation.estimatedTime} min",
                    style = MaterialTheme.typography.bodySmall,
                    color = when (recommendation.priority) {
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.7f)
                        rbhat.bridgelearn.io.ai.models.RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                        else -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                    }
                )
            }
        }
    }
}

// Navigation helper function for recommendations
fun navigateToRecommendationContent(navController: NavController, recommendation: rbhat.bridgelearn.io.ai.models.LearningRecommendation) {
    // Navigate based on content type and ID
    when (recommendation.contentType) {
        ContentType.READING -> {
            // Navigate to reading content based on subject or contentId
            when {
                recommendation.contentId.contains("HumanBody") || recommendation.subject == "Biology" -> 
                    navController.navigate("HumanBodySystems")
                recommendation.contentId.contains("Programming") || recommendation.subject == "Computer Science" -> 
                    navController.navigate("ProgrammingBasics")
                recommendation.contentId == "HumanBodySystems" -> navController.navigate("HumanBodySystems")
                recommendation.contentId == "ProgrammingBasics" -> navController.navigate("ProgrammingBasics")
                else -> navController.navigate("learn")
            }
        }
        ContentType.SIMULATION -> {
            // Navigate to simulations based on subject or contentId
            when {
                recommendation.contentId.contains("Cell") || recommendation.contentId.contains("biology") -> 
                    navController.navigate("CellStructure")
                recommendation.contentId.contains("Binary") || recommendation.contentId.contains("cs_") -> 
                    navController.navigate("BinaryConverter")
                recommendation.contentId.contains("Pendulum") || recommendation.contentId.contains("physics") -> 
                    navController.navigate("Pendulum")
                recommendation.contentId.contains("Spring") -> 
                    navController.navigate("Spring")
                recommendation.contentId.contains("Interactive") || recommendation.contentId.contains("chemistry") -> 
                    navController.navigate("Interactive")
                recommendation.contentId.contains("Newton") -> 
                    navController.navigate("NewtonLaws")
                recommendation.contentId.contains("Energy") -> 
                    navController.navigate("EnergyConservation")
                recommendation.contentId.contains("Chemical") || recommendation.contentId.contains("Bonding") -> 
                    navController.navigate("ChemicalBonding")
                recommendation.contentId.contains("Periodic") -> 
                    navController.navigate("PeriodicTable")
                // Direct matches
                recommendation.contentId == "Interactive" -> navController.navigate("Interactive")
                recommendation.contentId == "Pendulum" -> navController.navigate("Pendulum")
                recommendation.contentId == "Spring" -> navController.navigate("Spring")
                recommendation.contentId == "CellStructure" -> navController.navigate("CellStructure")
                recommendation.contentId == "BinaryConverter" -> navController.navigate("BinaryConverter")
                else -> navController.navigate("learn")
            }
        }
        ContentType.VIDEO -> {
            // Navigate to video content (in learn section)
            navController.navigate("learn")
        }
        ContentType.PRACTICE -> {
            // Navigate to practice content (could be quizzes or simulations)
            navController.navigate("quiz")
        }
    }
}