package com.example.routes

import com.example.model.CreateTodoRequest
import com.example.model.UpdateTodoRequest
import com.example.repository.TodoRepository
import io.ktor.http.*
import io.ktor.server.application.*
import io.ktor.server.request.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun Route.todoRoutes(todoRepository: TodoRepository) {
    route("/todos") {
        // GET /todos - Get all todos
        get {
            val todos = todoRepository.getAllTodos()
            call.respond(HttpStatusCode.OK, todos)
        }

        // GET /todos/{id} - Get todo by ID
        get("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid ID"))
                return@get
            }

            val todo = todoRepository.getTodoById(id)
            if (todo == null) {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Todo not found"))
                return@get
            }

            call.respond(HttpStatusCode.OK, todo)
        }

        // POST /todos - Create new todo
        post {
            try {
                val request = call.receive<CreateTodoRequest>()
                val todo = todoRepository.createTodo(request.title, request.description, request.completed)
                call.respond(HttpStatusCode.Created, todo)
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid request body: ${e.message}"))
            }
        }

        // PUT /todos/{id} - Update todo
        put("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid ID"))
                return@put
            }

            try {
                val request = call.receive<UpdateTodoRequest>()
                val updatedTodo = todoRepository.updateTodo(id, request.title, request.description, request.completed)
                if (updatedTodo == null) {
                    call.respond(HttpStatusCode.NotFound, mapOf("error" to "Todo not found"))
                    return@put
                }
                call.respond(HttpStatusCode.OK, updatedTodo)
            } catch (e: Exception) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid request body"))
            }
        }

        // DELETE /todos/{id} - Delete todo
        delete("/{id}") {
            val id = call.parameters["id"]?.toIntOrNull()
            if (id == null) {
                call.respond(HttpStatusCode.BadRequest, mapOf("error" to "Invalid ID"))
                return@delete
            }

            val deleted = todoRepository.deleteTodo(id)
            if (!deleted) {
                call.respond(HttpStatusCode.NotFound, mapOf("error" to "Todo not found"))
                return@delete
            }

            call.respond(HttpStatusCode.NoContent)
        }
    }
}
