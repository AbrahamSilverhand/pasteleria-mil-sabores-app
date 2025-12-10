package com.example.pasteleriamilsabores.data

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object FraseDulceApiClient {

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://zenquotes.io/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()

    val api: FraseDulceApi = retrofit.create(FraseDulceApi::class.java)
}
