package com.example.pasteleriamilsabores.data.model

data class Pedido(
    val id: Long? = null,
    val usuarioId: Long,
    val nombreCliente: String,
    val telefono: String,
    val direccion: String,
    val estado: String,
    val total: Int,
    val fechaCreacion: String? = null
)
