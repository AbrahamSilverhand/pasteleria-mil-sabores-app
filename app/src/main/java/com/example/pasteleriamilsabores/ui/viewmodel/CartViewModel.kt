package com.example.pasteleriamilsabores.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import com.example.pasteleriamilsabores.data.model.Producto

data class CartItem(
    val producto: Producto,
    val cantidad: Int
)

class CartViewModel : ViewModel() {

    var items by mutableStateOf<List<CartItem>>(emptyList())
        private set

    val total: Int
        get() = items.sumOf { it.producto.precio * it.cantidad }

    fun agregarProducto(producto: Producto) {
        val existente = items.find { it.producto.codigo == producto.codigo }
        items = if (existente == null) {
            items + CartItem(producto, 1)
        } else {
            items.map {
                if (it.producto.codigo == producto.codigo) {
                    it.copy(cantidad = it.cantidad + 1)
                } else it
            }
        }
    }

    fun cambiarCantidad(codigoProducto: String, nuevaCantidad: Int) {
        if (nuevaCantidad <= 0) {
            eliminarProducto(codigoProducto)
        } else {
            items = items.map {
                if (it.producto.codigo == codigoProducto) {
                    it.copy(cantidad = nuevaCantidad)
                } else it
            }
        }
    }

    fun eliminarProducto(codigoProducto: String) {
        items = items.filterNot { it.producto.codigo == codigoProducto }
    }

    fun limpiar() {
        items = emptyList()
    }
}
