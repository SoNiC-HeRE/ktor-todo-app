package com.example.model

import kotlinx.serialization.Serializable

@Serializable
data class Todo(
    val id: Int,
    val title: String,
    val description: String? = null,
    val completed: Boolean = false
)

@Serializable
data class CreateTodoRequest(
    val title: String,
    val description: String? = null,
    val completed: Boolean = false
)

@Serializable
data class UpdateTodoRequest(
    val title: String? = null,
    val description: String? = null,
    val completed: Boolean? = null
)
