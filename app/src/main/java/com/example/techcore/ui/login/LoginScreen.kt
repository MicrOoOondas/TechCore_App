package com.example.techcore.ui.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.ClickableText
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.techcore.R
import com.example.techcore.data.UserDataStore
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

// QUÉ ES: La pantalla de inicio de sesión de la aplicación.
// PARA QUÉ SIRVE: Para que los usuarios ya registrados puedan acceder a la aplicación.
@Composable
fun LoginScreen(navController: NavController) {

    // QUÉ ES: Variables para manejar el contexto, el guardado de datos y las corutinas.
    // PARA QUÉ SIRVEN: 'context' obtiene el contexto de la app, 'userDataStore' gestiona el guardado de datos y 'scope' permite ejecutar tareas en segundo plano.
    val context = LocalContext.current
    val userDataStore = UserDataStore(context)
    val scope = rememberCoroutineScope()

    // QUÉ ES: Estados que guardan el email y la contraseña que el usuario escribe.
    // PARA QUÉ SIRVEN: Se actualizan a medida que el usuario escribe en los campos de texto.
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    // QUÉ ES: Un estado que guarda un posible mensaje de error.
    // PARA QUÉ SIRVE: Si el email o la contraseña son incorrectos, se guarda un mensaje aquí para mostrarlo en la pantalla.
    var error by remember { mutableStateOf<String?>(null) }

    // QUÉ ES: El contenedor principal de la pantalla.
    // PARA QUÉ SIRVE: Ocupa toda la pantalla y le pone un fondo con un gradiente de colores.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = listOf(Color(0xFF2C3E50), Color(0xFF4A235A))))
    ) {
        // QUÉ ES: Una columna que organiza los elementos verticalmente.
        // PARA QUÉ SIRVE: Contiene todos los elementos de la pantalla (logo, título, campos de texto, etc.) y los centra.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Logo de la aplicación
            Image(painter = painterResource(id = R.drawable.logo_techcore), contentDescription = "Logo")
            Spacer(modifier = Modifier.height(16.dp)) // Espacio vertical
            // Mensaje de bienvenida
            Text("Bienvenido a Techcore", fontSize = 24.sp, color = Color.White)
            Spacer(modifier = Modifier.height(32.dp))

            // --- Campo de texto para el Gmail ---
            OutlinedTextField(
                value = email,
                onValueChange = { email = it; error = null }, // Actualiza el estado y limpia el error al escribir
                label = { Text("Gmail") },
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para la Contraseña ---
            OutlinedTextField(
                value = password,
                onValueChange = { password = it; error = null },
                label = { Text("Contraseña") },
                visualTransformation = PasswordVisualTransformation(), // Oculta la contraseña
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(modifier = Modifier.height(16.dp))

            // QUÉ ES: Un texto que solo se muestra si hay un error.
            // PARA QUÉ SIRVE: Informa al usuario si sus credenciales son incorrectas.
            error?.let {
                Text(text = it, color = Color.Red, fontSize = 12.sp)
                Spacer(modifier = Modifier.height(8.dp))
            }

            // QUÉ ES: El botón para iniciar sesión.
            // PARA QUÉ SIRVE: Al presionarlo, comprueba las credenciales. Si son correctas, navega a la pantalla principal. Si no, muestra un error.
            Button(
                onClick = { 
                    scope.launch { // Ejecuta la comprobación en segundo plano
                        val savedEmail = userDataStore.userEmail.first()
                        val savedPassword = userDataStore.userPassword.first()

                        if (email.isNotBlank() && email == savedEmail && password.isNotBlank() && password == savedPassword) {
                            navController.navigate("home") // Navega a la pantalla principal
                        } else {
                            error = "Correo o contraseña incorrectos" // Guarda el mensaje de error
                        }
                    }
                },
                modifier = Modifier.width(200.dp)
            ) {
                Text("Iniciar Sesión")
            }
            Spacer(modifier = Modifier.height(16.dp))

            // QUÉ ES: Un texto en el que se puede hacer clic.
            // PARA QUÉ SIRVE: Permite al usuario navegar a la pantalla de registro si no tiene una cuenta.
            ClickableText(
                text = buildAnnotatedString {
                    append("¿No tienes cuenta? ")
                    // Le da un color y estilo diferente a la parte del texto que se puede presionar.
                    withStyle(style = SpanStyle(color = MaterialTheme.colorScheme.primary, fontSize = 16.sp)) {
                        append("Crea una aquí!")
                    }
                },
                onClick = { navController.navigate("registration") } // Navega a la pantalla de registro
            )
        }
    }
}

// QUÉ ES: Una función de previsualización.
// PARA QUÉ SIRVE: Le permite a Android Studio mostrar cómo se ve esta pantalla sin necesidad de ejecutar toda la aplicación.
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    LoginScreen(navController = rememberNavController())
}