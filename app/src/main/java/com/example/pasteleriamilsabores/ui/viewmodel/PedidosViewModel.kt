package com.example.pasteleriamilsabores.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleriamilsabores.data.model.Pedido
import com.example.pasteleriamilsabores.data.remote.RetrofitClient
import kotlinx.coroutines.launch

data class PedidoUiState(
    val pedidos: List<Pedido> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

class PedidosViewModel : ViewModel() {

    var uiState by mutableStateOf(PedidoUiState())
        private set

    fun cargarPedidos(usuarioId: Long) {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)
            try {
                val pedidos = RetrofitClient.pedidosApi.getPedidosByUsuario(usuarioId)
                uiState = uiState.copy(
                    cargando = false,
                    pedidos = pedidos
                )
            } catch (e: Exception) {
                e.printStackTrace()
                uiState = uiState.copy(
                    cargando = false,
                    error = "Error al cargar pedidos: ${e.message}"
                )
            }
        }
    }

    fun crearPedido(
        pedido: Pedido,
        onSuccess: () -> Unit = {},
        onError: (String) -> Unit = {}
    ) {
        viewModelScope.launch {
            try {
                RetrofitClient.pedidosApi.crearPedido(pedido)
                onSuccess()
            } catch (e: Exception) {
                e.printStackTrace()
                onError(e.message ?: "Error al crear pedido")
            }
        }
    }
}
