package com.example.techcore

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.techcore.ui.detail.ProductDetailScreen
import com.example.techcore.ui.home.HomeScreen
import com.example.techcore.ui.login.LoginScreen
import com.example.techcore.ui.profile.ProfileScreen
import com.example.techcore.ui.registration.RegistrationScreen
import com.example.techcore.ui.shoppingcart.ShoppingCartScreen
import com.example.techcore.viewmodel.HomeViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TechcoreApp()
        }
    }
}

// QUÉ ES: El componente principal que define la navegación de la aplicación.
// PARA QUÉ SIRVE: Contiene el NavHost, que gestiona todas las pantallas y las transiciones entre ellas.
@Composable
fun TechcoreApp() {
    // QUÉ ES: El controlador de navegación.
    // PARA QUÉ SIRVE: Se encarga de gestionar la pila de navegación, permitiendo ir hacia adelante y hacia atrás entre las pantallas.
    val navController = rememberNavController()
    val homeViewModel: HomeViewModel = viewModel()

    // QUÉ ES: El anfitrión de navegación que contiene todas las rutas (pantallas) de la app.
    // PARA QUÉ SIRVE: Define qué pantalla se muestra para cada ruta y gestiona los argumentos que se pasan entre ellas.
    NavHost(navController = navController, startDestination = "login") {
        // Ruta para la pantalla de inicio de sesión
        composable("login") {
            LoginScreen(navController)
        }
        // Ruta para la pantalla de registro
        composable("registration") {
            RegistrationScreen(navController)
        }
        // Ruta para la pantalla principal
        composable("home") {
            HomeScreen(navController, homeViewModel)
        }
        // Ruta para la pantalla de detalle de producto. Espera un 'productId' como argumento.
        composable(
            route = "productDetail/{productId}", 
            arguments = listOf(navArgument("productId") { type = NavType.IntType })
        ) {
            val productId = it.arguments?.getInt("productId") ?: 0
            ProductDetailScreen(navController = navController, productId = productId, homeViewModel = homeViewModel)
        }
        // Ruta para la pantalla del carrito de compras
        composable(route ="shoppingCart") {
            ShoppingCartScreen(
                navController = navController,
                viewModel = homeViewModel
            )
        }
        // Ruta para la pantalla de perfil
        composable("profile") {
            ProfileScreen(navController)
        }
    }
}
