package com.example.pasteleriamilsabores.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.pasteleriamilsabores.data.model.Producto
import com.example.pasteleriamilsabores.ui.theme.Choco
import com.example.pasteleriamilsabores.ui.theme.Fondo
import com.example.pasteleriamilsabores.ui.theme.TextoPrincipal
import com.example.pasteleriamilsabores.ui.theme.TextoSecundario
import androidx.compose.material3.Button
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text



@Composable
fun CatalogoScreen(
    productos: List<Producto>,
    cargando: Boolean,
    error: String?,
    onProductoClick: (Producto) -> Unit,
    onAgregarAlCarrito: (Producto) -> Unit,
    onVerCarrito: () -> Unit
)
 {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Text(
                text = "Pastelería Mil Sabores",
                style = MaterialTheme.typography.titleLarge,
                color = Choco
            )


            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = "Catálogo de productos",
                style = MaterialTheme.typography.titleLarge,
                color = TextoSecundario
            )


            Spacer(modifier = Modifier.height(16.dp))

            if (error != null) {
                Text(
                    text = error,
                    color = Choco,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End
                ) {
                    androidx.compose.material3.OutlinedButton(onClick = onVerCarrito) {
                        Text("Ver carrito")
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

            }


            LazyColumn(
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                items(productos) { producto ->
                    ProductoCard(
                        producto = producto,
                        onClick = { onProductoClick(producto) },
                        onAgregarAlCarrito = onAgregarAlCarrito
                    )
                }

            }
        }

        if (cargando) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Choco)
            }
        }
    }
}

@Composable
fun ProductoCard(
    producto: Producto,
    onClick: () -> Unit,
    onAgregarAlCarrito: (Producto) -> Unit
) {
    // ...

    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onClick() },
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column(
            modifier = Modifier
                .padding(16.dp)
        ) {
            Text(
                text = producto.nombre,
                fontSize = 18.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextoPrincipal,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(4.dp))

            Text(
                text = producto.categoria,
                style = MaterialTheme.typography.bodySmall,
                color = TextoSecundario
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = producto.descripcion,
                style = MaterialTheme.typography.bodySmall,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = "Precio: \$${producto.precio}",
                fontWeight = FontWeight.Bold,
                color = Choco
            )
            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = { onAgregarAlCarrito(producto) },
                modifier = Modifier.align(Alignment.End)
            ) {
                Text("Agregar al carrito")
            }

        }
    }
}
