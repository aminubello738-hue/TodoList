package com.example.todolist.domain.repository

import com.example.todolist.domain.model.TodoItem

// Интерфейс репозитория находится в слое Domain
interface TodoRepository {
    suspend fun getTodos(): List<TodoItem>
    suspend fun toggleTodo(id: Int)
}
