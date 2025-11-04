package rbhat.bridgelearn.io.ui.screens.learn

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import rbhat.bridgelearn.io.data.models.LearnSubject
import rbhat.bridgelearn.io.domain.viewmodels.LearnViewModel
import rbhat.bridgelearn.io.data.models.LearningContent
import rbhat.bridgelearn.io.data.models.ContentType
import rbhat.bridgelearn.io.R
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.style.TextAlign

@Composable
fun LearnScreen(
    navController: NavController,
    viewModel: LearnViewModel = viewModel()
) {
    val selectedSubject by viewModel.selectedSubject.collectAsState()

    Column(modifier = Modifier.fillMaxSize()) {
        if (selectedSubject == null) {
            LearnDashboard(
                subjects = viewModel.subjects,
                onSubjectSelect = { viewModel.selectSubject(it) }
            )
        } else {
            SubjectLearningContent(
                subject = selectedSubject!!,
                onBackPress = { viewModel.clearSelectedSubject() },
                navController
            )
        }
    }
}

@Composable
fun LearnDashboard(
    subjects: List<LearnSubject>,
    onSubjectSelect: (LearnSubject) -> Unit
) {
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text(
                text = "Interactive Learning",
                style = MaterialTheme.typography.headlineMedium
            )
        }

        items(subjects) { subject ->
            SubjectCard(
                subject = subject,
                onClick = { onSubjectSelect(subject) }
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectCard(
    subject: LearnSubject,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        onClick = onClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Icon for the subject
            Icon(
                painter = painterResource(id = subject.drawableResId), // Pass the icon resource ID
                contentDescription = "${subject.name} Icon",
                tint = Color.White, // Optional: Set icon color
                modifier = Modifier
                    .size(48.dp) // Adjust size as needed
                    .padding(end = 16.dp) // Add spacing between the icon and text
            )

            Column(
                modifier = Modifier.weight(1f) // Ensures text takes the remaining space
            ) {
                Text(
                    text = subject.name,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
                Text(
                    text = subject.description,
                    color = Color.White,
                    style = MaterialTheme.typography.bodyMedium
                )
                LinearProgressIndicator(
                    progress = subject.learningContent.map { it.progress }.average().toFloat(),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 12.dp),
                    color = Color.White
                )
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubjectLearningContent(
    subject: LearnSubject,
    onBackPress: () -> Unit,
    navController: NavController
) {
    var selectedTab by remember { mutableStateOf(0) }
    val tabs = listOf("Readings", "Simulations", "Videos")
    
    Column(modifier = Modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text(subject.name) },
            navigationIcon = {
                IconButton(onClick = onBackPress) {
                    Icon(
                        Icons.Default.ArrowBack, 
                        "Back",
                        tint = MaterialTheme.colorScheme.onSurface
                    )
                }
            }
        )

        // Tab Row for content categories
        TabRow(selectedTabIndex = selectedTab) {
            tabs.forEachIndexed { index, title ->
                Tab(
                    selected = selectedTab == index,
                    onClick = { selectedTab = index },
                    text = { Text(title) }
                )
            }
        }

        // Content based on selected tab
        when (selectedTab) {
            0 -> ReadingsContent(subject, navController)
            1 -> SimulationsContent(subject, navController)
            2 -> VideosContent(subject, navController)
        }
    }
}

@Composable
fun ReadingsContent(subject: LearnSubject, navController: NavController) {
    val readingContent = subject.learningContent.filter { it.type.name == "READING" }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (readingContent.isEmpty()) {
            item {
                EmptyStateCard("No reading materials available yet")
            }
        } else {
            items(readingContent) { content ->
                LearningContentCard(content, navController, subject)
            }
        }
    }
}

@Composable
fun SimulationsContent(subject: LearnSubject, navController: NavController) {
    val simulationContent = subject.learningContent.filter { it.type.name == "SIMULATION" }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (simulationContent.isEmpty()) {
            item {
                EmptyStateCard("No simulations available yet")
            }
        } else {
            items(simulationContent) { content ->
                LearningContentCard(content, navController, subject)
            }
        }
    }
}

