package com.example.fixit.presentation.screens.intro.onboardingscreens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.material3.MaterialTheme
import androidx.compose.ui.Alignment
import androidx.navigation.NavHostController
import com.example.fixit.presentation.navigation.Screen
import com.example.fixit.presentation.screens.intro.onboardingscreens.components.ButtonUI
import com.example.fixit.presentation.screens.intro.onboardingscreens.components.IndicatorUI
import com.example.fixit.ui.theme.Dimens
import kotlinx.coroutines.launch

@Composable
fun OnboardingScreen(
    navController: NavHostController
) {
    val pages = listOf(
        OnboardingModel.FirstOnboardingScreen,
        OnboardingModel.SecondOnboardingScreen,
        OnboardingModel.ThirdOnboardingScreen
    )

    val pagerState = rememberPagerState(
        initialPage = 0,
        pageCount = { pages.size })
    val coroutineScope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        HorizontalPager(
            state = pagerState,
            modifier = Modifier
                .fillMaxWidth()
                .wrapContentHeight()
        ) { page ->
            OnboardingItem(pages[page])
        }

        Spacer(modifier = Modifier.height(Dimens.spaceHuge))

        IndicatorUI(pageSize = pages.size, currentPage = pagerState.currentPage)

        Spacer(modifier = Modifier.height(Dimens.spaceHuge))

        ButtonUI(
            onClick = {
                if (pagerState.currentPage < pages.lastIndex) {
                    coroutineScope.launch {
                        pagerState.animateScrollToPage(pagerState.currentPage + 1)
                    }
                } else {
                    navController.navigate(Screen.UserName.route)
                }
            }
        )
    }
}