package com.example.fixit.domain.model

data class TaskItem(
    val id: Int?,
    val title: String,
    val description: String,
    val completed: Boolean
)