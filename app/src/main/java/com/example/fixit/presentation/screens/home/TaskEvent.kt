package com.example.fixit.presentation.screens.home

import com.example.fixit.domain.model.TaskItem

sealed class TaskEvent {
    data class Complete(val taskItem: TaskItem) : TaskEvent()
}