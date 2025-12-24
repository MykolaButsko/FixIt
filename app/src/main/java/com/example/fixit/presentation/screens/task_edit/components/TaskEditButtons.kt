package com.example.fixit.presentation.screens.task_edit.components

import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import com.example.fixit.R
import com.example.fixit.ui.theme.Dimens
import com.example.fixit.ui.theme.ErrorRed
import com.example.fixit.ui.theme.FixItTypography
import com.example.fixit.ui.theme.Green

@Composable
fun DeleteButton(
    onDeleteClick: () -> Unit,
    text: String = stringResource(R.string.delete_button),
    backgroundColor: Color = ErrorRed,
    textColor: Color = Color.White,
    textStyle: TextStyle = FixItTypography.labelLarge,
) {
    Button(
        onClick = { onDeleteClick() },
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        shape = RoundedCornerShape(Dimens.cornerShape),
        modifier = Modifier
            .height(Dimens.buttonEditHeight)
            .width(Dimens.buttonEditWidth)
    ) {
        Text(
            text = text,
            style = textStyle,
            color = textColor
        )
    }
}

@Composable
fun SaveButton(
    onSaveClick: () -> Unit,
    text: String = stringResource(R.string.save_button),
    backgroundColor: Color = Green,
    textColor: Color = Color.White,
    textStyle: TextStyle = FixItTypography.labelLarge,
) {
    Button(
        onClick = { onSaveClick() },
        colors = ButtonDefaults.buttonColors(
            containerColor = backgroundColor,
            contentColor = textColor
        ),
        shape = RoundedCornerShape(Dimens.cornerShape),
        modifier = Modifier
            .height(Dimens.buttonEditHeight)
            .width(Dimens.buttonEditWidth)
    ) {
        Text(
            text = text,
            style = textStyle,
            color = textColor
        )
    }
}