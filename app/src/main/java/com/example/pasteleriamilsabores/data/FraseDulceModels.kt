package com.example.pasteleriamilsabores.data

import com.google.gson.annotations.SerializedName

data class FraseResponse(
    @SerializedName("q") val frase: String,
    @SerializedName("a") val autor: String
)
