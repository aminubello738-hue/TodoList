package com.example.todolist.data.repository

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.toDomain
import com.example.todolist.domain.model.TodoItem
import com.example.todolist.domain.repository.TodoRepository
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext

// Реализация репозитория (заглушка): читает JSON один раз,
// затем хранит задачи в памяти и меняет статус локально
class TodoRepositoryImpl(
    private val dataSource: TodoDataSource
) : TodoRepository {

    private var cache: MutableList<TodoItem>? = null

    override suspend fun getTodos(): List<TodoItem> {
        val todos = cache ?: withContext(Dispatchers.IO) {
            dataSource.getTodos().map { it.toDomain() }.toMutableList()
        }.also { cache = it }
        return todos.toList()
    }

    override suspend fun toggleTodo(id: Int) {
        if (cache == null) getTodos()
        val todos = cache ?: return
        val index = todos.indexOfFirst { it.id == id }
        if (index != -1) {
            val item = todos[index]
            todos[index] = item.copy(isCompleted = !item.isCompleted)
        }
    }
}
