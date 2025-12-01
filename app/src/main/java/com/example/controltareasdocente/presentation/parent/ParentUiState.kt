package com.example.controltareasdocente.presentation.parent

import com.example.controltareasdocente.domain.model.Student

/**
 * Estado básico para las pantallas del rol Padre/Tutor.
 */
data class ParentUiState(
    val students: List<Student> = emptyList(),
    val selectedStudent: Student? = null,
    val loading: Boolean = false,
    val initialized: Boolean = false
)
