package com.example.pasteleriamilsabores.ui.screens

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pasteleriamilsabores.data.model.Pedido
import com.example.pasteleriamilsabores.ui.theme.Choco
import com.example.pasteleriamilsabores.ui.theme.Fondo
import com.example.pasteleriamilsabores.viewmodel.CartItem
import com.example.pasteleriamilsabores.viewmodel.CartViewModel
import com.example.pasteleriamilsabores.viewmodel.PedidosViewModel

@Composable
fun CarritoScreen(
    cartViewModel: CartViewModel,
    usuarioId: Long?,
    nombreUsuario: String?,
    onSeguirComprando: () -> Unit
) {
    val items = cartViewModel.items
    val total = cartViewModel.total
    val context = LocalContext.current

    val pedidosViewModel: PedidosViewModel = viewModel()

    var mostrarDialogo by remember { mutableStateOf(false) }
    var nombreCliente by remember { mutableStateOf(nombreUsuario ?: "") }
    var telefono by remember { mutableStateOf("") }
    var direccion by remember { mutableStateOf("") }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .padding(16.dp)
    ) {
        if (items.isEmpty()) {
            Column(
                modifier = Modifier.align(Alignment.Center),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Text(text = "Tu carrito está vacío 😢", color = Choco)
                Spacer(modifier = Modifier.height(8.dp))
                Button(onClick = onSeguirComprando) {
                    Text("Ir al catálogo")
                }
            }
        } else {
            Column(
                modifier = Modifier.fillMaxSize()
            ) {
                Text(
                    text = "Carrito de compras",
                    style = MaterialTheme.typography.titleLarge,
                    color = Choco
                )

                Spacer(modifier = Modifier.height(16.dp))

                LazyColumn(
                    modifier = Modifier.weight(1f),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(items) { item ->
                        CarritoItemRow(item = item)
                    }
                }

                Spacer(modifier = Modifier.height(16.dp))

                Text(
                    text = "Total: $$total",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    color = Choco
                )

                Spacer(modifier = Modifier.height(16.dp))

                // Botones de acción del carrito
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            cartViewModel.limpiar()
                        }
                    ) {
                        Text("Vaciar carrito")
                    }

                    Button(
                        modifier = Modifier.weight(1f),
                        onClick = {
                            if (items.isEmpty()) {
                                Toast.makeText(
                                    context,
                                    "El carrito está vacío",
                                    Toast.LENGTH_LONG
                                ).show()
                            } else if (usuarioId == null) {
                                Toast.makeText(
                                    context,
                                    "Debes iniciar sesión para comprar",
                                    Toast.LENGTH_LONG
                                ).show()
                            } else {
                                mostrarDialogo = true
                            }
                        }
                    ) {
                        Text("Comprar")
                    }
                }
            }
        }
    }

    // Diálogo para confirmar datos del pedido
    if (mostrarDialogo) {
        AlertDialog(
            onDismissRequest = { mostrarDialogo = false },
            title = {
                Text("Confirmar pedido")
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = nombreCliente,
                        onValueChange = { nombreCliente = it },
                        label = { Text("Nombre") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = telefono,
                        onValueChange = { telefono = it },
                        label = { Text("Teléfono") },
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = direccion,
                        onValueChange = { direccion = it },
                        label = { Text("Dirección") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (usuarioId == null) {
                            Toast.makeText(
                                context,
                                "Debes iniciar sesión",
                                Toast.LENGTH_LONG
                            ).show()
                            return@Button
                        }

                        if (nombreCliente.isBlank() || telefono.isBlank() || direccion.isBlank()) {
                            Toast.makeText(
                                context,
                                "Completa todos los datos",
                                Toast.LENGTH_LONG
                            ).show()
                            return@Button
                        }

                        val pedido = Pedido(
                            usuarioId = usuarioId,
                            nombreCliente = nombreCliente,
                            telefono = telefono,
                            direccion = direccion,
                            estado = "PENDIENTE",
                            total = total.toInt()
                        )

                        pedidosViewModel.crearPedido(
                            pedido,
                            onSuccess = {
                                Toast.makeText(
                                    context,
                                    "Pedido creado correctamente",
                                    Toast.LENGTH_LONG
                                ).show()
                                cartViewModel.limpiar()
                                mostrarDialogo = false
                            },
                            onError = { msg ->
                                Toast.makeText(
                                    context,
                                    "Error: $msg",
                                    Toast.LENGTH_LONG
                                ).show()
                            }
                        )
                    }
                ) {
                    Text("Confirmar")
                }
            },
            dismissButton = {
                OutlinedButton(onClick = { mostrarDialogo = false }) {
                    Text("Cancelar")
                }
            }
        )
    }
}

@Composable
fun CarritoItemRow(item: CartItem) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .padding(12.dp),
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Column {
            Text(text = item.producto.nombre, fontWeight = FontWeight.SemiBold)
            Text(text = "Cantidad: ${item.cantidad}")
        }
        Text(text = "$${item.producto.precio * item.cantidad}")
    }
}
