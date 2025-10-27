package com.example.fixit.presentation.screens.task_edit

import com.example.fixit.domain.model.TaskItem

data class TaskEditState(
    val isTitleHintVisible: Boolean = true,
    val isDescriptionHintVisible: Boolean = true,
    val taskItem: TaskItem = TaskItem(
        id = null,
        title = "",
        description = "",
        completed = false
    ),
    val isLoading: Boolean = true,
    val error: String? = null
)