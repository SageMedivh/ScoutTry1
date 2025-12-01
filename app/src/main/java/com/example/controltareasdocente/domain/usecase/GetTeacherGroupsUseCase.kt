package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.repository.AcademicRepository
import kotlinx.coroutines.flow.Flow

class GetTeacherGroupsUseCase(
    private val academicRepository: AcademicRepository
) {
    operator fun invoke(teacherId: String): Flow<List<Group>> =
        academicRepository.getGroupsForTeacher(teacherId)
}
