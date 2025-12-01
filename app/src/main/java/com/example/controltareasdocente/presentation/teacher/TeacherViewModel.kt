package com.example.controltareasdocente.presentation.teacher

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.model.Subject
import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.model.TaskStatus
import com.example.controltareasdocente.domain.model.TaskStatusType
import com.example.controltareasdocente.domain.usecase.CreateTaskUseCase
import com.example.controltareasdocente.domain.usecase.GetTeacherGroupsUseCase
import com.example.controltareasdocente.domain.usecase.GetTeacherSubjectsUseCase
import com.example.controltareasdocente.domain.usecase.UpdateTaskStatusUseCase
import com.example.controltareasdocente.domain.repository.TaskRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class TeacherViewModel @Inject constructor(
    private val getTeacherGroupsUseCase: GetTeacherGroupsUseCase,
    private val getTeacherSubjectsUseCase: GetTeacherSubjectsUseCase,
    private val createTaskUseCase: CreateTaskUseCase,
    private val updateTaskStatusUseCase: UpdateTaskStatusUseCase,
    private val taskRepository: TaskRepository
) : ViewModel() {

    private val _uiState = MutableStateFlow(TeacherUiState())
    val uiState: StateFlow<TeacherUiState> = _uiState.asStateFlow()

    fun observeTeacher(teacherId: String) {
        if (_uiState.value.initialized) return
        _uiState.update { it.copy(initialized = true, loading = true) }
        viewModelScope.launch {
            getTeacherGroupsUseCase(teacherId).collect { groups ->
                _uiState.update { it.copy(groups = groups, loading = false) }
            }
        }
        viewModelScope.launch {
            getTeacherSubjectsUseCase(teacherId).collect { subjects ->
                _uiState.update { it.copy(subjects = subjects, loading = false) }
            }
        }
        viewModelScope.launch {
            taskRepository.getTasksForTeacher(teacherId).collect { tasks ->
                _uiState.update { it.copy(tasks = tasks, loading = false) }
            }
        }
    }

    fun getTaskStatuses(taskId: String): StateFlow<List<TaskStatus>> =
        taskRepository.getTaskStatusesForTask(taskId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun updateSelection(groupId: String?, subjectId: String?) {
        _uiState.update { current -> current.copy(selectedGroupId = groupId, selectedSubjectId = subjectId) }
    }

    fun createTask(task: Task, groupId: String, parentIds: List<String>) {
        viewModelScope.launch {
            createTaskUseCase(task, groupId, parentIds)
        }
    }

    fun updateTaskStatus(taskId: String, studentId: String, status: TaskStatusType) {
        viewModelScope.launch {
            updateTaskStatusUseCase(taskId, studentId, status)
        }
    }
}
