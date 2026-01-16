package com.example.fixit.presentation.screens.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavController
import com.example.fixit.presentation.screens.home.components.TaskCard
import com.example.fixit.ui.theme.BluePrimary
import com.example.fixit.ui.theme.Dimens
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.res.stringResource
import com.example.fixit.R
import com.example.fixit.core.constants.ContentDescription
import com.example.fixit.presentation.navigation.Screen

@Composable
fun HomeScreen(
    navController: NavController,
    homeViewModel: HomeViewModel = hiltViewModel()
) {

    val state by homeViewModel.state.collectAsState()

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = {
                    navController.navigate(Screen.TASK_EDIT_SCREEN)
                },
                shape = CircleShape,
                containerColor = BluePrimary
            ) {
                Icon(
                    imageVector = Icons.Default.Add,
                    contentDescription = ContentDescription.ADD_TASK,
                    tint = Color.White
                )
            }
        }
    ) { innerPadding ->

        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(Dimens.paddingLarge),
            horizontalAlignment = Alignment.Start
        ) {
            Text(
                text = stringResource(R.string.tasks),
                style = MaterialTheme.typography.titleMedium,
                color = MaterialTheme.colorScheme.onBackground
            )
        }

        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(horizontal = Dimens.paddingMedium),
            contentPadding = PaddingValues(
                top = Dimens.paddingSmall,
                bottom = Dimens.paddingMedium
            ),
            verticalArrangement = Arrangement.spacedBy(Dimens.spaceMedium)
        ) {
            items(state.tasks) { task ->
                TaskCard(
                    taskItem = task,
                    modifier = Modifier.fillMaxWidth(),
                    onCompleteClick = {
                        homeViewModel.onEvent(TaskEvent.Complete(task))
                    },
                    onCardClick = {
                        navController.navigate(
                            Screen.TaskEdit.route + "?taskId=${task.id}"
                        )
                    }
                )
            }
        }
    }
}