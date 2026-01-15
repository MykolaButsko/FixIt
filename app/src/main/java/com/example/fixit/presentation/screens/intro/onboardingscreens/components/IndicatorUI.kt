package com.example.fixit.presentation.screens.intro.onboardingscreens.components

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import com.example.fixit.ui.theme.BluePrimary
import com.example.fixit.ui.theme.BlueSecondary
import androidx.compose.foundation.layout.Spacer
import androidx.compose.runtime.getValue
import com.example.fixit.ui.theme.Dimens

@Composable
fun IndicatorUI(
    pageSize: Int,
    currentPage: Int,
    selectedColor: Color = BluePrimary,
    unselectedColor: Color = BlueSecondary
) {
    Row(
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        repeat(pageSize) { index ->
            val width by animateDpAsState(
                targetValue = if (index == currentPage) Dimens.paddingMedium else Dimens.paddingSmall,
                label = ""
            )
            val color by animateColorAsState(
                targetValue = if (index == currentPage) selectedColor else unselectedColor,
                label = ""
            )

            Box(
                modifier = Modifier
                    .height(Dimens.indicatorHeight)
                    .width(width)
                    .clip(RoundedCornerShape(Dimens.cornerSmall))
                    .background(color = color)
            )

            if (index != pageSize - 1) {
                Spacer(modifier = Modifier.width(Dimens.indicatorSpacing))
            }
        }
    }
}