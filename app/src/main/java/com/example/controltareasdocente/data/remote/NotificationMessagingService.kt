package com.example.controltareasdocente.data.remote

import android.util.Log
import com.google.firebase.messaging.FirebaseMessagingService
import com.google.firebase.messaging.RemoteMessage

/**
 * Servicio de FCM para recibir notificaciones en primer plano.
 * Aquí se podrían mostrar notificaciones locales o sincronizar datos.
 */
class NotificationMessagingService : FirebaseMessagingService() {
    override fun onNewToken(token: String) {
        super.onNewToken(token)
        Log.d("NotificationService", "Nuevo token FCM: $token")
        // TODO: enviar token al backend para asociarlo con el usuario autenticado.
    }

    override fun onMessageReceived(message: RemoteMessage) {
        super.onMessageReceived(message)
        Log.d("NotificationService", "Mensaje recibido: ${message.data}")
        // TODO: mostrar notificaciones locales usando NotificationManager.
    }
}
