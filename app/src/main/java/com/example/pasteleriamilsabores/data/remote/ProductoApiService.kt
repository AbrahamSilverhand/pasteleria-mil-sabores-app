package com.example.pasteleriamilsabores.data.remote

import com.example.pasteleriamilsabores.data.model.Producto
import retrofit2.http.GET

interface ProductoApiService {

    @GET("api/productos")
    suspend fun getProductos(): List<Producto>

}
