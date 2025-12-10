package com.example.pasteleriamilsabores.data.remote

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitClient {

    private const val BASE_URL_USUARIOS  = "http://172.20.10.5:8080/"
    private const val BASE_URL_PRODUCTOS = "http://172.20.10.5:8081/"
    private const val BASE_URL_PEDIDOS   = "http://172.20.10.5:8082/"

    private fun getRetrofit(baseUrl: String): Retrofit {
        return Retrofit.Builder()
            .baseUrl(baseUrl)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    val usuarioApi: UsuarioApi by lazy {
        getRetrofit(BASE_URL_USUARIOS).create(UsuarioApi::class.java)
    }

    val productosApi: ProductoApiService by lazy {
        getRetrofit(BASE_URL_PRODUCTOS).create(ProductoApiService::class.java)
    }

    val pedidosApi: PedidoApiService by lazy {
        getRetrofit(BASE_URL_PEDIDOS).create(PedidoApiService::class.java)
    }
}
