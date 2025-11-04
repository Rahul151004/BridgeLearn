package rbhat.bridgelearn.io.ui.screens.profile

import android.app.Application
import android.content.Context
import android.net.Uri
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewModelScope
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import coil.compose.AsyncImage
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import rbhat.bridgelearn.io.R
import rbhat.bridgelearn.io.data.models.UserPreferences
import rbhat.bridgelearn.io.data.models.AccessibilityOptions

// Data Classes
data class UserProfile(
    val id: String,
    val name: String,
    val email: String,
    val grade: String,
    val bio: String = "",
    val completedLessons: Int = 0,
    val quizzesTaken: Int = 0,
    val averageScore: Float = 0f,
    val learningStreak: Int = 0,
    val preferences: UserPreferences = UserPreferences()
)

data class Achievement(
    val id: String,
    val title: String,
    val description: String,
    val icon: @Composable () -> Unit,
    val isUnlocked: Boolean,
    val progress: Float = 0f
)

class ProfileViewModelFactory(private val application: Application) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(ProfileViewModel::class.java)) {
            @Suppress("UNCHECKED_CAST")
            return ProfileViewModel(application) as T
        }
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}

// ViewModel
class ProfileViewModel(application: Application) : AndroidViewModel(application) {

    private val sharedPreferences = application.getSharedPreferences("UserProfile", Context.MODE_PRIVATE)
    private val authRepository = rbhat.bridgelearn.io.data.repository.AuthRepository(application)
    private val quizStatsRepository = rbhat.bridgelearn.io.data.repository.QuizStatsRepository(application)

    private val _userProfile = MutableStateFlow(
        UserProfile(
            id = "1",
            name = "Student Name",
            email = "student@example.com",
            grade = "7th Grade",
            bio = "Passionate about learning science!"
        )
    )
    val userProfile = _userProfile.asStateFlow()
    
    private val _subjectStats = MutableStateFlow<Map<String, rbhat.bridgelearn.io.data.models.SubjectStats>>(emptyMap())
    val subjectStats = _subjectStats.asStateFlow()
    
    private val _isEditingProfile = MutableStateFlow(false)
    val isEditingProfile = _isEditingProfile.asStateFlow()
    
    private val _editName = MutableStateFlow("")
    val editName = _editName.asStateFlow()
    
    private val _editBio = MutableStateFlow("")
    val editBio = _editBio.asStateFlow()
    
    private val _editGrade = MutableStateFlow("")
    val editGrade = _editGrade.asStateFlow()

    private val _profileImageUri = MutableStateFlow<Uri?>(null)
    val profileImageUri = _profileImageUri.asStateFlow()

    init {
        val savedUriString = sharedPreferences.getString("profileImageUri", null)
        _profileImageUri.value = savedUriString?.let { Uri.parse(it) }
        
        // Load user data from auth repository
        loadUserProfile()
    }
    
    private fun loadUserProfile() {
        val currentUser = authRepository.getCurrentUser()
        if (currentUser != null) {
            _userProfile.value = UserProfile(
                id = currentUser.id,
                name = currentUser.name,
                email = currentUser.email,
                grade = currentUser.grade ?: "7th Grade",
                bio = sharedPreferences.getString("user_bio_${currentUser.id}", "Passionate about learning science!") ?: "Passionate about learning science!",
                completedLessons = quizStatsRepository.getCompletedLessons(currentUser.id),
                quizzesTaken = quizStatsRepository.getQuizzesTaken(currentUser.id),
                averageScore = quizStatsRepository.getAverageScore(currentUser.id),
                learningStreak = quizStatsRepository.getLearningStreak(currentUser.id)
            )
            
            // Load subject-specific stats
            _subjectStats.value = quizStatsRepository.getAllSubjectStats(currentUser.id)
        }
    }
    
    fun refreshStats() {
        loadUserProfile()
    }

    val achievements = listOf(
        Achievement(
            id = "1",
            title = "Quick Learner",
            description = "Complete 5 lessons in a day",
            icon = { Icon(Icons.Default.Star, null, tint = Color.White) },
            isUnlocked = true,
            progress = 1f
        ),
        Achievement(
            id = "2",
            title = "Quiz Master",
            description = "Score 100% in 3 quizzes",
            icon = { Icon(Icons.Default.EmojiEvents, null, tint = Color.White) },
            isUnlocked = false,
            progress = 0.6f
        )
    )
    fun startEditingProfile() {
        val current = _userProfile.value
        _editName.value = current.name
        _editBio.value = current.bio
        _editGrade.value = current.grade
        _isEditingProfile.value = true
    }
    
