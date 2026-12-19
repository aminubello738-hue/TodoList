package com.example.todolist.data.model

import com.example.todolist.domain.model.TodoItem

// DTO используется только в слое Data
data class TodoItemDto(
    val id: Int,
    val title: String,
    val description: String,
    val isCompleted: Boolean
)

// Преобразование DTO -> доменная модель
fun TodoItemDto.toDomain(): TodoItem = TodoItem(
    id = id,
    title = title,
    description = description,
    isCompleted = isCompleted
)
