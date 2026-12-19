package com.example.todolist

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.todolist.data.local.TodoJsonDataSource
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.navigation.TodoNavGraph
import com.example.todolist.presentation.viewmodel.TodoViewModel
import com.example.todolist.ui.theme.TodoListTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        // Data-слой: источник данных + реализация репозитория
        val repository = TodoRepositoryImpl(TodoJsonDataSource(applicationContext))

        setContent {
            TodoListTheme {
                val todoViewModel: TodoViewModel =
                    viewModel(factory = TodoViewModel.factory(repository))
                TodoNavGraph(viewModel = todoViewModel)
            }
        }
    }
}
