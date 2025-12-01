package com.example.controltareasdocente.presentation.teacher

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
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
import com.example.controltareasdocente.domain.model.Group
import com.example.controltareasdocente.domain.model.Subject

@Composable
fun TeacherHomeScreen(
    teacherId: String,
    viewModel: TeacherViewModel,
    onOpenTaskList: (Group, Subject) -> Unit,
    onCreateTask: (Group, Subject) -> Unit
) {
    viewModel.observeTeacher(teacherId)
    val uiState by viewModel.uiState.collectAsState()
    val groups = uiState.groups
    val subjects = uiState.subjects

    Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
        Text(text = "Grupos asignados")
        Spacer(modifier = Modifier.padding(8.dp))
        LazyColumn(modifier = Modifier.weight(1f)) {
            items(groups) { group ->
                Card(modifier = Modifier
                    .fillMaxWidth()
                    .padding(vertical = 4.dp)) {
                    Column(modifier = Modifier.padding(12.dp)) {
                        Text(text = "Grupo ${'$'}{group.grade}${'$'}{group.section}")
                        subjects.firstOrNull()?.let { subject ->
                            Text(
                                text = "Materia: ${'$'}{subject.name}",
                                modifier = Modifier.clickable { onOpenTaskList(group, subject) }
                            )
                            Button(onClick = { onCreateTask(group, subject) }) {
                                Text("Crear tarea")
                            }
                        }
                    }
                }
            }
        }
    }
}