@Composable
fun VideosContent(subject: LearnSubject, navController: NavController) {
    val videoContent = subject.learningContent.filter { it.type.name == "VIDEO" }
    
    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (videoContent.isEmpty()) {
            item {
                EmptyStateCard("No video content available yet")
            }
        } else {
            items(videoContent) { content ->
                LearningContentCard(content, navController, subject)
            }
        }
    }
}



@Composable
fun EmptyStateCard(message: String) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Icon(
                Icons.Default.Info,
                contentDescription = null,
                tint = Color.White.copy(alpha = 0.6f),
                modifier = Modifier.size(48.dp)
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = message,
                style = MaterialTheme.typography.bodyLarge,
                color = Color.White.copy(alpha = 0.8f),
                textAlign = androidx.compose.ui.text.style.TextAlign.Center
            )
        }
    }
}

@Composable
fun LearningContentCard(content: LearningContent, navController: NavController, subject: LearnSubject) {
    val context = LocalContext.current
    
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable {
                when {
                    // Handle video content - open YouTube directly
                    content.type == ContentType.VIDEO -> {
                        val videoUrl = getVideoUrlForContent(content.title, subject.name)
                        if (videoUrl.isNotEmpty()) {
                            openVideoExternally(context, videoUrl)
                            // Track lesson completion for videos
                            trackLessonCompletion(context)
                        }
                    }
                    // Handle simulation content
                    content.title == "Acids and Base Simulator" -> {
                        navController.navigate("Interactive")
                        trackLessonCompletion(context)
                    }
                    content.title == "Pendulum Simulator" -> {
                        navController.navigate("Pendulum")
                        trackLessonCompletion(context)
                    }
                    content.title == "Spring Simulator" -> {
                        navController.navigate("Spring")
                        trackLessonCompletion(context)
                    }
                    content.title == "Periodic Table" -> {
                        navController.navigate("PeriodicTable")
                        trackLessonCompletion(context)
                    }
                    content.title == "Energy Conservation" -> {
                        navController.navigate("EnergyConservation")
                        trackLessonCompletion(context)
                    }
                    content.title == "Newton's Laws" -> {
                        navController.navigate("NewtonLaws")
                        trackLessonCompletion(context)
                    }
                    content.title == "Chemical Bonding" -> {
                        navController.navigate("ChemicalBonding")
                        trackLessonCompletion(context)
                    }
                    content.title == "Cell Structure Simulator" -> {
                        navController.navigate("CellStructure")
                        trackLessonCompletion(context)
                    }
                    content.title == "Binary Converter" -> {
                        navController.navigate("BinaryConverter")
                        trackLessonCompletion(context)
                    }
                    // Handle reading content
                    content.title == "Human Body Systems" -> {
                        navController.navigate("HumanBodySystems")
                        trackLessonCompletion(context)
                    }
                    content.title == "Programming Basics" -> {
                        navController.navigate("ProgrammingBasics")
                        trackLessonCompletion(context)
                    }
                }
            },
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                painter = painterResource(
                    id = when (content.type.name) {
                        "READING" -> R.drawable.book_open_text
                        "SIMULATION" -> R.drawable.waves
                        "VIDEO" -> R.drawable.monitor_play
                        else -> R.drawable.ic_launcher_foreground
                    }
                ),
                contentDescription = "${content.type.name} Icon",
                tint = Color.White,
                modifier = Modifier
                    .size(48.dp)
                    .padding(end = 16.dp)
            )

            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = content.title,
                    color = Color.White,
                    style = MaterialTheme.typography.titleMedium
                )
                LinearProgressIndicator(
                    progress = content.progress,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(top = 8.dp)
                )
            }
        }
    }
}



// Video URL mappings - Easy to update with your YouTube links
private val videoUrls = mapOf(
    // Physics Videos
    "Introduction to Forces" to "https://www.youtube.com/watch?v=CyHTYdgWXzI", // Forces and Motion basics
    
    // Chemistry Videos  
    "Atomic Structure" to "https://www.youtube.com/watch?v=h6LPAwAmnCQ", // Atomic structure fundamentals
    
    // Biology Videos
    "Cell Structure" to "https://www.youtube.com/watch?v=jsDxw63QqK0", // Cell biology basics
    
    // Computer Science Videos
    "Computer Basics" to "https://www.youtube.com/watch?v=CNFK86hJRfE", // Computer fundamentals
    
    // Additional fallback videos for testing
    "Forces and Motion" to "https://www.youtube.com/watch?v=CyHTYdgWXzI",
    "Chemistry Basics" to "https://www.youtube.com/watch?v=h6LPAwAmnCQ",
    "Biology Introduction" to "https://www.youtube.com/watch?v=jsDxw63QqK0",
    "Programming Introduction" to "https://www.youtube.com/watch?v=CNFK86hJRfE"
)

