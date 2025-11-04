package rbhat.bridgelearn.io.ui.screens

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
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import rbhat.bridgelearn.io.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectScreen(
    subjectId: String,
    onNavigateBack: () -> Unit,
    modifier: Modifier = Modifier
) {
    val subject = remember(subjectId) {
        when (subjectId) {
            "physics" -> Subject(
                "physics",
                "Physics",
                "Learn about forces and energy",
                R.drawable.magnet_straight
            )
            "chemistry" -> Subject(
                "chemistry",
                "Chemistry",
                "Explore matter and reactions",
                R.drawable.flask
            )
            "biology" -> Subject(
                "biology",
                "Biology",
                "Learn about human body and animals",
                R.drawable.flower
            )
            "computer" -> Subject(
                "computer",
                "Computer",
                "Explore different types of computer tools",
                R.drawable.math_operations
            )
            else -> Subject(
                "unknown",
                "Unknown Subject",
                "Subject not found",
                R.drawable.ic_launcher_foreground
            )
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(subject.name) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                    }
                }
            )
        }
    ) { padding ->
        LazyColumn(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(16.dp)
        ) {
            item {
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(bottom = 16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primaryContainer
                    )
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp)
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            modifier = Modifier.padding(bottom = 8.dp)
                        ) {
                            Icon(
                                imageVector = when (subjectId) {
                                    "physics" -> Icons.Default.Science
                                    "chemistry" -> Icons.Default.Biotech
                                    "biology" -> Icons.Default.Eco
                                    "computer" -> Icons.Default.Computer
                                    else -> Icons.Default.School
                                },
                                contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary,
                                modifier = Modifier
                                    .size(32.dp)
                                    .padding(end = 12.dp)
                            )
                            Text(
                                text = "Overview",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.onPrimaryContainer
                            )
                        }
                        Text(
                            text = subject.description,
                            color = MaterialTheme.colorScheme.onPrimaryContainer,
                            style = MaterialTheme.typography.bodyLarge
                        )
                    }
                }
            }

            // Add more content specific to each subject
            item {
                Text(
                    text = "Learning Materials",
                    style = MaterialTheme.typography.titleLarge,
                    color = MaterialTheme.colorScheme.onBackground,
                    modifier = Modifier.padding(vertical = 8.dp)
                )
            }

            // Subject-specific content
            val topics = when (subjectId) {
                "physics" -> listOf(
                    TopicItem("Forces and Motion", "Learn about Newton's laws and forces", "video"),
                    TopicItem("Energy Conservation", "Understand kinetic and potential energy", "reading"),
                    TopicItem("Pendulum Simulator", "Interactive pendulum simulation", "simulation"),
                    TopicItem("Spring Simulator", "Explore spring mechanics", "simulation"),
                    TopicItem("Newton's Laws Simulation", "Interactive physics simulation", "simulation")
                )
                "chemistry" -> listOf(
                    TopicItem("Atomic Structure", "Learn about atoms and elements", "video"),
                    TopicItem("Periodic Table", "Explore the periodic table", "reading"),
                    TopicItem("Acids and Bases", "Interactive chemistry lab", "simulation"),
                    TopicItem("Chemical Bonding", "Understand ionic and covalent bonds", "simulation")
                )
                "biology" -> listOf(
                    TopicItem("Cell Structure", "Learn about plant and animal cells", "video"),
                    TopicItem("Human Body Systems", "Explore body systems", "reading"),
                    TopicItem("Photosynthesis", "Understand how plants make food", "video"),
                    TopicItem("Cell Division", "Learn about mitosis and meiosis", "reading")
                )
                "computer" -> listOf(
                    TopicItem("Computer Basics", "Introduction to computers", "video"),
                    TopicItem("Binary Numbers", "Learn the computer number system", "reading"),
                    TopicItem("Programming Concepts", "Basic programming ideas", "video"),
                    TopicItem("Internet Safety", "Stay safe online", "reading")
                )
                else -> listOf(
                    TopicItem("Coming Soon", "More content will be added soon", "reading")
                )
            }

            items(topics) { topic ->
                TopicCard(
                    title = topic.title,
                    description = topic.description,
                    type = topic.type
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopicCard(
    title: String,
    description: String,
    type: String = "reading"
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp)
            .clickable { /* TODO: Add navigation logic */ },
        colors = CardDefaults.cardColors(
            containerColor = when (type) {
                "video" -> MaterialTheme.colorScheme.secondaryContainer
                "simulation" -> MaterialTheme.colorScheme.tertiaryContainer
                "reading" -> MaterialTheme.colorScheme.surfaceVariant
                else -> MaterialTheme.colorScheme.surfaceVariant
            }
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (type) {
                    "video" -> Icons.Default.PlayArrow
                    "simulation" -> Icons.Default.Science
                    "reading" -> Icons.Default.MenuBook
                    else -> Icons.Default.Article
                },
                contentDescription = null,
                tint = when (type) {
                    "video" -> MaterialTheme.colorScheme.onSecondaryContainer
                    "simulation" -> MaterialTheme.colorScheme.onTertiaryContainer
                    "reading" -> MaterialTheme.colorScheme.onSurfaceVariant
                    else -> MaterialTheme.colorScheme.onSurfaceVariant
                },
                modifier = Modifier
                    .size(40.dp)
                    .padding(end = 16.dp)
            )
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Row(
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = when (type) {
                            "video" -> MaterialTheme.colorScheme.onSecondaryContainer
                            "simulation" -> MaterialTheme.colorScheme.onTertiaryContainer
                            "reading" -> MaterialTheme.colorScheme.onSurfaceVariant
                            else -> MaterialTheme.colorScheme.onSurfaceVariant
                        },
                        modifier = Modifier.weight(1f)
                    )
                    
                    Surface(
                        color = when (type) {
                            "video" -> MaterialTheme.colorScheme.secondary
                            "simulation" -> MaterialTheme.colorScheme.tertiary
                            "reading" -> MaterialTheme.colorScheme.primary
                            else -> MaterialTheme.colorScheme.primary
                        },
                        shape = RoundedCornerShape(8.dp)
                    ) {
                        Text(
                            text = type.uppercase(),
                            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp),
                            style = MaterialTheme.typography.labelSmall,
                            color = when (type) {
                                "video" -> MaterialTheme.colorScheme.onSecondary
                                "simulation" -> MaterialTheme.colorScheme.onTertiary
                                "reading" -> MaterialTheme.colorScheme.onPrimary
                                else -> MaterialTheme.colorScheme.onPrimary
                            }
                        )
                    }
                }
                
                Spacer(modifier = Modifier.height(4.dp))
                
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodyMedium,
                    color = when (type) {
                        "video" -> MaterialTheme.colorScheme.onSecondaryContainer.copy(alpha = 0.8f)
                        "simulation" -> MaterialTheme.colorScheme.onTertiaryContainer.copy(alpha = 0.8f)
                        "reading" -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                        else -> MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.8f)
                    }
                )
            }
        }
    }
}

// Data classes needed for the screens
data class Subject(
    val id: String,
    val name: String,
    val description: String,
    val drawableResId: Int
)

data class Question(
    val text: String,
    val options: List<String>,
    val correctAnswer: String
)

data class TopicItem(
    val title: String,
    val description: String,
    val type: String
)