    fun cancelEditingProfile() {
        _isEditingProfile.value = false
        _editName.value = ""
        _editBio.value = ""
        _editGrade.value = ""
    }
    
    fun updateEditName(name: String) {
        _editName.value = name
    }
    
    fun updateEditBio(bio: String) {
        _editBio.value = bio
    }
    
    fun updateEditGrade(grade: String) {
        _editGrade.value = grade
    }
    
    fun saveProfile() {
        val currentProfile = _userProfile.value
        val updatedProfile = currentProfile.copy(
            name = _editName.value,
            bio = _editBio.value,
            grade = _editGrade.value
        )
        
        // Update user profile in auth repository
        authRepository.updateUserProfile(currentProfile.id, _editName.value, _editGrade.value)
        
        // Save bio to SharedPreferences (bio is not stored in auth)
        sharedPreferences.edit()
            .putString("user_bio_${currentProfile.id}", _editBio.value)
            .apply()
        
        _userProfile.value = updatedProfile
        _isEditingProfile.value = false
    }

    fun updatePreferences(preferences: UserPreferences) {
        // Update preferences logic
    }

    fun updateProfileImage(uri: Uri?) {
        _profileImageUri.value = uri

        viewModelScope.launch {
            sharedPreferences.edit()
                .putString("profileImageUri", uri?.toString())
                .apply()
        }
    }
}

@Composable
fun ProfileScreen(
    navController: NavController,
    viewModel: ProfileViewModel = viewModel(),
    darkMode: Boolean,
    onDarkModeChanged: (Boolean) -> Unit,
    onLogout: () -> Unit = {}
) {

    val userProfile by viewModel.userProfile.collectAsState()
    val subjectStats by viewModel.subjectStats.collectAsState()
    val profileImageUri by viewModel.profileImageUri.collectAsState()
    val isEditingProfile by viewModel.isEditingProfile.collectAsState()
    val editName by viewModel.editName.collectAsState()
    val editBio by viewModel.editBio.collectAsState()
    val editGrade by viewModel.editGrade.collectAsState()
    
    // Refresh stats when screen is displayed
    LaunchedEffect(Unit) {
        viewModel.refreshStats()
    }

    // Handle image update when selected
    val updateProfileImage = { uri: Uri? ->
        // Handle the updated profile image (e.g., save the URI to the ViewModel or local storage)
        viewModel.updateProfileImage(uri)
    }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp)
    ) {
        // Profile Header
        item {
            ProfileHeader(
                profile = userProfile,
                onImageSelected = updateProfileImage,
                profileImageUri = profileImageUri,
                onEditProfile = { viewModel.startEditingProfile() }
            )
        }

        // Stats Section
        item {
            StatsSection(userProfile, subjectStats)
        }

        // Achievements Section
        item {
            Text(
                text = "Achievements",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(vertical = 16.dp)
            )
        }
        item {
            AchievementsSection(viewModel.achievements)
        }

        // Settings Section
        item {
            SettingsSection(
                preferences = userProfile.preferences,
                darkMode = darkMode,
                onDarkModeChanged = onDarkModeChanged,
                onLogout = onLogout
            )
        }
    }
    
    // Edit Profile Dialog
    if (isEditingProfile) {
        EditProfileDialog(
            name = editName,
            bio = editBio,
            grade = editGrade,
            onNameChange = viewModel::updateEditName,
            onBioChange = viewModel::updateEditBio,
            onGradeChange = viewModel::updateEditGrade,
            onSave = viewModel::saveProfile,
            onCancel = viewModel::cancelEditingProfile
        )
    }
}

