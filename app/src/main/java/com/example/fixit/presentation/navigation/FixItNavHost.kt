package com.example.fixit.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fixit.presentation.screens.CalendarScreen
import com.example.fixit.presentation.screens.home.HomeScreen
import com.example.fixit.presentation.screens.ProfileScreen
import com.example.fixit.presentation.screens.UserNameScreen
import com.example.fixit.presentation.screens.WelcomeScreen
import com.example.fixit.presentation.screens.onboardingscreens.OnboardingScreen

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

        composable(BottomNavItem.Home.route) {
            HomeScreen(navController)
        }

        composable(BottomNavItem.Calendar.route) {
            CalendarScreen()
        }

        composable(BottomNavItem.Profile.route) {
            ProfileScreen()
        }
    }
}