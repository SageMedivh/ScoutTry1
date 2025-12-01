package com.example.controltareasdocente.domain.model

data class User(
    val id: String,
    val name: String,
    val email: String,
    val role: UserRole
)

data class Student(
    val id: String,
    val name: String,
    val groupId: String
)

data class ParentStudentLink(
    val parentId: String,
    val studentId: String
)

data class Group(
    val id: String,
    val grade: String,
    val section: String
)

data class Subject(
    val id: String,
    val name: String
)

data class TeacherAssignment(
    val teacherId: String,
    val subjectId: String,
    val groupId: String
)

data class Task(
    val id: String,
    val subjectId: String,
    val groupId: String,
    val teacherId: String,
    val title: String,
    val description: String,
    val createdAt: Long,
    val dueAt: Long,
    val requiresEvidence: Boolean
)

data class TaskStatus(
    val taskId: String,
    val studentId: String,
    val status: TaskStatusType,
    val submittedAt: Long?,
    val teacherComment: String?
)

data class NotificationItem(
    val id: String,
    val userId: String,
    val type: NotificationType,
    val taskId: String?,
    val scheduledAt: Long,
    val sentAt: Long?,
    val read: Boolean
)