@Composable
fun ProfileHeader(
    profile: UserProfile,
    onImageSelected: (Uri?) -> Unit,
    profileImageUri: Uri?,
    onEditProfile: () -> Unit = {}
) {
    var isImageZoomed by remember { mutableStateOf(false) }
    val imagePickerLauncher = rememberLauncherForActivityResult(
        contract = ActivityResultContracts.GetContent()
    ) { uri: Uri? ->
        if (uri != null) {
            onImageSelected(uri) // Pass the URI back to the parent
        }
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        // Profile Image
        Surface(
            modifier = Modifier
                .size(120.dp)
                .clip(CircleShape).clickable { isImageZoomed = true },
            color = MaterialTheme.colorScheme.surfaceVariant
        ) {
            if (profileImageUri != null) {
                AsyncImage(
                    model = profileImageUri,
                    contentDescription = "Profile Picture",
                    placeholder = painterResource(R.drawable.ic_launcher_foreground), // Placeholder image
                    error = painterResource(R.drawable.ic_launcher_foreground),      // Error fallback
                    contentScale = ContentScale.Crop,
                    modifier = Modifier.fillMaxSize()
                )
            }
            else {
                Icon(
                    imageVector = Icons.Default.Person,
                    contentDescription = "Default Profile Picture",
                    tint = Color.White,
                    modifier = Modifier.size(80.dp)
                )
            }
        }


        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = profile.name,
            style = MaterialTheme.typography.headlineMedium
        )

        Text(
            text = profile.grade,
            style = MaterialTheme.typography.bodyLarge,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )

        if (profile.bio.isNotEmpty()) {
            Text(
                text = profile.bio,
                style = MaterialTheme.typography.bodyMedium,
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        if (isImageZoomed) {
            Dialog(
                onDismissRequest = { isImageZoomed = false }
            ) {
                Box (
                    modifier = Modifier
                        .size(400.dp)
                        .background(Color.Black.copy(alpha = 0.3f))
                        .clip(RoundedCornerShape(16.dp)),
                    contentAlignment = Alignment.Center
                ) {
                    Box(
                        modifier = Modifier
                            .size(250.dp), // Ensure the container is square
                    ) {
                        // Zoomed Image
                        Surface(
                            modifier = Modifier
                                .fillMaxSize(),
                            color = MaterialTheme.colorScheme.surfaceVariant
                        ) {
                            if (profileImageUri != null) {
                                AsyncImage(
                                    model = profileImageUri,
                                    contentDescription = "Profile Picture",
                                    placeholder = painterResource(R.drawable.ic_launcher_foreground), // Placeholder image
                                    error = painterResource(R.drawable.ic_launcher_foreground),      // Error fallback
                                    contentScale = ContentScale.Crop,
                                    modifier = Modifier.fillMaxSize()
                                )

                            } else {
                                Icon(
                                    Icons.Default.Person,
                                    contentDescription = null,
                                    modifier = Modifier
                                        .padding(32.dp)
                                        .fillMaxSize()
                                )
                            }
                        }
                    }

                    // Close button
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(16.dp)
                    ) {
                        IconButton(
                            onClick = { isImageZoomed = false },
                            modifier = Modifier
                                .align(Alignment.TopEnd)
                        ) {
                            Icon(
                                imageVector = Icons.Default.Close,
                                contentDescription = "Close",
                                tint = Color.White,
                                modifier = Modifier.size(32.dp)
                            )
                        }
                    }
                }
            }
        }

        // Edit Profile Button
        Row(
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            OutlinedButton(
                onClick = { imagePickerLauncher.launch("image/*") }
            ) {
                Icon(Icons.Default.CameraAlt, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Photo")
            }
            
            OutlinedButton(
                onClick = onEditProfile
            ) {
                Icon(Icons.Default.Edit, contentDescription = null)
                Spacer(modifier = Modifier.width(4.dp))
                Text("Edit")
            }
        }
    }
}

@Composable
fun StatsSection(profile: UserProfile, subjectStats: Map<String, rbhat.bridgelearn.io.data.models.SubjectStats>) {

    Text(
        text = "Learning Stats",
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(bottom = 16.dp)
    )

    // Main Stats Card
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
                horizontalArrangement = Arrangement.SpaceAround
            ) {
                StatItem(
                    value = profile.completedLessons.toString(),
                    label = "Lessons",
                    icon = Icons.Default.School,
                )
                StatItem(
                    value = profile.quizzesTaken.toString(),
                    label = "Quizzes",
                    icon = Icons.Default.Quiz
                )
                StatItem(
                    value = "${profile.averageScore.toInt()}%",
                    label = "Avg. Score",
                    icon = Icons.Default.Grade
                )
                StatItem(
                    value = "${profile.learningStreak}",
                    label = "Day Streak",
                    icon = Icons.Default.Whatshot
                )
            }
        }
    }
    
    Spacer(modifier = Modifier.height(16.dp))
    
    // Subject Stats Card
    Text(
        text = "Subject Performance",
        style = MaterialTheme.typography.titleMedium,
        color = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier.padding(bottom = 8.dp)
    )
    
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            val subjects = listOf("Physics", "Chemistry", "Biology", "Computer Science")
            subjects.forEach { subject ->
                val stats = subjectStats[subject]
                SubjectStatRow(subject = subject, stats = stats)
            }
        }
    }
}

