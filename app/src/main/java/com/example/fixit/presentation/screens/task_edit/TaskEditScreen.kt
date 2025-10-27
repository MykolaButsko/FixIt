package com.example.fixit.presentation.screens.task_edit

import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import kotlinx.coroutines.flow.collectLatest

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
}