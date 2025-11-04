package rbhat.bridgelearn.io.ui.screens.ai

import androidx.compose.foundation.background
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
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import rbhat.bridgelearn.io.ai.models.*
import rbhat.bridgelearn.io.ai.viewmodel.AIViewModel
import rbhat.bridgelearn.io.data.models.ContentType

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AIDashboardScreen(
    navController: NavController,
    viewModel: AIViewModel = viewModel()
) {
    val recommendations by viewModel.recommendations.collectAsState()
    val insights by viewModel.insights.collectAsState()
    val topicMastery by viewModel.topicMastery.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.error.collectAsState()
    
    Column(modifier = Modifier.fillMaxSize()) {
        // Top App Bar
        TopAppBar(
            title = { 
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Psychology,
                        contentDescription = "AI",
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.size(24.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text("AI Learning Assistant")
                }
            },
            actions = {
                IconButton(onClick = { viewModel.refreshRecommendations() }) {
                    Icon(
                        Icons.Default.Refresh, 
                        contentDescription = "Refresh",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        )
        
        if (isLoading) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator()
            }
        } else {
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Error message
                error?.let { errorMessage ->
                    item {
                        Card(
                            colors = CardDefaults.cardColors(
                                containerColor = MaterialTheme.colorScheme.errorContainer
                            )
                        ) {
                            Row(
                                modifier = Modifier.padding(16.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    Icons.Default.Error,
                                    contentDescription = "Error",
                                    tint = MaterialTheme.colorScheme.error
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = errorMessage,
                                    color = MaterialTheme.colorScheme.onErrorContainer
                                )
                                Spacer(modifier = Modifier.weight(1f))
                                TextButton(onClick = { viewModel.clearError() }) {
                                    Text("Dismiss")
                                }
                            }
                        }
                    }
                }
                
                // Quick Stats
                item {
                    QuickStatsSection(topicMastery)
                }
                
                // Priority Recommendations
                item {
                    RecommendationsSection(
                        recommendations = recommendations,
                        onRecommendationClick = { recommendation ->
                            // Navigate to the recommended content
                            navigateToContent(navController, recommendation)
                        },
                        onMarkCompleted = { recommendationId ->
                            viewModel.markRecommendationCompleted(recommendationId)
                        }
                    )
                }
                
                // Learning Insights
                item {
                    InsightsSection(insights)
                }
                
                // Topic Mastery
                item {
                    TopicMasterySection(topicMastery)
                }
            }
        }
    }
}

@Composable
fun QuickStatsSection(topicMastery: List<TopicMastery>) {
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
                text = "Learning Overview",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(
                    title = "Topics Mastered",
                    value = topicMastery.count { it.masteryLevel >= 0.8f }.toString(),
                    icon = Icons.Default.CheckCircle,
                    color = Color.Green
                )
                
                StatItem(
                    title = "In Progress",
                    value = topicMastery.count { it.masteryLevel in 0.3f..0.8f }.toString(),
                    icon = Icons.Default.Schedule,
                    color = Color(0xFFFF9800) // Orange
                )
                
                StatItem(
                    title = "Need Focus",
                    value = topicMastery.count { it.masteryLevel < 0.3f }.toString(),
                    icon = Icons.Default.Warning,
                    color = Color.Red
                )
            }
        }
    }
}

@Composable
fun StatItem(
    title: String,
    value: String,
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    color: Color
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            icon,
            contentDescription = title,
            tint = color,
            modifier = Modifier.size(32.dp)
        )
        Spacer(modifier = Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            color = color
        )
        Text(
            text = title,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
        )
    }
}

