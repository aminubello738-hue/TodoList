package com.example.todolist.domain.model

// Доменная модель задачи
data class TodoItem(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)
