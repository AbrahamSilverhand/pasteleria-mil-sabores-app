package com.example.pasteleriamilsabores.data.model

data class Usuario(
    val id: Long? = null,
    val nombre: String,
    val email: String,
    val password: String,
    val telefono: String
)
