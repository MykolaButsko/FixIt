package com.example.fixit.data.mapper

import com.example.fixit.data.entity.TaskEntity
import com.example.fixit.domain.model.TaskItem

fun TaskEntity.toDomain(): TaskItem {
    return TaskItem(
        id = id,
        title = title,
        description = description,
        completed = completed
    )
}

fun TaskItem.toEntity(): TaskEntity {
    return TaskEntity(
        id = id ?: 0,
        title = title,
        description = description,
        completed = completed
    )
}