@Composable
fun RecommendationsSection(
    recommendations: List<LearningRecommendation>,
    onRecommendationClick: (LearningRecommendation) -> Unit,
    onMarkCompleted: (String) -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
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
                    text = "Recommended for You",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                
                Icon(
                    Icons.Default.AutoAwesome,
                    contentDescription = "AI Powered",
                    tint = MaterialTheme.colorScheme.primary,
                    modifier = Modifier.size(20.dp)
                )
            }
            
            Spacer(modifier = Modifier.height(12.dp))
            
            if (recommendations.isEmpty()) {
                Text(
                    text = "Take a few quizzes to get personalized recommendations!",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                )
            } else {
                LazyRow(
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(recommendations.take(5)) { recommendation ->
                        RecommendationCard(
                            recommendation = recommendation,
                            onClick = { onRecommendationClick(recommendation) },
                            onMarkCompleted = { onMarkCompleted(recommendation.id) }
                        )
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecommendationCard(
    recommendation: LearningRecommendation,
    onClick: () -> Unit,
    onMarkCompleted: () -> Unit
) {
    Card(
        modifier = Modifier
            .width(280.dp)
            .clickable { onClick() },
        colors = CardDefaults.cardColors(
            containerColor = when (recommendation.priority) {
                RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.errorContainer
                RecommendationPriority.HIGH -> MaterialTheme.colorScheme.primaryContainer
                RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.secondaryContainer
                RecommendationPriority.LOW -> MaterialTheme.colorScheme.surfaceVariant
            }
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Top
            ) {
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = recommendation.title,
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold,
                        color = when (recommendation.priority) {
                            RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer
                            RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer
                            RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer
                            RecommendationPriority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant
                        }
                    )
                    
                    Text(
                        text = recommendation.subject,
                        style = MaterialTheme.typography.bodySmall,
                        color = when (recommendation.priority) {
                            RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.7f)
                            RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        }
                    )
                }
                
                Surface(
                    color = when (recommendation.priority) {
                        RecommendationPriority.CRITICAL -> Color(0xFFF44336) // Red
                        RecommendationPriority.HIGH -> Color(0xFFFF9800) // Orange
                        RecommendationPriority.MEDIUM -> Color(0xFF2196F3) // Blue
                        RecommendationPriority.LOW -> Color(0xFF9E9E9E) // Gray
                    },
                    shape = RoundedCornerShape(8.dp)
                ) {
                    Text(
                        text = recommendation.priority.name,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color.White
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(8.dp))
            
            Text(
                text = recommendation.reason,
                style = MaterialTheme.typography.bodySmall,
                color = when (recommendation.priority) {
                    RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.8f)
                    RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.8f)
                    RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                    RecommendationPriority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                }
            )
            
            Spacer(modifier = Modifier.height(12.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Default.Schedule,
                        contentDescription = "Time",
                        modifier = Modifier.size(16.dp),
                        tint = when (recommendation.priority) {
                            RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.7f)
                            RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        }
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = "${recommendation.estimatedTime} min",
                        style = MaterialTheme.typography.bodySmall,
                        color = when (recommendation.priority) {
                            RecommendationPriority.CRITICAL -> MaterialTheme.colorScheme.onErrorContainer.copy(alpha = 0.7f)
                            RecommendationPriority.HIGH -> MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.MEDIUM -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.7f)
                            RecommendationPriority.LOW -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                        }
                    )
                }
                
                IconButton(
                    onClick = onMarkCompleted,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        Icons.Default.Done,
                        contentDescription = "Mark Complete",
                        modifier = Modifier.size(16.dp),
                        tint = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }
    }
}

@Composable
fun InsightsSection(insights: List<LearningInsight>) {
    if (insights.isNotEmpty()) {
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
                    text = "Learning Insights",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                insights.take(3).forEach { insight ->
                    InsightItem(insight)
                    Spacer(modifier = Modifier.height(8.dp))
                }
            }
        }
    }
}