@Composable
fun StatItem(
    value: String,
    label: String,
    icon: ImageVector
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = Color.White
        )
        Text(
            text = value,
            style = MaterialTheme.typography.titleLarge,
            color = Color.White
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodySmall,
            color = Color.White
        )
    }
}

@Composable
fun AchievementsSection(achievements: List<Achievement>) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            achievements.forEach { achievement ->
                AchievementCard(
                    achievement = achievement,
                    modifier = Modifier.weight(1f)
                )
            }
        }
    }
}

@Composable
fun AchievementCard(
    achievement: Achievement,
    modifier: Modifier = Modifier
) {
    Box(modifier = modifier) {
        Column(
            modifier = Modifier.padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            achievement.icon()
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = achievement.title,
                style = MaterialTheme.typography.titleSmall,
                color = Color.White
            )
            LinearProgressIndicator(
                progress = achievement.progress,
                color = Color.White,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 8.dp)
            )
        }
    }
}

@Composable
fun SettingsSection(
    preferences: UserPreferences,
    darkMode: Boolean,
    onDarkModeChanged: (Boolean) -> Unit,
    onLogout: () -> Unit = {}
) {

    Text(
        text = "Settings",
        style = MaterialTheme.typography.titleLarge,
        color = MaterialTheme.colorScheme.onSurface
    )

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp)
        ) {
            // Theme Setting
            SettingItem(
                title = "Dark Mode",
                icon = Icons.Default.DarkMode,
                {
                    Switch(
                        checked =darkMode,
                        onCheckedChange ={isChecked -> onDarkModeChanged(isChecked) },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.surfaceVariant,
                            uncheckedThumbColor = MaterialTheme.colorScheme.background,
                            checkedTrackColor = MaterialTheme.colorScheme.background,
                            uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
                            checkedBorderColor = MaterialTheme.colorScheme.background,
                            uncheckedBorderColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            )

            // Notifications Setting
            SettingItem(
                title = "Notifications",
                icon = Icons.Default.Notifications,
                trailing = {
                    Switch(
                        checked = preferences.notificationsEnabled,
                        onCheckedChange = { /* TODO: Implement notifications toggle */ },
                        colors = SwitchDefaults.colors(
                            checkedThumbColor = MaterialTheme.colorScheme.surfaceVariant,
                            uncheckedThumbColor = MaterialTheme.colorScheme.background,
                            checkedTrackColor = MaterialTheme.colorScheme.background,
                            uncheckedTrackColor = MaterialTheme.colorScheme.surfaceVariant,
                            checkedBorderColor = MaterialTheme.colorScheme.background,
                            uncheckedBorderColor = MaterialTheme.colorScheme.background
                        )
                    )
                }
            )

            Spacer(modifier = Modifier.height(8.dp))

            // Language Setting (TODO: Implement)
            SettingItem(
                title = "Language",
                icon = Icons.Default.Language,
                trailing = {
                    Text(preferences.language, color = Color.White)
                }
            )

            Spacer(modifier = Modifier.height(24.dp))

            // Accessibility Options (TODO: Implement)
            SettingItem(
                title = "Accessibility",
                icon = Icons.Default.Accessibility,
                trailing = {
                    Icon(Icons.Default.ChevronRight, null)
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Logout Button
            Button(
                onClick = onLogout,
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.error
                )
            ) {
                Icon(Icons.Default.ExitToApp, contentDescription = null)
                Spacer(modifier = Modifier.width(8.dp))
                Text("Logout", color = Color.White)
            }
        }
    }
}

@Composable
fun SettingItem(
    title: String,
    icon: ImageVector,
    trailing: @Composable () -> Unit
) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Color.White
            )
            Spacer(modifier = Modifier.width(16.dp))
            Text(title, color = Color.White)
        }
        trailing()
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun EditProfileDialog(
    name: String,
    bio: String,
    grade: String,
    onNameChange: (String) -> Unit,
    onBioChange: (String) -> Unit,
    onGradeChange: (String) -> Unit,
    onSave: () -> Unit,
    onCancel: () -> Unit
) {
    var expanded by remember { mutableStateOf(false) }
    val gradeOptions = listOf(
        "6th Grade", "7th Grade", "8th Grade", "9th Grade", "10th Grade"
    )

    AlertDialog(
        onDismissRequest = onCancel,
        title = {
            Text(
                text = "Edit Profile",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            Column(
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                OutlinedTextField(
                    value = name,
                    onValueChange = onNameChange,
                    label = { Text("Name") },
                    leadingIcon = {
                        Icon(Icons.Default.Person, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface
                    )
                )
                
                OutlinedTextField(
                    value = bio,
                    onValueChange = onBioChange,
                    label = { Text("Bio") },
                    leadingIcon = {
                        Icon(Icons.Default.Info, contentDescription = null)
                    },
                    modifier = Modifier.fillMaxWidth(),
                    maxLines = 3,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = MaterialTheme.colorScheme.primary,
                        unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                        focusedLabelColor = MaterialTheme.colorScheme.primary,
                        unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
                        focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                        unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface
                    )
                )
                
                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = { expanded = !expanded },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    OutlinedTextField(
                        value = grade,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Grade") },
                        leadingIcon = {
                            Icon(Icons.Default.School, contentDescription = null)
                        },
                        trailingIcon = {
                            ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded)
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .menuAnchor(),
                        colors = ExposedDropdownMenuDefaults.outlinedTextFieldColors(
                            focusedBorderColor = MaterialTheme.colorScheme.primary,
                            unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                            focusedLabelColor = MaterialTheme.colorScheme.primary,
                            unfocusedLabelColor = MaterialTheme.colorScheme.onSurface,
                            focusedLeadingIconColor = MaterialTheme.colorScheme.primary,
                            unfocusedLeadingIconColor = MaterialTheme.colorScheme.onSurface,
                            focusedTrailingIconColor = MaterialTheme.colorScheme.primary,
                            unfocusedTrailingIconColor = MaterialTheme.colorScheme.onSurface
                        )
                    )
                    
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { expanded = false }
                    ) {
                        gradeOptions.forEach { gradeOption ->
                            DropdownMenuItem(
                                text = { Text(gradeOption) },
                                onClick = {
                                    onGradeChange(gradeOption)
                                    expanded = false
                                }
                            )
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = onSave,
                enabled = name.isNotBlank()
            ) {
                Text("Save")
            }
        },
        dismissButton = {
            TextButton(onClick = onCancel) {
                Text("Cancel")
            }
        }
    )
}

@Composable
fun SubjectStatRow(subject: String, stats: rbhat.bridgelearn.io.data.models.SubjectStats?) {
    Row(
        modifier = Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = when (subject) {
                    "Physics" -> Icons.Default.Science
                    "Chemistry" -> Icons.Default.Biotech
                    "Biology" -> Icons.Default.Eco
                    "Computer Science" -> Icons.Default.Computer
                    else -> Icons.Default.Book
                },
                contentDescription = null,
                modifier = Modifier.size(20.dp),
                tint = MaterialTheme.colorScheme.primary
            )
            Spacer(modifier = Modifier.width(12.dp))
            Text(
                text = subject,
                style = MaterialTheme.typography.bodyMedium
            )
        }
        
        // Real stats data
        Row(
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "${stats?.quizzesTaken ?: 0} quizzes",
                style = MaterialTheme.typography.bodySmall,
                color = Color.White
            )
            Spacer(modifier = Modifier.width(8.dp))
            Text(
                text = "${stats?.averageScore?.toInt() ?: 0}%",
                style = MaterialTheme.typography.bodyMedium,
                color = Color.White
            )
        }
    }
}
