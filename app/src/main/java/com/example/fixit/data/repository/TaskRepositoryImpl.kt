package com.example.fixit.data.repository

import com.example.fixit.data.db.TaskDao
import com.example.fixit.data.mapper.toDomain
import com.example.fixit.data.mapper.toEntity
import com.example.fixit.domain.model.TaskItem
import com.example.fixit.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao
) : TaskRepository {

    override suspend fun getAllTasks(): Flow<List<TaskItem>> {
        return dao.getAllTasks().map { list ->
            list.map { it.toDomain() }
        }
    }

    override suspend fun getSingleTaskById(id: Int): TaskItem? {
        return dao.getSingleTask(id)?.toDomain()
    }

    override suspend fun addTask(taskItem: TaskItem) {
        dao.addTask(taskItem.toEntity())
    }

    override suspend fun updateTask(taskItem: TaskItem) {
        dao.addTask(taskItem.toEntity())
    }

    override suspend fun deleteTask(taskItem: TaskItem) {
        dao.deleteTask(taskItem.toEntity())
    }
}