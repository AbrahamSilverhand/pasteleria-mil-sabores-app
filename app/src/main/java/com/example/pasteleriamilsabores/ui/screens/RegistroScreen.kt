package com.example.pasteleriamilsabores.ui.screens

import android.util.Patterns
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pasteleriamilsabores.ui.theme.Fondo
import com.example.pasteleriamilsabores.ui.theme.Choco
import com.example.pasteleriamilsabores.ui.viewmodel.AuthViewModel
import androidx.compose.runtime.collectAsState

@Composable
fun RegistroScreen(
    navController: NavController,
    viewModel: AuthViewModel
) {
    val uiState by viewModel.uiState.collectAsState()
    val context = LocalContext.current

    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var pass1 by remember { mutableStateOf("") }
    var pass2 by remember { mutableStateOf("") }

    var nombreError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passError by remember { mutableStateOf<String?>(null) }
    var pass2Error by remember { mutableStateOf<String?>(null) }

    fun esEmailValido(email: String): Boolean =
        Patterns.EMAIL_ADDRESS.matcher(email).matches()

    // Registro exitoso -> mensaje y volver a login
    LaunchedEffect(uiState.usuario) {
        val usuario = uiState.usuario
        if (usuario != null) {
            Toast.makeText(
                context,
                "Registro exitoso, ahora puedes iniciar sesión",
                Toast.LENGTH_LONG
            ).show()
            // Limpiamos estado y volvemos al login
            viewModel.logout()
            navController.navigate("login_screen") {
                popUpTo("registro_screen") { inclusive = true }
            }
        }
    }

    // Error desde backend
    LaunchedEffect(uiState.error) {
        uiState.error?.let { msg ->
            Toast.makeText(context, msg, Toast.LENGTH_LONG).show()
            viewModel.limpiarError()
        }
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Fondo)
            .padding(16.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .align(Alignment.Center),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Crear cuenta",
                style = MaterialTheme.typography.headlineMedium,
                color = Choco
            )

            Spacer(modifier = Modifier.height(16.dp))

            OutlinedTextField(
                value = nombre,
                onValueChange = {
                    nombre = it
                    nombreError = null
                },
                label = { Text("Nombre") },
                isError = nombreError != null,
                modifier = Modifier.fillMaxWidth()
            )
            nombreError?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = correo,
                onValueChange = {
                    correo = it
                    emailError = null
                },
                label = { Text("Correo electrónico") },
                isError = emailError != null,
                modifier = Modifier.fillMaxWidth()
            )
            emailError?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = pass1,
                onValueChange = {
                    pass1 = it
                    passError = null
                },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = passError != null,
                modifier = Modifier.fillMaxWidth()
            )
            passError?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(8.dp))

            OutlinedTextField(
                value = pass2,
                onValueChange = {
                    pass2 = it
                    pass2Error = null
                },
                label = { Text("Confirmar contraseña") },
                visualTransformation = PasswordVisualTransformation(),
                isError = pass2Error != null,
                modifier = Modifier.fillMaxWidth()
            )
            pass2Error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
            }

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = {
                    nombreError = null
                    emailError = null
                    passError = null
                    pass2Error = null

                    var valido = true

                    if (nombre.isBlank()) {
                        nombreError = "Ingresa tu nombre"
                        valido = false
                    }
                    if (!esEmailValido(correo)) {
                        emailError = "Correo no válido"
                        valido = false
                    }
                    if (pass1.length < 4) {
                        passError = "Mínimo 4 caracteres"
                        valido = false
                    }
                    if (pass1 != pass2) {
                        pass2Error = "Las contraseñas no coinciden"
                        valido = false
                    }

                    if (valido) {
                        viewModel.registrar(nombre, correo, pass1)
                    }
                },
                enabled = !uiState.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Registrarme")
            }

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                onClick = {
                    navController.navigate("login_screen") {
                        popUpTo("login_screen") { inclusive = true }
                    }
                },
                enabled = !uiState.cargando,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Volver a iniciar sesión")
            }
        }

        if (uiState.cargando) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(color = Choco)
            }
        }
    }
}
