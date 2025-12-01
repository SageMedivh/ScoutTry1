package com.example.controltareasdocente.presentation.parent

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.controltareasdocente.domain.model.Task
import com.example.controltareasdocente.domain.model.TaskStatusType

@Composable
fun ParentTaskListScreen(
    tasks: List<Task>,
    filter: TaskStatusType? = null,
    onTaskSelected: (Task) -> Unit
) {
    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Tareas")
        LazyColumn {
            items(tasks.filter { filter == null || it.title.contains(filter.name, ignoreCase = true).not() }) { task ->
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
