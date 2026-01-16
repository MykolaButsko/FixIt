package com.example.fixit.presentation.screens.intro.onboardingscreens.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import com.example.fixit.R
import com.example.fixit.ui.theme.BluePrimary
import com.example.fixit.ui.theme.Dimens

@Composable
fun ButtonUI(
    text: String = stringResource(R.string.next_button),
    backgroundColor: Color = BluePrimary,
    textColor: Color = Color.White,
    textStyle: TextStyle = MaterialTheme.typography.labelMedium,
    onClick: () -> Unit
) {
    Button(
        onClick = onClick,
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        shape = RoundedCornerShape(Dimens.cornerShape),
        modifier = Modifier
            .height(Dimens.buttonHeight)
            .width(Dimens.buttonWidth)
    ) {
        Text(
            text = text,
            style = textStyle,
            color = textColor
        )
    }
}