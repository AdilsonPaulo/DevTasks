package com.adilson.devtasks.features.tasks.data.mapper

import com.adilson.devtasks.features.tasks.data.local.TaskEntity
import com.adilson.devtasks.features.tasks.domain.model.Task

fun TaskEntity.toDomain(): Task = Task(
    id = id,
    title = title,
    description =  description,
    isCompleted = isCompleted,
    createdAt = createdAt
)

fun Task.toEntity(): TaskEntity = TaskEntity(
    id = id,
    title = title,
    description =  description,
    isCompleted = isCompleted,
    createdAt = createdAt
)