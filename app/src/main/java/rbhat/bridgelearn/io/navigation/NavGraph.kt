package rbhat.bridgelearn.io.navigation

import PendulumSimulation
import android.os.Build
import androidx.annotation.RequiresApi
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Group
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Quiz
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import rbhat.bridgelearn.io.ui.simulations.AcidBaseInteractiveLab
import rbhat.bridgelearn.io.ui.screens.community.CommunityScreen
import rbhat.bridgelearn.io.ui.readings.EnergyConservationScreen
import rbhat.bridgelearn.io.ui.screens.home.HomeScreen
import rbhat.bridgelearn.io.ui.screens.home.navigateToRecommendationContent
import rbhat.bridgelearn.io.ui.screens.learn.LearnScreen
import rbhat.bridgelearn.io.ui.readings.PeriodicTableScreen
import rbhat.bridgelearn.io.ui.screens.profile.ProfileScreen
import rbhat.bridgelearn.io.ui.screens.quiz.QuizScreen
import rbhat.bridgelearn.io.ui.simulations.SpringSimulation
import rbhat.bridgelearn.io.ui.screens.SubjectScreen
import rbhat.bridgelearn.io.theme.ThemeViewModel
import rbhat.bridgelearn.io.ui.simulations.IonicBondingGame
import rbhat.bridgelearn.io.ui.simulations.NewtonsLawsSimulation
import rbhat.bridgelearn.io.ui.simulations.CellStructureSimulation
import rbhat.bridgelearn.io.ui.simulations.BinaryConverterSimulation
import rbhat.bridgelearn.io.ui.readings.HumanBodySystemsScreen
import rbhat.bridgelearn.io.ui.readings.ProgrammingBasicsScreen
import rbhat.bridgelearn.io.ui.screens.auth.LoginScreen
import rbhat.bridgelearn.io.ui.screens.auth.SignupScreen
import rbhat.bridgelearn.io.domain.viewmodels.AuthViewModel
import rbhat.bridgelearn.io.data.models.AuthState
import rbhat.bridgelearn.io.ui.screens.ai.AIDashboardScreen
import rbhat.bridgelearn.io.ui.screens.chat.ChatScreen

sealed class Screen(
    val route: String,
    val title: String,
    val icon: @Composable () -> Unit
) {
    data object Home : Screen(
        route = "home",
        title = "Home",
        icon = { Icon(Icons.Filled.Home, contentDescription = "Home") }
    )

    data object Quiz : Screen(
        route = "quiz",
        title = "Quiz",
        icon = { Icon(Icons.Filled.Quiz, contentDescription = "Quiz") }
    )

    data object Learn : Screen(
        route = "learn",
        title = "Learn",
        icon = { Icon(Icons.Filled.School, contentDescription = "Learn") }
    )

    data object Community : Screen(
        route = "community",
        title = "Community",
        icon = { Icon(Icons.Filled.Group, contentDescription = "Community") }
    )

    data object Profile : Screen(
        route = "profile",
        title = "Profile",
        icon = { Icon(Icons.Filled.Person, contentDescription = "Profile") }
    )

    data object Subject : Screen(
        route = "subject/{subjectId}",
        title = "Subject",
        icon = { Icon(Icons.Filled.Description, contentDescription = "Subject") }
    ) {
        fun createRoute(subjectId: String) = "subject/$subjectId"
    }
    
    data object Login : Screen(
        route = "login",
        title = "Login",
        icon = { Icon(Icons.Filled.Person, contentDescription = "Login") }
    )
    
    data object Signup : Screen(
        route = "signup",
        title = "Signup",
        icon = { Icon(Icons.Filled.Person, contentDescription = "Signup") }
    )
}

