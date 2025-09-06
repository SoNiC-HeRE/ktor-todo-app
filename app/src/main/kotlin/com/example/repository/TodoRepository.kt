package com.example.repository

import com.example.model.Todo
import java.util.concurrent.atomic.AtomicInteger

class TodoRepository {
    private val todos = mutableMapOf<Int, Todo>()
    private val nextId = AtomicInteger(1)

    fun getAllTodos(): List<Todo> = todos.values.toList()

    fun getTodoById(id: Int): Todo? = todos[id]

    fun createTodo(title: String, description: String?, completed: Boolean = false): Todo {
        val id = nextId.getAndIncrement()
        val todo = Todo(id, title, description, completed)
        todos[id] = todo
        return todo
    }

    fun updateTodo(id: Int, title: String?, description: String?, completed: Boolean?): Todo? {
        val existingTodo = todos[id] ?: return null
        val updatedTodo = existingTodo.copy(
            title = title ?: existingTodo.title,
            description = description ?: existingTodo.description,
            completed = completed ?: existingTodo.completed
        )
        todos[id] = updatedTodo
        return updatedTodo
    }

    fun deleteTodo(id: Int): Boolean {
        return todos.remove(id) != null
    }
}
