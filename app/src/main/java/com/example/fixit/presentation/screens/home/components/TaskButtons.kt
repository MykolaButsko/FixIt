package com.example.fixit.presentation.screens.home.components

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.Stroke
import com.example.fixit.core.constants.ContentDescription
import com.example.fixit.ui.theme.Dimens

@Composable
fun CompleteButton(
    onCompleteClick: () -> Unit,
    color: Color,
    completed: Boolean,
    modifier: Modifier = Modifier
) {
    IconButton(
        onClick = { onCompleteClick() },
        modifier = modifier
    ) {
        if (completed) {
            Icon(
                imageVector = Icons.Default.CheckCircle,
                contentDescription = ContentDescription.COMPLETE_TASK,
                tint = color,
                modifier = Modifier.size(Dimens.paddingExtraLarge)
            )
        } else {
            EmptyCircle(color = Color.Gray)
        }
    }
}

@Composable
fun EmptyCircle(
    color: Color,
    strokeWidth: Float = 3f
) {
    Canvas(
        modifier = Modifier.fillMaxSize(),
        onDraw = {
            val radius = 33.0F
            drawCircle(
                color,
                center = center,
                radius = radius,
                style = Stroke(width = strokeWidth)
            )
        }
    )
}