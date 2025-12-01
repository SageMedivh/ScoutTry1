package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.Subject
import com.example.controltareasdocente.domain.repository.AcademicRepository
import kotlinx.coroutines.flow.Flow

class GetTeacherSubjectsUseCase(
    private val academicRepository: AcademicRepository
) {
    operator fun invoke(teacherId: String): Flow<List<Subject>> =
        academicRepository.getSubjectsForTeacher(teacherId)
}
