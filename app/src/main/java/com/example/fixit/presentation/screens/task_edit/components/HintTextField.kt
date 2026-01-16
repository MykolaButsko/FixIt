package com.example.fixit.presentation.screens.task_edit.components

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.material3.Text
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.ui.focus.FocusState
import androidx.compose.ui.focus.onFocusChanged
import androidx.compose.ui.graphics.Color
import com.example.fixit.ui.theme.Dimens

@Composable
fun HintTextField(
    modifier: Modifier = Modifier,
    text: String,
    hint: String,
    singleLine: Boolean = false,
    onValueChange: (String) -> Unit,
    onFocusChange: (FocusState) -> Unit
) {
    Box(
        modifier = modifier
    ) {
        OutlinedTextField(
            value = text,
            placeholder = {
                Text(
                    text = hint,
                    style = MaterialTheme.typography.labelMedium
                )
            },
            onValueChange = onValueChange,
            singleLine = singleLine,
            textStyle = MaterialTheme.typography.labelMedium,
            shape = RoundedCornerShape(Dimens.cornerShapeLarge),
            modifier = Modifier
                .fillMaxWidth()
                .onFocusChanged { onFocusChange(it) },
            colors = TextFieldDefaults.colors(
                focusedContainerColor = Color.Transparent,
                unfocusedContainerColor = Color.Transparent,
                focusedTextColor = MaterialTheme.colorScheme.onBackground
            )
        )
    }
}