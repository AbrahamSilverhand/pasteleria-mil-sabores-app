package com.example.pasteleriamilsabores.data

import com.example.pasteleriamilsabores.data.FraseDulceApiClient.api

class FraseDulceRepository {

    suspend fun obtenerFraseAleatoria(): FraseResponse? {
        return try {
            val lista = api.getFraseAleatoria() // ← usa tu API real
            lista.firstOrNull()                 // la API devuelve una lista
        } catch (e: Exception) {
            null
        }
    }
}
