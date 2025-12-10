package com.example.pasteleriamilsabores.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pasteleriamilsabores.ui.theme.Choco
import com.example.pasteleriamilsabores.ui.theme.Fondo
import com.example.pasteleriamilsabores.ui.theme.TextoSecundario
import com.example.pasteleriamilsabores.viewmodel.ProductosViewModel

@Composable
fun DetalleProductoScreen(codigoProducto: String) {

    // ViewModel de productos
    val productosViewModel: ProductosViewModel = viewModel()
    // 👇 OJO: tu uiState es un mutableStateOf, se lee directo, sin collectAsState
    val uiState = productosViewModel.uiState

    // Buscamos el producto por código
    val producto = uiState.productos.firstOrNull { it.codigo == codigoProducto }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .padding(16.dp)
    ) {
        when {
            uiState.cargando -> {
                Text(
                    text = "Cargando producto...",
                    color = Choco,
                    fontWeight = FontWeight.Bold
                )
            }

            producto == null -> {
                Text(
                    text = "Producto no encontrado",
                    color = Choco,
                    fontWeight = FontWeight.Bold
                )
            }

            else -> {
                Column(
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Text(
                        text = producto.nombre,
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = Choco
                    )

                    Text(
                        text = producto.categoria,
                        style = MaterialTheme.typography.bodyMedium,
                        color = TextoSecundario
                    )

                    Text(
                        text = "Código: ${producto.codigo}",
                        style = MaterialTheme.typography.bodySmall,
                        color = TextoSecundario
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = producto.descripcion,
                        style = MaterialTheme.typography.bodyMedium
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Text(
                        text = "Tipo: ${producto.tipo}" +
                                (producto.forma?.let { " | Forma: $it" } ?: ""),
                        style = MaterialTheme.typography.bodySmall,
                        color = TextoSecundario
                    )

                    Spacer(modifier = Modifier.height(12.dp))

                    Text(
                        text = "Precio: \$${producto.precio}",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Choco
                    )
                }
            }
        }
    }
}
