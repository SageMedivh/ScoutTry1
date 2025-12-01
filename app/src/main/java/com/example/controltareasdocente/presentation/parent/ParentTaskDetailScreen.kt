package com.example.controltareasdocente.presentation.parent

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controltareasdocente.domain.model.Task

@Composable
fun ParentTaskDetailScreen(task: Task) {
    Column(modifier = Modifier.padding(16.dp)) {
        Text(text = task.title)
        Text(text = task.description)
        Text(text = "Entrega: ${'$'}{task.dueAt}")
        Text(text = "Materia: ${'$'}{task.subjectId}")
    }
}
