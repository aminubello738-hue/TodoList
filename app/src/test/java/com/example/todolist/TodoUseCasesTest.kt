package com.example.todolist

import com.example.todolist.data.local.TodoDataSource
import com.example.todolist.data.model.TodoItemDto
import com.example.todolist.data.repository.TodoRepositoryImpl
import com.example.todolist.domain.usecase.GetTodosUseCase
import com.example.todolist.domain.usecase.ToggleTodoUseCase
import kotlinx.coroutines.test.runTest
import org.junit.Assert.assertEquals
import org.junit.Before
import org.junit.Test

// Фейковый источник данных с теми же 3 задачами, что в todos.json
class FakeTodoDataSource : TodoDataSource {
    override fun getTodos(): List<TodoItemDto> = listOf(
        TodoItemDto(1, "Купить молоко", "2 литра, обезжиренное", false),
        TodoItemDto(2, "Позвонить маме", "Спросить про выходные", true),
        TodoItemDto(3, "Сделать ДЗ по Android", "Clean Architecture + Compose", false)
    )
}

class TodoUseCasesTest {

    private lateinit var repository: TodoRepositoryImpl

    @Before
    fun setUp() {
        repository = TodoRepositoryImpl(FakeTodoDataSource())
    }

    // 1) GetTodosUseCase возвращает 3 задачи
    @Test
    fun getTodosUseCase_returnsThreeTodos() = runTest {
        val getTodos = GetTodosUseCase(repository)

        val todos = getTodos()

        assertEquals(3, todos.size)
    }

    // 2) toggleTodo меняет isCompleted
    @Test
    fun toggleTodo_changesIsCompleted() = runTest {
        val toggleTodo = ToggleTodoUseCase(repository)
        val before = repository.getTodos().first { it.id == 1 }.isCompleted

        toggleTodo(1)

        val after = repository.getTodos().first { it.id == 1 }.isCompleted
        assertEquals(!before, after)
    }
}
