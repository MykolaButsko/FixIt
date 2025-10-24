package com.example.fixit.presentation.screens.home.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.fixit.domain.model.TaskItem
import com.example.fixit.ui.theme.Dimens
import com.example.fixit.ui.theme.FixItTypography
import com.example.fixit.ui.theme.Green
import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.text.style.TextOverflow

@Composable
fun TaskCard(
    taskItem: TaskItem,
    modifier: Modifier = Modifier,
    onCompleteClick: () -> Unit,
    onCardClick: () -> Unit
) {
    Card(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(Dimens.cornerShapeLarge),
        onClick = onCardClick,
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
    ) {
        Row(
            modifier = modifier
                .fillMaxWidth()
                .padding(Dimens.paddingMedium),
            horizontalArrangement = Arrangement.Start,
            verticalAlignment = Alignment.CenterVertically
        ) {
            CompleteButton(
                onCompleteClick,
                color = Green,
                taskItem.completed
            )

            Spacer(modifier = Modifier.width(Dimens.paddingMedium))

            Text(
                text = taskItem.title,
                style = FixItTypography.bodyLarge,
                color = MaterialTheme.colorScheme.onBackground,
                overflow = TextOverflow.Ellipsis
            )
        }

        Row(
            verticalAlignment = Alignment.Top
        ) {
            Column(
                modifier = modifier
                    .fillMaxWidth()
                    .padding(
                        start = Dimens.paddingLarge,
                        bottom = Dimens.paddingLarge,
                        end = Dimens.paddingLarge)
                    .weight(1f),
                verticalArrangement = Arrangement.Top
            ) {
                Text(
                    text = taskItem.description,
                    style = FixItTypography.bodyMedium,
                    color = MaterialTheme.colorScheme.onBackground,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
    }
}