package com.example.fixit

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fixit.presentation.navigation.NavigationBarItem
import com.example.fixit.presentation.navigation.FixItNavHost
import com.example.fixit.presentation.components.NavigationBar
import com.example.fixit.ui.theme.FixItTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {

            FixItTheme {
                val navController = rememberNavController()

                val navBackStackEntry by navController.currentBackStackEntryAsState()
                val currentDestination = navBackStackEntry?.destination

                val bottomBarScreen = listOf(
                    NavigationBarItem.Home.route,
                    NavigationBarItem.Calendar.route,
                    NavigationBarItem.Profile.route
                )

                Scaffold(
                    bottomBar = {
                        if (currentDestination?.route in bottomBarScreen) {
                            NavigationBar(navController)
                        }
                    }
                ) { innerPadding ->
                    Box(
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        FixItNavHost(navController = navController)
                    }
                }
            }
        }
    }
}