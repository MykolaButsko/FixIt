package com.example.fixit.domain.usecases

import com.example.fixit.core.constants.ErrorMessages
import com.example.fixit.domain.model.TaskItem
import com.example.fixit.domain.repository.TaskRepository
import com.example.fixit.domain.util.InvalidTaskException
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class TaskUseCases @Inject constructor(
    private val taskRepository: TaskRepository
) {
    suspend fun getTasks(): Flow<List<TaskItem>> {
        return taskRepository.getAllTasks()
    }

    suspend fun getTaskByID(id: Int): TaskItem? {
        return taskRepository.getSingleTaskById(id)
    }

    suspend fun addTask(task: TaskItem) {
        if (task.title.isBlank() || task.description.isBlank()) {
            throw InvalidTaskException(ErrorMessages.INVALID_TASK)
        }
        taskRepository.addTask(task)
    }

    suspend fun updateTask(task: TaskItem) {
        if (task.title.isBlank() || task.description.isBlank()) {
            throw InvalidTaskException(ErrorMessages.INVALID_TASK)
        }
        taskRepository.updateTask(task)
    }

    suspend fun deleteTask(task: TaskItem) {
        taskRepository.deleteTask(task)
    }

    suspend fun toggleCompleteTask(task: TaskItem) {
        taskRepository.updateTask(task.copy(completed = !task.completed))
    }
}