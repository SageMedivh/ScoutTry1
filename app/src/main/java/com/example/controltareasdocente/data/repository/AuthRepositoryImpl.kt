package com.example.controltareasdocente.data.repository

import com.example.controltareasdocente.domain.model.User
import com.example.controltareasdocente.domain.model.UserRole
import com.example.controltareasdocente.domain.repository.AuthRepository
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Implementación básica de AuthRepository con Firebase Authentication y Firestore.
 * Para un proyecto real, validar errores y almacenar información adicional del usuario.
 */
class AuthRepositoryImpl(
    private val firebaseAuth: FirebaseAuth,
    private val firestore: FirebaseFirestore
) : AuthRepository {

    override fun currentUser(): Flow<User?> = callbackFlow {
        val listener = FirebaseAuth.AuthStateListener { auth ->
            val firebaseUser = auth.currentUser
            if (firebaseUser == null) {
                trySend(null)
            } else {
                val docRef = firestore.collection("users").document(firebaseUser.uid)
                docRef.get()
                    .addOnSuccessListener { snapshot ->
                        val role = snapshot.getString("role") ?: UserRole.DOCENTE.name
                        trySend(
                            User(
                                id = firebaseUser.uid,
                                name = snapshot.getString("name") ?: firebaseUser.displayName.orEmpty(),
                                email = firebaseUser.email.orEmpty(),
                                role = UserRole.valueOf(role)
                            )
                        )
                    }
                    .addOnFailureListener { trySend(null) }
            }
        }
        firebaseAuth.addAuthStateListener(listener)
        awaitClose { firebaseAuth.removeAuthStateListener(listener) }
    }

    override suspend fun login(email: String, password: String) {
        firebaseAuth.signInWithEmailAndPassword(email, password).await()
    }

    override suspend fun register(name: String, email: String, password: String, role: UserRole) {
        val result = firebaseAuth.createUserWithEmailAndPassword(email, password).await()
        val userId = result.user?.uid ?: return
        val userData = mapOf(
            "name" to name,
            "email" to email,
            "role" to role.name
        )
        firestore.collection("users").document(userId).set(userData).await()
    }

    override suspend fun logout() {
        firebaseAuth.signOut()
    }
}
