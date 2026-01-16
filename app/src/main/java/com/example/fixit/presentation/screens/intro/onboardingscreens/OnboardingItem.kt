package com.example.fixit.presentation.screens.intro.onboardingscreens

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import com.example.fixit.core.constants.ContentDescription
import com.example.fixit.ui.theme.Dimens

@Composable
fun OnboardingItem(
    page: OnboardingModel
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier.fillMaxWidth()
    ) {

        Image(
            painter = painterResource(page.iconRes),
            contentDescription = ContentDescription.ONBOARDING_ICON,
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingLarge)
        )

        Spacer(modifier = Modifier.height(Dimens.spaceExtraLarge))

        Text(
            text = stringResource(id = page.title),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dimens.paddingMedium, end = Dimens.paddingMedium),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Dimens.spaceMedium))

        Text(
            text = stringResource(id = page.description),
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = Dimens.paddingMedium, end = Dimens.paddingMedium),
            textAlign = TextAlign.Center,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}