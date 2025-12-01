package com.example.controltareasdocente.presentation.teacher

import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.model.Subject
import com.example.controltareasdocente.domain.model.Task

/**
 * Estado simple para pantallas de docente.
 */
data class TeacherUiState(
    val groups: List<Group> = emptyList(),
    val subjects: List<Subject> = emptyList(),
    val tasks: List<Task> = emptyList(),
    val selectedGroupId: String? = null,
    val selectedSubjectId: String? = null,
    val loading: Boolean = false,
    val initialized: Boolean = false
)
