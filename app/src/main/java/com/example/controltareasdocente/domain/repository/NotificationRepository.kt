package com.example.controltareasdocente.domain.repository

import com.example.controltareasdocente.domain.model.NotificationItem
import kotlinx.coroutines.flow.Flow

interface NotificationRepository {
    suspend fun scheduleNotificationForUser(notification: NotificationItem)
    fun getNotificationsForUser(userId: String): Flow<List<NotificationItem>>
}
