package com.example.pasteleriamilsabores.data

import com.example.pasteleriamilsabores.data.model.AuthResponse
import com.example.pasteleriamilsabores.data.model.LoginRequest
import com.example.pasteleriamilsabores.data.model.RegistroRequest
import com.example.pasteleriamilsabores.data.remote.RetrofitClient
import retrofit2.Response

class UserRepository {

    suspend fun login(email: String, password: String): Response<AuthResponse> {
        val request = LoginRequest(email, password)
        return RetrofitClient.usuarioApi.login(request)
    }

    suspend fun register(nombre: String, email: String, password: String): Response<AuthResponse> {
        val request = RegistroRequest(
            nombre = nombre,
            email = email,
            password = password,
            telefono = ""
        )
        return RetrofitClient.usuarioApi.register(request)
    }
}
