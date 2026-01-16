package com.example.fixit.presentation.screens.intro

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.navigation.NavHostController
import com.example.fixit.R
import com.example.fixit.core.constants.ContentDescription
import com.example.fixit.presentation.navigation.Screen
import com.example.fixit.ui.theme.BluePrimary
import com.example.fixit.ui.theme.Dimens

@Composable
fun WelcomeScreen(
    navController: NavHostController
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
    ) {
        Image(
            painter = painterResource(id = R.drawable.ic_done_checking),
            contentDescription = ContentDescription.WELCOME_ICON
        )

        Spacer(modifier = Modifier.height(Dimens.spaceHuge))

        Text(
            text = stringResource(id = R.string.welcome_title),
            style = MaterialTheme.typography.titleMedium,
            color = MaterialTheme.colorScheme.onBackground
        )

        Spacer(modifier = Modifier.height(Dimens.spaceMedium))

        Text(
            text = stringResource(R.string.welcome_subtitle),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
            textAlign = TextAlign.Center,
            modifier = Modifier
                .fillMaxWidth(0.8f)
        )

        Spacer(modifier = Modifier.height(Dimens.spaceHuge))

        Button(
            onClick = {
                navController.navigate(Screen.Onboarding.route)
            },
            colors = ButtonDefaults.buttonColors(
                containerColor = BluePrimary
            ),
            modifier = Modifier
                .height(Dimens.buttonHeight)
                .width(Dimens.buttonWidth)
        ) {
            Text(
                text = stringResource(id = R.string.welcome_button),
                style = MaterialTheme.typography.labelMedium,
                color = Color.White
            )
        }
    }
}