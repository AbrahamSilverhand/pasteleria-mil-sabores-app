package com.example.pasteleriamilsabores.data.remote

import com.example.pasteleriamilsabores.data.model.Pedido
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Path

interface PedidoApiService {

    @GET("api/pedidos/usuario/{usuarioId}")
    suspend fun getPedidosByUsuario(
        @Path("usuarioId") usuarioId: Long
    ): List<Pedido>

    @POST("api/pedidos")
    suspend fun crearPedido(
        @Body pedido: Pedido
    ): Pedido
}
