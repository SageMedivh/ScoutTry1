package com.example.controltareasdocente.domain.repository

import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.model.Subject
import kotlinx.coroutines.flow.Flow

interface AcademicRepository {
    fun getGroupsForTeacher(teacherId: String): Flow<List<Group>>
    fun getSubjectsForTeacher(teacherId: String): Flow<List<Subject>>
    fun getStudentsByGroup(groupId: String): Flow<List<Student>>
    fun getStudentsForParent(parentId: String): Flow<List<Student>>
}
