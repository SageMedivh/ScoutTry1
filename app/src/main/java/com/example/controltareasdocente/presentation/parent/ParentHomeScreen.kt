package com.example.controltareasdocente.presentation.parent

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controltareasdocente.domain.model.Student
import com.example.controltareasdocente.domain.model.Task

@Composable
fun ParentHomeScreen(
    parentId: String,
    viewModel: ParentViewModel,
    onStudentSelected: (Student) -> Unit,
    onTaskSelected: (Task, Student) -> Unit
) {
    viewModel.observeParent(parentId)
    val uiState by viewModel.uiState.collectAsState()
    val students = uiState.students
    val selectedStudent = uiState.selectedStudent
    val tasksState by viewModel.getTasksForSelectedStudent().collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Hijos vinculados")
        LazyColumn {
            items(students) { student ->
                Card(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 6.dp)
                        .clickable {
                            viewModel.selectStudent(student)
                            onStudentSelected(student)
                        }
                ) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = student.name)
                        Text(text = "Grupo ${'$'}{student.groupId}")
                    }
                }
            }
        }
        selectedStudent?.let { student ->
            Text(text = "Tareas de ${'$'}{student.name}", modifier = Modifier.padding(top = 12.dp))
            LazyColumn {
                items(tasksState) { task ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp)
                            .clickable { onTaskSelected(task, student) }
                    ) {
                        Column(modifier = Modifier.padding(12.dp)) {
                            Text(text = task.title)
                            Text(text = "Entrega: ${'$'}{task.dueAt}")
                        }
                    }
                }
            }
        }
    }
}
