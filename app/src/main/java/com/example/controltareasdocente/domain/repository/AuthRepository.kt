package com.example.controltareasdocente.domain.repository

import com.example.controltareasdocente.domain.model.User
import com.example.controltareasdocente.domain.model.UserRole
import kotlinx.coroutines.flow.Flow

interface AuthRepository {
    fun currentUser(): Flow<User?>
    suspend fun login(email: String, password: String)
    suspend fun register(name: String, email: String, password: String, role: UserRole)
    suspend fun logout()
}
