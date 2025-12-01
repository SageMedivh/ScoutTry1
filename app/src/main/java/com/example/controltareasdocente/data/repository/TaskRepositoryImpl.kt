package com.example.controltareasdocente.data.repository

import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.model.TaskStatus
import com.example.controltareasdocente.domain.model.TaskStatusType
import com.example.controltareasdocente.domain.repository.TaskRepository
import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

/**
 * Gestión de tareas en Firestore. Algunas operaciones son simplificadas.
 */
class TaskRepositoryImpl(
    private val firestore: FirebaseFirestore
) : TaskRepository {

    override suspend fun createTask(task: Task, groupId: String) {
        val taskDoc = firestore.collection("tasks").document(task.id.ifEmpty { firestore.collection("tasks").document().id })
        val finalTask = task.copy(id = taskDoc.id)
        taskDoc.set(finalTask).await()
        // TODO: crear estados TaskStatus en colección "taskStatuses" para cada alumno del grupo.
    }

    override fun getTasksForTeacher(teacherId: String): Flow<List<Task>> =
        firestore.collection("tasks")
            .whereEqualTo("teacherId", teacherId)
            .addSnapshotListenerFlow()

    override fun getTasksForGroup(groupId: String): Flow<List<Task>> =
        firestore.collection("tasks")
            .whereEqualTo("groupId", groupId)
            .addSnapshotListenerFlow()

    override fun getTaskStatusesForTask(taskId: String): Flow<List<TaskStatus>> =
        callbackFlow {
            val registration = firestore.collection("taskStatuses")
                .whereEqualTo("taskId", taskId)
                .addSnapshotListener { snapshot, _ ->
                    val statuses = snapshot?.documents?.mapNotNull { doc ->
                        val studentId = doc.getString("studentId") ?: return@mapNotNull null
                        val status = doc.getString("status") ?: TaskStatusType.PENDING.name
                        val submittedAt = doc.getLong("submittedAt")
                        val teacherComment = doc.getString("teacherComment")
                        TaskStatus(taskId, studentId, TaskStatusType.valueOf(status), submittedAt, teacherComment)
                    }.orEmpty()
                    trySend(statuses)
                }
            awaitClose { registration.remove() }
        }

    override suspend fun updateTaskStatus(taskId: String, studentId: String, newStatus: TaskStatusType) {
        val docRef = firestore.collection("taskStatuses")
            .document("${'$'}taskId-${'$'}studentId")
        docRef.set(
            mapOf(
                "taskId" to taskId,
                "studentId" to studentId,
                "status" to newStatus.name,
                "submittedAt" to System.currentTimeMillis()
            )
        ).await()
    }
}

private fun com.google.firebase.firestore.Query.addSnapshotListenerFlow(): Flow<List<Task>> =
    callbackFlow {
        val registration = addSnapshotListener { snapshot, _ ->
            val items = snapshot?.documents?.mapNotNull { doc ->
                val id = doc.getString("id") ?: doc.id
                val subjectId = doc.getString("subjectId") ?: return@mapNotNull null
                val groupId = doc.getString("groupId") ?: return@mapNotNull null
                val teacherId = doc.getString("teacherId") ?: return@mapNotNull null
                val title = doc.getString("title") ?: ""
                val description = doc.getString("description") ?: ""
                val createdAt = doc.getLong("createdAt") ?: 0L
                val dueAt = doc.getLong("dueAt") ?: 0L
                val requiresEvidence = doc.getBoolean("requiresEvidence") ?: false
                Task(id, subjectId, groupId, teacherId, title, description, createdAt, dueAt, requiresEvidence)
            }.orEmpty()
            trySend(items)
        }
        awaitClose { registration.remove() }
    }
