package com.example.fixit.presentation.navigation

import androidx.annotation.DrawableRes
import androidx.annotation.StringRes
import com.example.fixit.R

sealed class BottomNavItem(
    @StringRes val titleRes: Int,
    @DrawableRes val iconRes: Int,
    val route: String
) {

    companion object {
        const val ROUTE_HOME = "home"
        const val ROUTE_CALENDAR = "calendar"
        const val ROUTE_PROFILE = "profile"
    }

    data object Home : BottomNavItem(
        titleRes = R.string.nav_home,
        iconRes = R.drawable.ic_home,
        route = ROUTE_HOME
    )

    data object Calendar : BottomNavItem(
        titleRes = R.string.nav_calendar,
        iconRes = R.drawable.ic_calendar,
        route = ROUTE_CALENDAR
    )

    data object Profile : BottomNavItem(
        titleRes = R.string.nav_profile,
        iconRes = R.drawable.ic_profile,
        route = ROUTE_PROFILE
    )
}