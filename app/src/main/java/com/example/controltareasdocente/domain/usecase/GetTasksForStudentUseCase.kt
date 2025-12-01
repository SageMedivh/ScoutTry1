package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.repository.TaskRepository
import kotlinx.coroutines.flow.Flow

class GetTasksForStudentUseCase(
    private val taskRepository: TaskRepository
) {
    operator fun invoke(groupId: String): Flow<List<Task>> =
        taskRepository.getTasksForGroup(groupId)
}
