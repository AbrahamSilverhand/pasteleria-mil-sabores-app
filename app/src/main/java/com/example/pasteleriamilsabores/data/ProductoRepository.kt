package com.example.pasteleriamilsabores.data

import com.example.pasteleriamilsabores.data.model.Producto
import com.example.pasteleriamilsabores.data.remote.ProductoApiService
import com.example.pasteleriamilsabores.data.remote.RetrofitClient

class ProductosRepository(
    private val api: ProductoApiService = RetrofitClient.productosApi
) {
    suspend fun obtenerProductos(): List<Producto> = api.getProductos()
}
