package com.adilson.devtasks.features.tasks.data.repository

import com.adilson.devtasks.features.tasks.data.local.TaskDao
import com.adilson.devtasks.features.tasks.data.mapper.toDomain
import com.adilson.devtasks.features.tasks.data.mapper.toEntity
import com.adilson.devtasks.features.tasks.domain.model.Task
import com.adilson.devtasks.features.tasks.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class TaskRepositoryImpl @Inject constructor(
    private val dao: TaskDao
) : TaskRepository {

    override fun getAllTask(): Flow<List<Task>> =
        dao.getAllTasks().map { entities -> entities.map { it.toDomain() } }

    override suspend fun getTaskById(taskId: Long): Task? = dao.getTaskById(taskId)?.toDomain()

    override suspend fun createTask(task: Task): Long = dao.insertTask(task.toEntity())

    override suspend fun updateTask(task: Task) = dao.updateTask(task.toEntity())

    override suspend fun deleteTask(task: Task) = dao.deleteTask(task.toEntity())
}