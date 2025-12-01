package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.NotificationItem
import com.example.controltareasdocente.domain.repository.NotificationRepository
import kotlinx.coroutines.flow.Flow

class GetNotificationsForUserUseCase(
    private val notificationRepository: NotificationRepository
) {
    operator fun invoke(userId: String): Flow<List<NotificationItem>> =
        notificationRepository.getNotificationsForUser(userId)
}
