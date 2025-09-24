package com.example.fixit.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.fixit.screens.CalendarScreen
import com.example.fixit.screens.HomeScreen
import com.example.fixit.screens.ProfileScreen
import com.example.fixit.screens.UserNameScreen
import com.example.fixit.screens.WelcomeScreen
import com.example.fixit.screens.onboardingscreens.OnboardingScreen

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
            HomeScreen()
        }

        composable(BottomNavItem.Calendar.route) {
            CalendarScreen()
        }

        composable(BottomNavItem.Profile.route) {
            ProfileScreen()
        }
    }
}