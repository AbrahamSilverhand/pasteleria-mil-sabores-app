package com.example.pasteleriamilsabores.data

import retrofit2.http.GET

interface FraseDulceApi {
    @GET("api/random")
    suspend fun getFraseAleatoria(): List<FraseResponse>
}
