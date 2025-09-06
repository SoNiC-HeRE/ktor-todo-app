package com.example

import com.example.repository.TodoRepository
import com.example.routes.todoRoutes
import io.ktor.serialization.kotlinx.json.*
import io.ktor.server.application.*
import io.ktor.server.engine.*
import io.ktor.server.netty.*
import io.ktor.server.plugins.contentnegotiation.*
import io.ktor.server.response.*
import io.ktor.server.routing.*

fun main() {
    embeddedServer(Netty, port = 8080) {
        module()
    }.start(wait = true)
}

fun Application.module() {
    // Configure JSON serialization
    install(ContentNegotiation) {
        json()
    }
    
    // Initialize repository
    val todoRepository = TodoRepository()
    
    // Configure routing
    routing {
        get("/") {
            call.respondText("Welcome to Ktor Todo API! Visit /todos to see your todos.")
        }
        
        // Add todo routes
        todoRoutes(todoRepository)
    }
}