package com.example.controltareasdocente.data.repository

import com.example.controltareasdocente.domain.model.NotificationItem
import com.example.controltareasdocente.domain.repository.NotificationRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Maneja almacenamiento y programación básica de notificaciones en Firestore.
 * Los envíos reales por FCM deben realizarse desde un backend o Cloud Functions.
 */
class NotificationRepositoryImpl(
    private val firestore: FirebaseFirestore
) : NotificationRepository {

    override suspend fun scheduleNotificationForUser(notification: NotificationItem) {
        val doc = firestore.collection("notifications").document(notification.id.ifEmpty { firestore.collection("notifications").document().id })
        doc.set(notification.copy(id = doc.id)).await()
        // TODO: Integrar Cloud Messaging para envío real a tokens de dispositivo.
    }

    override fun getNotificationsForUser(userId: String): Flow<List<NotificationItem>> =
        callbackFlow {
            val registration = firestore.collection("notifications")
                .whereEqualTo("userId", userId)
                .addSnapshotListener { snapshot, _ ->
                    val notifications = snapshot?.documents?.mapNotNull { doc ->
                        val id = doc.id
                        val type = doc.getString("type") ?: return@mapNotNull null
                        NotificationItem(
                            id = id,
                            userId = userId,
                            type = enumValueOf(type),
                            taskId = doc.getString("taskId"),
                            scheduledAt = doc.getLong("scheduledAt") ?: 0L,
                            sentAt = doc.getLong("sentAt"),
                            read = doc.getBoolean("read") ?: false
                        )
                    }.orEmpty()
                    trySend(notifications)
                }
            awaitClose { registration.remove() }
        }
}
