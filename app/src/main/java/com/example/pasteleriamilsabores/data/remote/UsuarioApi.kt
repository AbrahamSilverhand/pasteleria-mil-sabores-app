package com.example.pasteleriamilsabores.data.remote

import com.example.pasteleriamilsabores.data.model.AuthResponse
import com.example.pasteleriamilsabores.data.model.LoginRequest
import com.example.pasteleriamilsabores.data.model.RegistroRequest
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.POST

interface UsuarioApi {

    @POST("api/usuarios/login")
    suspend fun login(
        @Body request: LoginRequest
    ): Response<AuthResponse>

    @POST("api/usuarios/register")
    suspend fun register(
        @Body request: RegistroRequest
    ): Response<AuthResponse>
}
