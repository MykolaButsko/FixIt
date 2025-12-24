package com.example.fixit.presentation.screens.intro.onboardingscreens

import androidx.annotation.StringRes
import com.example.fixit.R

sealed class OnboardingModel(
    val iconRes: Int,
    @StringRes val title: Int,
    @StringRes val description: Int
) {
    data object FirstOnboardingScreen : OnboardingModel(
        iconRes = R.drawable.ic_light,
        title = R.string.onboarding_title1,
        description = R.string.onboarding_description1
    )

    data object SecondOnboardingScreen : OnboardingModel(
        iconRes = R.drawable.ic_wrench,
        title = R.string.onboarding_title2,
        description = R.string.onboarding_description2
    )

    data object ThirdOnboardingScreen : OnboardingModel(
        iconRes = R.drawable.ic_house,
        title = R.string.onboarding_title3,
        description = R.string.onboarding_description3
    )
}