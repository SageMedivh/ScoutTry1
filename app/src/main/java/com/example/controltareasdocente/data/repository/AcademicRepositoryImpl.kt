package com.example.controltareasdocente.data.repository

import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.model.Subject
import com.example.controltareasdocente.domain.repository.AcademicRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow

/**
 * Acceso a Firestore para información académica básica.
 */
class AcademicRepositoryImpl(
    private val firestore: FirebaseFirestore
) : AcademicRepository {

    override fun getGroupsForTeacher(teacherId: String): Flow<List<Group>> =
        callbackFlow {
            val registration = firestore.collection("teacherAssignments")
                .whereEqualTo("teacherId", teacherId)
                .addSnapshotListener { value, _ ->
                    val groups = value?.documents?.mapNotNull { doc ->
                        val groupId = doc.getString("groupId") ?: return@mapNotNull null
                        val grade = doc.getString("grade") ?: ""
                        val section = doc.getString("section") ?: ""
                        Group(groupId, grade, section)
                    }.orEmpty()
                    trySend(groups)
                }
            awaitClose { registration.remove() }
        }

    override fun getSubjectsForTeacher(teacherId: String): Flow<List<Subject>> =
        callbackFlow {
            val registration = firestore.collection("teacherAssignments")
                .whereEqualTo("teacherId", teacherId)
                .addSnapshotListener { value, _ ->
                    val subjects = value?.documents?.mapNotNull { doc ->
                        val subjectId = doc.getString("subjectId") ?: return@mapNotNull null
                        val name = doc.getString("subjectName") ?: "Materia"
                        Subject(subjectId, name)
                    }.orEmpty()
                    trySend(subjects)
                }
            awaitClose { registration.remove() }
        }

    override fun getStudentsByGroup(groupId: String): Flow<List<Student>> =
        firestore.collection("students")
            .whereEqualTo("groupId", groupId)
            .addSnapshotListenerFlow()

    override fun getStudentsForParent(parentId: String): Flow<List<Student>> =
        callbackFlow {
            val registration = firestore.collection("parentStudentLinks")
                .whereEqualTo("parentId", parentId)
                .addSnapshotListener { linksSnapshot, _ ->
                    val studentIds = linksSnapshot?.documents?.mapNotNull { it.getString("studentId") }
                        .orEmpty()
                    if (studentIds.isEmpty()) {
                        trySend(emptyList())
                        return@addSnapshotListener
                    }
                    firestore.collection("students")
                        .whereIn("id", studentIds)
                        .addSnapshotListener { studentsSnapshot, _ ->
                            val students = studentsSnapshot?.documents?.mapNotNull { doc ->
                                val id = doc.getString("id") ?: return@mapNotNull null
                                val name = doc.getString("name") ?: "Alumno"
                                val groupId = doc.getString("groupId") ?: ""
                                Student(id, name, groupId)
                            }.orEmpty()
                            trySend(students)
                        }
                }
            awaitClose { registration.remove() }
        }
}

private fun com.google.firebase.firestore.Query.addSnapshotListenerFlow(): Flow<List<Student>> =
    callbackFlow {
        val registration = addSnapshotListener { snapshot, _ ->
            val items = snapshot?.documents?.mapNotNull { doc ->
                val id = doc.getString("id") ?: return@mapNotNull null
                val name = doc.getString("name") ?: "Alumno"
                val groupId = doc.getString("groupId") ?: ""
                Student(id, name, groupId)
            }.orEmpty()
            trySend(items)
        }
        awaitClose { registration.remove() }
    }
