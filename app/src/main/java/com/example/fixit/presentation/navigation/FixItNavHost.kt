package com.example.fixit.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.fixit.presentation.screens.calendar.CalendarScreen
import com.example.fixit.presentation.screens.home.HomeScreen
import com.example.fixit.presentation.screens.profile.ProfileScreen
import com.example.fixit.presentation.screens.intro.UserNameScreen
import com.example.fixit.presentation.screens.intro.WelcomeScreen
import com.example.fixit.presentation.screens.intro.onboardingscreens.OnboardingScreen
import com.example.fixit.presentation.screens.task_edit.TaskEditScreen

@Composable
fun FixItNavHost(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Screen.Welcome.route
    ) {
        composable(Screen.Welcome.route) {
            WelcomeScreen(navController)
        }

        composable(Screen.Onboarding.route) {
            OnboardingScreen(navController)
        }

        composable(Screen.UserName.route) {
            UserNameScreen(navController)
        }

        composable(NavigationBarItem.Home.route) {
            HomeScreen(navController)
        }

        composable(Screen.TaskEdit.route + "?taskId={taskId}",
            arguments = listOf(
                navArgument("taskId") {
                    type = NavType.IntType
                    defaultValue = -1
                }
            )
        ) {
            TaskEditScreen(navController)
        }

        composable(NavigationBarItem.Calendar.route) {
            CalendarScreen()
        }

        composable(NavigationBarItem.Profile.route) {
            ProfileScreen()
        }
    }
}