@RequiresApi(Build.VERSION_CODES.O)
@Composable
fun NavGraph(
    modifier: Modifier = Modifier,
    navController: NavHostController = rememberNavController(),
    themeViewModel: ThemeViewModel = viewModel(),
    authViewModel: AuthViewModel = viewModel()
) {
    val darkMode by themeViewModel.darkMode.collectAsState()
    val authState by authViewModel.authState.collectAsState()
    
    val screens = listOf(
        Screen.Home,
        Screen.Quiz,
        Screen.Learn,
        Screen.Community,
        Screen.Profile
    )
    
    // Determine start destination based on auth state
    val startDestination = when (authState) {
        is AuthState.Authenticated -> Screen.Home.route
        is AuthState.Unauthenticated -> Screen.Login.route
        else -> Screen.Login.route
    }
    Scaffold(
        bottomBar = {
            val navBackStackEntry by navController.currentBackStackEntryAsState()
            val currentRoute = navBackStackEntry?.destination?.route

            // Hide the bottom bar when on auth screens or interactive screens
            if (currentRoute !in listOf("login", "signup", "Interactive", "Pendulum", "Spring", "PeriodicTable", "EnergyConservation","NewtonLaws", "ChemicalBonding", "CellStructure", "BinaryConverter", "HumanBodySystems", "ProgrammingBasics") && 
                authState is AuthState.Authenticated) {
                NavigationBar {
                    screens.forEach { screen ->
                        NavigationBarItem(
                            icon = {
                                Icon(
                                    imageVector = when (screen) {
                                        is Screen.Home -> Icons.Filled.Home
                                        is Screen.Quiz -> Icons.Filled.Quiz
                                        is Screen.Learn -> Icons.Filled.School
                                        is Screen.Community -> Icons.Filled.Group
                                        is Screen.Profile -> Icons.Filled.Person
                                        else -> Icons.Filled.Description
                                    },
                                    contentDescription = screen.title,
                                    modifier = Modifier.size(36.dp)
                                        .padding(4.dp),
                                    tint = if (currentRoute == screen.route) MaterialTheme.colorScheme.onSurface
                                    else MaterialTheme.colorScheme.onSurface
                                )
                            },
                            selected = currentRoute == screen.route,
                            onClick = {
                                if (currentRoute != screen.route) {
                                    navController.navigate(screen.route) {
                                        popUpTo(navController.graph.startDestinationId) {
                                            saveState = true
                                        }
                                        launchSingleTop = true
                                        restoreState = true
                                    }
                                }
                            },
                            colors = NavigationBarItemDefaults.colors(
                                indicatorColor = if (currentRoute == screen.route) {
                                    MaterialTheme.colorScheme.surfaceVariant
                                } else {
                                    Color.Transparent
                                }
                            )
                        )
                    }
                }
            }
        }


    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = startDestination,
            modifier = modifier.padding(innerPadding)
        ) {
            // Auth screens
            composable(Screen.Login.route) {
                LoginScreen(
                    onNavigateToSignup = {
                        navController.navigate(Screen.Signup.route)
                    },
                    onLoginSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Login.route) { inclusive = true }
                        }
                    },
                    viewModel = authViewModel
                )
            }
            
            composable(Screen.Signup.route) {
                SignupScreen(
                    onNavigateToLogin = {
                        navController.navigate(Screen.Login.route)
                    },
                    onSignupSuccess = {
                        navController.navigate(Screen.Home.route) {
                            popUpTo(Screen.Signup.route) { inclusive = true }
                        }
                    },
                    viewModel = authViewModel
                )
            }
            
            composable(Screen.Home.route) {
                HomeScreen(
                    onSubjectClick = { subjectId ->
                        navController.navigate(Screen.Subject.createRoute(subjectId))
                    },
                    onNavigateToAIChat = {
                        navController.navigate("ai_chat")
                    },
                    onNavigateToAIDashboard = {
                        navController.navigate("ai_dashboard")
                    },
                    onRecommendationClick = { recommendation ->
                        navigateToRecommendationContent(navController, recommendation)
                    },
                    authViewModel = authViewModel
                )
            }

            composable(Screen.Quiz.route) {
                QuizScreen()
            }
            composable("Interactive") {
                AcidBaseInteractiveLab(navController)
            }
            composable("Pendulum") {
                PendulumSimulation(navController)
            }
            composable("Spring") {
                SpringSimulation(navController)
            }

            composable("PeriodicTable") {
                val context = LocalContext.current  // Get the application context
                PeriodicTableScreen(navController, context)
            }

            composable("EnergyConservation") {
                EnergyConservationScreen(navController)
            }
            composable("NewtonLaws") {
                NewtonsLawsSimulation(navController)
            }
            composable("ChemicalBonding") {
                IonicBondingGame(navController)
            }
            composable("CellStructure") {
                CellStructureSimulation(navController)
            }
            composable("BinaryConverter") {
                BinaryConverterSimulation(navController)
            }
            composable("HumanBodySystems") {
                HumanBodySystemsScreen(navController)
            }
            composable("ProgrammingBasics") {
                ProgrammingBasicsScreen(navController)
            }
            
            // AI screens
            composable("ai_dashboard") {
                AIDashboardScreen(navController)
            }
            
            composable("ai_chat") {
                ChatScreen(navController)
            }

            composable(Screen.Learn.route) { LearnScreen(navController) }

            composable(Screen.Community.route) { CommunityScreen(navController) }

            composable(Screen.Profile.route) { 
                ProfileScreen(
                    navController, 
                    darkMode = darkMode,
                    onDarkModeChanged = { isChecked ->
                        themeViewModel.setDarkMode(isChecked)
                    },
                    onLogout = {
                        authViewModel.logout()
                        navController.navigate(Screen.Login.route) {
                            popUpTo(0) { inclusive = true }
                        }
                    }
                )
            }
            
            composable(
                route = Screen.Subject.route,
                arguments = listOf(
                    navArgument("subjectId") {
                        type = NavType.StringType
                    }
                )
            ) { backStackEntry ->
                val subjectId = backStackEntry.arguments?.getString("subjectId")
                SubjectScreen(
                    subjectId = subjectId ?: "",
                    onNavigateBack = {
                        navController.navigateUp()
                    }
                )
            }
        }
    }
}
