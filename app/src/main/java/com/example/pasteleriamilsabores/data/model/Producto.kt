package com.example.pasteleriamilsabores.data.model

data class Producto(
    val codigo: String,
    val categoria: String,
    val nombre: String,
    val precio: Int,
    val descripcion: String,
    val tipo: String,
    val forma: String?,     // puede ser null
    val img: String         // ruta de la imagen
)