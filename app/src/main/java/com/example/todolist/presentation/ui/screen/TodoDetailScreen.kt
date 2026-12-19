package com.example.todolist.presentation.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import com.example.todolist.presentation.viewmodel.TodoViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TodoDetailScreen(
    viewModel: TodoViewModel,
    todoId: Int,
    onBack: () -> Unit
) {
    val todos by viewModel.todos.collectAsState()
    val todo = todos.find { it.id == todoId }

    Scaffold(
        modifier = Modifier.testTag("detail_screen"),
        topBar = { TopAppBar(title = { Text("Детали задачи") }) }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (todo == null) {
                Text("Задача не найдена")
            } else {
                Text(todo.title, style = MaterialTheme.typography.headlineSmall)
                Text(todo.description, style = MaterialTheme.typography.bodyLarge)
                Text(
                    text = if (todo.isCompleted) "Статус: выполнена" else "Статус: не выполнена",
                    style = MaterialTheme.typography.bodyLarge
                )
            }
            Button(onClick = onBack) { Text("Назад") }
        }
    }
}
