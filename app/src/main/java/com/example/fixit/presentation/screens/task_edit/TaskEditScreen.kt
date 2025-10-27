package com.example.fixit.presentation.screens.task_edit

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material.icons.Icons
import androidx.compose.material3.Text
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowLeft
import androidx.compose.ui.res.stringResource
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest
import com.example.fixit.ui.theme.Dimens
import com.example.fixit.R
import com.example.fixit.presentation.screens.task_edit.components.DeleteButton
import com.example.fixit.presentation.screens.task_edit.components.HintTextField
import com.example.fixit.presentation.screens.task_edit.components.SaveButton
import com.example.fixit.ui.theme.FixItTypography

@Composable
fun TaskEditScreen(
    navController: NavController,
    viewModel: TaskEditViewModel = hiltViewModel()
) {
    val state by viewModel.state.collectAsState()

    LaunchedEffect(key1 = true) {
        viewModel.eventFlow.collectLatest { event ->
            when (event) {
                TaskEditViewModel.UiEvent.Back -> {
                    navController.navigateUp()
                }

                TaskEditViewModel.UiEvent.Save -> {
                    navController.navigateUp()
                }

                TaskEditViewModel.UiEvent.Back -> {
                    navController.navigateUp()
                }
            }
        }
    }

    Card(
        modifier = Modifier
            .background(MaterialTheme.colorScheme.background)
            .fillMaxSize()
            .padding(Dimens.paddingMedium),
        shape = RoundedCornerShape(Dimens.cornerShapeLarge)
    ) {
        Column(
            modifier = Modifier
                .background(MaterialTheme.colorScheme.onPrimaryContainer)
                .fillMaxSize()
                .padding(Dimens.paddingLarge)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth(),
                horizontalArrangement = Arrangement.Start,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = {
                    viewModel.onEvent(TaskEditEvent.Back)
                }) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.KeyboardArrowLeft,
                        contentDescription = "Back",
                        tint = MaterialTheme.colorScheme.onBackground,
                        modifier = Modifier.size(Dimens.buttonSize)
                    )
                }

                Text(
                    text = stringResource(R.string.add_task),
                    style = FixItTypography.bodyLarge,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }

            Spacer(modifier = Modifier.height(Dimens.spaceExtraLarge))

            HintTextField(
                text = state.taskItem.title,
                hint = stringResource(R.string.title),
                onValueChange = {
                    viewModel.onEvent(TaskEditEvent.EnteredTitle(it))
                },
                onFocusChange = {
                    viewModel.onEvent(TaskEditEvent.ChangeTitleFocus(it))
                },
                isHintVisible = state.isTitleHintVisible,
                singleLine = true
            )

            Spacer(modifier = Modifier.height(Dimens.spaceMedium))

            HintTextField(
                text = state.taskItem.description,
                hint = stringResource(R.string.description),
                onValueChange = {
                    viewModel.onEvent(TaskEditEvent.EnteredDescription(it))
                },
                onFocusChange = {
                    viewModel.onEvent(TaskEditEvent.ChangeDescriptionFocus(it))
                },
                isHintVisible = state.isDescriptionHintVisible,
                singleLine = true
            )

            Row(
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween,
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(Dimens.paddingMedium)
            ) {
                DeleteButton(
                    onDeleteClick = {
                        viewModel.onEvent(TaskEditEvent.Delete)
                    }
                )
                SaveButton(
                    onSaveClick = {
                        viewModel.onEvent(TaskEditEvent.SaveTask)
                    }
                )
            }
        }
    }
}