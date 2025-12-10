package com.example.pasteleriamilsabores.ui.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleriamilsabores.data.UserRepository
import com.example.pasteleriamilsabores.data.model.Usuario
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class AuthUiState(
    val usuario: Usuario? = null,
    val cargando: Boolean = false,
    val error: String? = null
)

class AuthViewModel : ViewModel() {

    private val repository = UserRepository()

    private val _uiState = MutableStateFlow(AuthUiState())
    val uiState: StateFlow<AuthUiState> = _uiState

    fun registrar(nombre: String, email: String, pass: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(cargando = true)
            try {
                val resp = repository.register(nombre, email, pass)
                if (resp.isSuccessful) {
                    _uiState.value = AuthUiState(usuario = resp.body()?.usuario)
                } else {
                    _uiState.value = AuthUiState(error = "Error al registrar: ${resp.code()}")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(error = "Error de red: ${e.message}")
            }
        }
    }

    fun login(email: String, pass: String) {
        viewModelScope.launch {
            _uiState.value = AuthUiState(cargando = true)
            try {
                val resp = repository.login(email, pass)
                if (resp.isSuccessful) {
                    _uiState.value = AuthUiState(usuario = resp.body()?.usuario)
                } else {
                    _uiState.value = AuthUiState(error = "Login fallido: ${resp.code()}")
                }
            } catch (e: Exception) {
                _uiState.value = AuthUiState(error = "Error de conexión")
            }
        }
    }

    fun limpiarError() {
        _uiState.value = _uiState.value.copy(error = null)
    }

    fun logout() {
        _uiState.value = AuthUiState()
    }
}
