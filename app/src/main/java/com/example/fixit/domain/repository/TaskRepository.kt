package com.example.fixit.domain.repository

import com.example.fixit.domain.model.TaskItem
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun getAllTasks() : Flow<List<TaskItem>>
    suspend fun getSingleTaskById(id : Int) : TaskItem?
    suspend fun addTask(taskItem : TaskItem)
    suspend fun updateTask(taskItem : TaskItem)
    suspend fun deleteTask(taskItem : TaskItem)
}