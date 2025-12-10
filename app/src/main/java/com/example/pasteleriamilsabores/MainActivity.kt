package com.example.pasteleriamilsabores

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.pasteleriamilsabores.ui.screens.CarritoScreen
import com.example.pasteleriamilsabores.ui.screens.CatalogoScreen
import com.example.pasteleriamilsabores.ui.screens.DetalleProductoScreen
import com.example.pasteleriamilsabores.ui.screens.HomeScreen
import com.example.pasteleriamilsabores.ui.screens.LoginScreen
import com.example.pasteleriamilsabores.ui.screens.PerfilScreen
import com.example.pasteleriamilsabores.ui.screens.RegistroScreen
import com.example.pasteleriamilsabores.ui.theme.PasteleriaMilSaboresTheme
import com.example.pasteleriamilsabores.ui.viewmodel.AuthViewModel
import com.example.pasteleriamilsabores.viewmodel.CartViewModel
import com.example.pasteleriamilsabores.viewmodel.ProductosViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            PasteleriaMilSaboresApp()
        }
    }
}

@Composable
fun PasteleriaMilSaboresApp() {
    PasteleriaMilSaboresTheme {
        val navController = rememberNavController()

        // ViewModels
        val authViewModel: AuthViewModel = viewModel()
        val productosViewModel: ProductosViewModel = viewModel()
        val cartViewModel: CartViewModel = viewModel()
        val authState by authViewModel.uiState.collectAsState()

        // Ruta actual
        val navBackStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = navBackStackEntry?.destination?.route

        // Pantallas con bottom bar
        val showBottomBar = currentRoute in listOf(
            "home_screen",
            "catalogo_screen",
            "carrito_screen",
            "perfil_screen"
        )

        var selectedTab by rememberSaveable { mutableStateOf("home") }

        Scaffold(
            bottomBar = {
                if (showBottomBar) {
                    NavigationBar {
                        NavigationBarItem(
                            selected = selectedTab == "home",
                            onClick = {
                                selectedTab = "home"
                                navController.navigate("home_screen") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("🏠") },
                            label = { Text("Inicio") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == "catalogo",
                            onClick = {
                                selectedTab = "catalogo"
                                navController.navigate("catalogo_screen") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("📖") },
                            label = { Text("Catálogo") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == "carrito",
                            onClick = {
                                selectedTab = "carrito"
                                navController.navigate("carrito_screen") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("🛒") },
                            label = { Text("Carrito") }
                        )
                        NavigationBarItem(
                            selected = selectedTab == "perfil",
                            onClick = {
                                selectedTab = "perfil"
                                navController.navigate("perfil_screen") {
                                    launchSingleTop = true
                                }
                            },
                            icon = { Text("👤") },
                            label = { Text("Perfil") }
                        )
                    }
                }
            }
        ) { innerPadding ->
            Surface(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                color = MaterialTheme.colorScheme.background
            ) {

                NavHost(
                    navController = navController,
                    startDestination = "home_screen"
                ) {
                    // LOGIN (sin bottom bar)
                    composable("login_screen") {
                        LoginScreen(
                            navController = navController,
                            viewModel = authViewModel
                        )
                    }

                    // REGISTRO (sin bottom bar)
                    composable("registro_screen") {
                        RegistroScreen(
                            navController = navController,
                            viewModel = authViewModel
                        )
                    }

                    // HOME
                    composable("home_screen") {
                        HomeScreen(
                            nombreUsuario = authState.usuario?.nombre
                        )
                    }


                    // CATÁLOGO
                    composable("catalogo_screen") {
                        // Aquí NO usamos collectAsState, por si uiState no es StateFlow
                        val uiState = productosViewModel.uiState

                        CatalogoScreen(
                            productos = uiState.productos,
                            cargando = uiState.cargando,
                            error = uiState.error,
                            onProductoClick = { producto ->
                                navController.navigate("detalle_producto/${producto.codigo}")
                            },
                            onAgregarAlCarrito = { producto ->
                                cartViewModel.agregarProducto(producto)
                            },
                            onVerCarrito = {
                                navController.navigate("carrito_screen")
                            }
                        )
                    }

                    // CARRITO
                    composable("carrito_screen") {
                        CarritoScreen(
                            cartViewModel = cartViewModel,
                            usuarioId = authState.usuario?.id,
                            nombreUsuario = authState.usuario?.nombre,
                            onSeguirComprando = {
                                navController.navigate("catalogo_screen")
                            }
                        )
                    }


                    // DETALLE PRODUCTO (sin bottom bar)
                    composable(
                        route = "detalle_producto/{codigoProducto}",
                        arguments = listOf(
                            navArgument("codigoProducto") { type = NavType.StringType }
                        )
                    ) { backStackEntry ->
                        val codigo = backStackEntry.arguments?.getString("codigoProducto") ?: ""
                        DetalleProductoScreen(
                            codigoProducto = codigo
                        )
                    }

                    // PERFIL
                    composable("perfil_screen") {
                        val authState by authViewModel.uiState.collectAsState()

                        PerfilScreen(
                            isLoggedIn = authState.usuario != null,
                            nombreUsuario = authState.usuario?.nombre,
                            usuarioId = authState.usuario?.id,
                            onIrALogin = {
                                navController.navigate("login_screen")
                            },
                            onIrARegistro = {
                                navController.navigate("registro_screen")
                            },
                            onLogout = {
                                authViewModel.logout()
                                navController.navigate("login_screen") {
                                    popUpTo("home_screen") { inclusive = false }
                                }
                            }
                        )
                    }



                }
            }
        }
    }
}
