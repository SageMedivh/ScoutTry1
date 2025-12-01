package com.example.controltareasdocente.domain.usecase

import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.repository.AcademicRepository
import kotlinx.coroutines.flow.Flow

class GetParentStudentsUseCase(
    private val academicRepository: AcademicRepository
) {
    operator fun invoke(parentId: String): Flow<List<Student>> =
        academicRepository.getStudentsForParent(parentId)
}