// Helper function to get YouTube URLs for video content
private fun getVideoUrlForContent(contentTitle: String, subject: String): String {
    val url = videoUrls[contentTitle] ?: ""
    // Debug logging
    android.util.Log.d("VideoDebug", "Looking for video: '$contentTitle' in subject: '$subject' -> URL: '$url'")
    return url
}

// Helper function to open video externally (YouTube app or browser)
private fun openVideoExternally(context: Context, videoUrl: String) {
    android.util.Log.d("VideoDebug", "Attempting to open video URL: $videoUrl")
    
    if (videoUrl.isEmpty()) {
        android.util.Log.e("VideoDebug", "Video URL is empty!")
        android.widget.Toast.makeText(context, "Video not available", android.widget.Toast.LENGTH_SHORT).show()
        return
    }
    
    try {
        // Create a simple intent to view the URL
        val intent = Intent(Intent.ACTION_VIEW, Uri.parse(videoUrl))
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        
        // Check if any app can handle this intent
        val packageManager = context.packageManager
        val activities = packageManager.queryIntentActivities(intent, 0)
        
        android.util.Log.d("VideoDebug", "Found ${activities.size} apps that can handle the URL")
        
        if (activities.isNotEmpty()) {
            // Start the intent - let the system choose the app
            context.startActivity(intent)
            android.util.Log.d("VideoDebug", "Successfully started intent")
            android.widget.Toast.makeText(context, "Opening video...", android.widget.Toast.LENGTH_SHORT).show()
        } else {
            // No apps can handle the URL, try multiple fallback approaches
            android.util.Log.w("VideoDebug", "No apps found, trying fallback approaches")
            
            // Try 1: Force with Intent.createChooser
            try {
                val chooserIntent = Intent.createChooser(intent, "Open video with:")
                chooserIntent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                context.startActivity(chooserIntent)
                android.util.Log.d("VideoDebug", "Successfully started chooser intent")
                android.widget.Toast.makeText(context, "Opening video...", android.widget.Toast.LENGTH_SHORT).show()
                return
            } catch (e: Exception) {
                android.util.Log.w("VideoDebug", "Chooser intent failed", e)
            }
            
            // Try 2: Direct browser intent with BROWSABLE category
            try {
                val browserIntent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(videoUrl)
                    addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    addCategory(Intent.CATEGORY_BROWSABLE)
                }
                context.startActivity(browserIntent)
                android.util.Log.d("VideoDebug", "Successfully started browser intent")
                android.widget.Toast.makeText(context, "Opening in browser...", android.widget.Toast.LENGTH_SHORT).show()
            } catch (e: Exception) {
                android.util.Log.e("VideoDebug", "All methods failed", e)
                android.widget.Toast.makeText(
                    context, 
                    "Please install a web browser or YouTube app to view videos", 
                    android.widget.Toast.LENGTH_LONG
                ).show()
            }
        }
        
    } catch (e: Exception) {
        android.util.Log.e("VideoDebug", "Error opening video", e)
        android.widget.Toast.makeText(
            context, 
            "Unable to open video. Please check if you have a browser installed.", 
            android.widget.Toast.LENGTH_LONG
        ).show()
    }
}
// Helper function to track lesson completion
private fun trackLessonCompletion(context: Context) {
    // Get current user and increment lesson count
    val sharedPreferences = context.getSharedPreferences("auth_prefs", Context.MODE_PRIVATE)
    val currentUserId = sharedPreferences.getString("current_user_id", null)
    
    if (currentUserId != null) {
        val quizStatsRepository = rbhat.bridgelearn.io.data.repository.QuizStatsRepository(context)
        quizStatsRepository.incrementCompletedLessons(currentUserId)
    }
}
