package com.example.controltareasdocente.presentation.teacher

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controltareasdocente.domain.model.TaskStatus
import com.example.controltareasdocente.domain.model.TaskStatusType

@Composable
fun TeacherTaskDetailScreen(
    taskId: String,
    viewModel: TeacherViewModel
) {
    val statuses by viewModel.getTaskStatuses(taskId).collectAsState()

    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = "Estados de entrega")
        LazyColumn {
            items(statuses) { status ->
                TaskStatusRow(status = status, onUpdate = { newStatus ->
                    viewModel.updateTaskStatus(taskId, status.studentId, newStatus)
                })
            }
        }
    }
}

@Composable
private fun TaskStatusRow(status: TaskStatus, onUpdate: (TaskStatusType) -> Unit) {
    Card(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 6.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
            Text(text = "Alumno: ${'$'}{status.studentId}")
            Text(text = "Estado: ${'$'}{status.status}")
            Row {
                Button(onClick = { onUpdate(TaskStatusType.SUBMITTED) }) {
                    Text("Entregada")
                }
                Button(onClick = { onUpdate(TaskStatusType.LATE) }, modifier = Modifier.padding(start = 8.dp)) {
                    Text("Atrasada")
                }
            }
        }
    }
}
