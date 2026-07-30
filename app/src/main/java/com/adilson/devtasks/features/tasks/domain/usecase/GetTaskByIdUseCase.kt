package com.adilson.devtasks.features.tasks.domain.usecase

import com.adilson.devtasks.features.tasks.domain.model.Task
import com.adilson.devtasks.features.tasks.domain.repository.TaskRepository
import javax.inject.Inject

class GetTaskByIdUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    suspend operator fun invoke(taskId: Long): Task? = repository.getTaskById(taskId)
}