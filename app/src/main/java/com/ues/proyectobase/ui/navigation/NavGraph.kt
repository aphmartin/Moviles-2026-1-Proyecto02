package com.ues.proyectobase.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.ues.proyectobase.ui.screens.home.HomeScreen
import com.ues.proyectobase.ui.screens.profile.StudentProfileScreen
import com.ues.proyectobase.ui.screens.profile.TutorProfileScreen
import com.ues.proyectobase.ui.screens.tutor.TutorActionsScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object StudentProfile : Screen("student_profile")
    object TutorProfile : Screen("tutor_profile")
    object TutorActions : Screen("tutor_actions")
}

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            HomeScreen(
                onNavigateToStudent = { navController.navigate(Screen.StudentProfile.route) },
                onNavigateToTutor = { navController.navigate(Screen.TutorProfile.route) },
                onNavigateToActions = { navController.navigate(Screen.TutorActions.route) }
            )
        }
        composable(Screen.StudentProfile.route) {
            StudentProfileScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorProfile.route) {
            TutorProfileScreen(onBack = { navController.popBackStack() })
        }
        composable(Screen.TutorActions.route) {
            TutorActionsScreen(onBack = { navController.popBackStack() })
        }
    }
}
