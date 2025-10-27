package com.example.fixit.presentation.navigation

import androidx.compose.runtime.Immutable

@Immutable
sealed class Screen(val route: String) {

    companion object Routes {
        const val WELCOME_SCREEN = "welcome_screen"
        const val ONBOARDING_SCREEN = "onboarding_screen"
        const val USER_SCREEN = "user_screen"
        const val TASK_EDIT_SCREEN = "task_edit_screen"
    }

    data object Welcome : Screen(WELCOME_SCREEN)
    data object Onboarding : Screen(ONBOARDING_SCREEN)
    data object UserName : Screen(USER_SCREEN)

    data object TaskEdit : Screen(TASK_EDIT_SCREEN)
}