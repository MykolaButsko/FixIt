package com.example.fixit.data.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "task")
data class TaskEntity(
    val title: String,
    val description: String,
    val completed: Boolean,
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0
)