package com.example.fixit.presentation.screens.home

import com.example.fixit.domain.model.TaskItem

data class TaskState(
    val tasks: List<TaskItem> = emptyList(),
    val isLoading: Boolean = true,
    val error: String? = null
)