@Composable
fun InsightItem(insight: LearningInsight) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.Top
    ) {
        Icon(
            when (insight.type) {
                InsightType.KNOWLEDGE_GAP -> Icons.Default.Warning
                InsightType.STRENGTH_AREA -> Icons.Default.Star
                InsightType.LEARNING_PATTERN -> Icons.Default.TrendingUp
                InsightType.PERFORMANCE_TREND -> Icons.Default.Analytics
                InsightType.STUDY_SUGGESTION -> Icons.Default.Lightbulb
            },
            contentDescription = insight.type.name,
            modifier = Modifier.size(20.dp),
            tint = MaterialTheme.colorScheme.primary
        )
        
        Spacer(modifier = Modifier.width(12.dp))
        
        Column {
            Text(
                text = insight.title,
                style = MaterialTheme.typography.bodyMedium,
                fontWeight = FontWeight.Medium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            Text(
                text = insight.description,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
            )
        }
    }
}

@Composable
fun TopicMasterySection(topicMastery: List<TopicMastery>) {
    if (topicMastery.isNotEmpty()) {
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
                    text = "Topic Mastery",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold
                )
                
                Spacer(modifier = Modifier.height(12.dp))
                
                topicMastery.forEach { mastery ->
                    TopicMasteryItem(mastery)
                    Spacer(modifier = Modifier.height(12.dp))
                }
            }
        }
    }
}

@Composable
fun TopicMasteryItem(mastery: TopicMastery) {
    val isUnattempted = mastery.questionsAnswered == 0
    
    Column {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column {
                Text(
                    text = mastery.topic,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium
                )
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = mastery.subject,
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.7f)
                    )
                    if (isUnattempted) {
                        Spacer(modifier = Modifier.width(8.dp))
                        Surface(
                            color = MaterialTheme.colorScheme.outline.copy(alpha = 0.3f),
                            shape = RoundedCornerShape(4.dp)
                        ) {
                            Text(
                                text = "Not attempted",
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.6f)
                            )
                        }
                    } else {
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = "${mastery.questionsAnswered} questions",
                            style = MaterialTheme.typography.labelSmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.5f)
                        )
                    }
                }
            }
            
            if (isUnattempted) {
                Text(
                    text = "—",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.4f)
                )
            } else {
                Text(
                    text = "${(mastery.masteryLevel * 100).toInt()}%",
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = when {
                        mastery.masteryLevel >= 0.8f -> Color(0xFF4CAF50) // Green
                        mastery.masteryLevel >= 0.5f -> Color(0xFFFF9800) // Orange
                        else -> Color(0xFFF44336) // Red
                    }
                )
            }
        }
        
        Spacer(modifier = Modifier.height(4.dp))
        
        if (isUnattempted) {
            // Show dashed line for unattempted subjects
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .background(
                        MaterialTheme.colorScheme.outline.copy(alpha = 0.2f),
                        RoundedCornerShape(2.dp)
                    )
            )
        } else {
            LinearProgressIndicator(
                progress = mastery.masteryLevel,
                modifier = Modifier.fillMaxWidth(),
                color = when {
                    mastery.masteryLevel >= 0.8f -> Color(0xFF4CAF50) // Green
                    mastery.masteryLevel >= 0.5f -> Color(0xFFFF9800) // Orange
                    else -> Color(0xFFF44336) // Red
                }
            )
        }
    }
}

private fun navigateToContent(navController: NavController, recommendation: LearningRecommendation) {
    // Navigate based on content type and ID
    when (recommendation.contentType) {
        ContentType.READING -> {
            // Navigate to reading content
            when (recommendation.contentId) {
                "HumanBodySystems" -> navController.navigate("HumanBodySystems")
                "ProgrammingBasics" -> navController.navigate("ProgrammingBasics")
                else -> navController.navigate("learn")
            }
        }
        ContentType.SIMULATION -> {
            // Navigate to simulations
            when (recommendation.contentId) {
                "Interactive" -> navController.navigate("Interactive")
                "Pendulum" -> navController.navigate("Pendulum")
                "Spring" -> navController.navigate("Spring")
                "CellStructure" -> navController.navigate("CellStructure")
                "BinaryConverter" -> navController.navigate("BinaryConverter")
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
