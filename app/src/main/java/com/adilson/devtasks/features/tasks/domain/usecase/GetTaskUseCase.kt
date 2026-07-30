package com.adilson.devtasks.features.tasks.domain.usecase

import com.adilson.devtasks.features.tasks.domain.model.Task
import com.adilson.devtasks.features.tasks.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetTaskUseCase @Inject constructor(
    private val repository: TaskRepository
) {
    operator fun invoke(): Flow<List<Task>> = repository.getAllTask()
}