package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.TaskStatusType
import com.example.controltareasdocente.domain.repository.TaskRepository

class UpdateTaskStatusUseCase(
    private val taskRepository: TaskRepository
) {
    suspend operator fun invoke(taskId: String, studentId: String, newStatus: TaskStatusType) {
        taskRepository.updateTaskStatus(taskId, studentId, newStatus)
    }
}
