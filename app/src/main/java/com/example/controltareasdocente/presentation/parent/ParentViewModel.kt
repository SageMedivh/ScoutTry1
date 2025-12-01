package com.example.controltareasdocente.presentation.parent

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.usecase.GetParentStudentsUseCase
import com.example.controltareasdocente.domain.usecase.GetTasksForStudentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.flatMapLatest
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch

@HiltViewModel
class ParentViewModel @Inject constructor(
    private val getParentStudentsUseCase: GetParentStudentsUseCase,
    private val getTasksForStudentUseCase: GetTasksForStudentUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(ParentUiState())
    val uiState: StateFlow<ParentUiState> = _uiState.asStateFlow()

    fun observeParent(parentId: String) {
        if (_uiState.value.initialized) return
        _uiState.update { it.copy(initialized = true, loading = true) }
        viewModelScope.launch {
            getParentStudentsUseCase(parentId).collect { students ->
                _uiState.update { it.copy(students = students, loading = false) }
                if (_uiState.value.selectedStudent == null) {
                    students.firstOrNull()?.let { selectStudent(it) }
                }
            }
        }
    }

    fun getTasksForSelectedStudent(): StateFlow<List<Task>> =
        uiState.flatMapLatest { state ->
            state.selectedStudent?.let { getTasksForStudentUseCase(it.id) } ?: flowOf(emptyList())
        }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun selectStudent(student: Student) {
        _uiState.update { it.copy(selectedStudent = student) }
    }
}
