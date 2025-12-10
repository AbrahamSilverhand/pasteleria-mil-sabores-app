package com.example.pasteleriamilsabores.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleriamilsabores.data.FraseDulceApiClient
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class FraseDulceUiState(
    val frase: String = "",
    val autor: String = "",
    val cargando: Boolean = false,
    val error: String? = null
)

class FraseDulceViewModel : ViewModel() {

    private val _uiState = MutableStateFlow(FraseDulceUiState(cargando = true))
    val uiState: StateFlow<FraseDulceUiState> = _uiState

    init {
        cargarFrase()
    }

    fun cargarFrase() {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(cargando = true, error = null)
            try {
                val lista = FraseDulceApiClient.api.getFraseAleatoria()
                val primera = lista.firstOrNull()
                if (primera != null) {
                    _uiState.value = FraseDulceUiState(
                        frase = primera.frase,
                        autor = primera.autor,
                        cargando = false
                    )
                } else {
                    _uiState.value = FraseDulceUiState(
                        frase = "",
                        autor = "",
                        cargando = false,
                        error = "La API no devolvió datos"
                    )
                }
            } catch (e: Exception) {
                _uiState.value = FraseDulceUiState(
                    cargando = false,
                    error = "No se pudo cargar la frase dulce"
                )
            }
        }
    }
}
