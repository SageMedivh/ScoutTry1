package com.example.controltareasdocente.presentation.teacher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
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
import com.example.controltareasdocente.domain.model.Task

@Composable
fun TeacherTaskListScreen(
    teacherId: String,
    groupId: String?,
    subjectId: String?,
    viewModel: TeacherViewModel,
    onTaskSelected: (Task) -> Unit
) {
    viewModel.observeTeacher(teacherId)
    viewModel.updateSelection(groupId, subjectId)
    val uiState by viewModel.uiState.collectAsState()
    val tasks = uiState.tasks.filter { task ->
        (groupId == null || task.groupId == groupId) && (subjectId == null || task.subjectId == subjectId)
    }

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Tareas creadas")
        LazyColumn {
            items(tasks) { task ->
                Card(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(vertical = 6.dp)
                        .clickable { onTaskSelected(task) }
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
