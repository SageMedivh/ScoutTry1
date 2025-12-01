package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.NotificationItem
import com.example.controltareasdocente.domain.model.NotificationType
import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.repository.NotificationRepository
import com.example.controltareasdocente.domain.repository.TaskRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

class CreateTaskUseCase(
    private val taskRepository: TaskRepository,
    private val notificationRepository: NotificationRepository
) {
    // Crea la tarea, genera estados para alumnos y programa notificaciones básicas.
    suspend operator fun invoke(task: Task, groupId: String, parentIds: List<String>) {
        withContext(Dispatchers.IO) {
            taskRepository.createTask(task, groupId)
            parentIds.forEach { parentId ->
                val notification = NotificationItem(
                    id = "",
                    userId = parentId,
                    type = NotificationType.NEW_TASK,
                    taskId = task.id,
                    scheduledAt = System.currentTimeMillis(),
                    sentAt = null,
                    read = false
                )
                notificationRepository.scheduleNotificationForUser(notification)
            }
        }
    }
}
