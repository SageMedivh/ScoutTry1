package com.example.controltareasdocente.domain.repository

import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.model.TaskStatus
import com.example.controltareasdocente.domain.model.TaskStatusType
import kotlinx.coroutines.flow.Flow

interface TaskRepository {
    suspend fun createTask(task: Task, groupId: String)
    fun getTasksForTeacher(teacherId: String): Flow<List<Task>>
    fun getTasksForGroup(groupId: String): Flow<List<Task>>
    fun getTaskStatusesForTask(taskId: String): Flow<List<TaskStatus>>
    suspend fun updateTaskStatus(taskId: String, studentId: String, newStatus: TaskStatusType)
}
