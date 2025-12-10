package com.example.pasteleriamilsabores.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pasteleriamilsabores.data.ProductosRepository
import com.example.pasteleriamilsabores.data.model.Producto
import kotlinx.coroutines.launch

data class ProductosUiState(
    val productos: List<Producto> = emptyList(),
    val cargando: Boolean = false,
    val error: String? = null
)

class ProductosViewModel(
    private val repository: ProductosRepository = ProductosRepository()
) : ViewModel() {

    var uiState by mutableStateOf(ProductosUiState())
        private set

    init {
        cargarProductos()
    }

    fun cargarProductos() {
        viewModelScope.launch {
            uiState = uiState.copy(cargando = true, error = null)

            try {
                val productos = repository.obtenerProductos()
                uiState = uiState.copy(
                    cargando = false,
                    productos = productos
                )
            } catch (e: Exception) {
                e.printStackTrace()
                uiState = uiState.copy(
                    cargando = false,
                    error = e.localizedMessage ?: e.toString()
                )
            }
        }
    }
}
