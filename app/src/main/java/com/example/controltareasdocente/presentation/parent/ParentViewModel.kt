package com.example.controltareasdocente.presentation.parent

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.controltareasdocente.domain.model.NotificationItem
import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.usecase.GetNotificationsForUserUseCase
import com.example.controltareasdocente.domain.usecase.GetParentStudentsUseCase
import com.example.controltareasdocente.domain.usecase.GetTasksForStudentUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class ParentViewModel @Inject constructor(
    private val getParentStudentsUseCase: GetParentStudentsUseCase,
    private val getTasksForStudentUseCase: GetTasksForStudentUseCase,
    private val getNotificationsForUserUseCase: GetNotificationsForUserUseCase
) : ViewModel() {

    private val _selectedStudent = MutableStateFlow<Student?>(null)
    val selectedStudent: StateFlow<Student?> = _selectedStudent.asStateFlow()

    fun selectStudent(student: Student) {
        _selectedStudent.value = student
    }

    fun getStudents(parentId: String) = getParentStudentsUseCase(parentId)
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())

    fun getTasksForSelectedStudent(): StateFlow<List<Task>> =
        _selectedStudent.value?.let { student ->
            getTasksForStudentUseCase(student.groupId)
                .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
        } ?: MutableStateFlow(emptyList())

    fun getNotifications(userId: String): StateFlow<List<NotificationItem>> =
        getNotificationsForUserUseCase(userId)
            .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), emptyList())
}
