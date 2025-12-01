package com.example.techcore.ui.registration

import android.util.Patterns
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import androidx.navigation.compose.rememberNavController
import com.example.techcore.data.UserDataStore
import kotlinx.coroutines.launch

// QUÉ ES: Una lista de comunas de Chile.
// PARA QUÉ SIRVE: Para mostrar las opciones en el menú desplegable de la comuna.
val comunasChile = listOf(
    "Arica", "Iquique", "Antofagasta", "La Serena", "Valparaíso", "Santiago", 
    "Rancagua", "Talca", "Concepción", "Temuco", "Valdivia", "Puerto Montt",
    "Providencia", "Las Condes", "Vitacura", "Lo Barnechea", "Ñuñoa", "Macul",
    "La Florida", "Puente Alto", "Maipú", "Viña del Mar"
)

// QUÉ ES: La pantalla de registro de la aplicación.
// PARA QUÉ SIRVE: Para que los nuevos usuarios puedan crear una cuenta.
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RegistrationScreen(navController: NavController) {

    // QUÉ ES: Variables para manejar el contexto, el guardado de datos y las corutinas.
    // PARA QUÉ SIRVEN: 'context' obtiene el contexto de la app, 'userDataStore' gestiona el guardado de datos y 'scope' permite ejecutar tareas en segundo plano.
    val context = LocalContext.current
    val userDataStore = UserDataStore(context)
    val scope = rememberCoroutineScope()

    // QUÉ ES: Estados que guardan la información que el usuario escribe en el formulario.
    // PARA QUÉ SIRVEN: Cada 'var' guarda el texto de un campo (nombre, email, etc.) y se actualiza cuando el usuario escribe.
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var confirmPassword by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var commune by remember { mutableStateOf("") }
    var houseOrApartment by remember { mutableStateOf("") }
    var street by remember { mutableStateOf("") }

    // QUÉ ES: Estados que guardan los mensajes de error para cada campo del formulario.
    // PARA QUÉ SIRVEN: Si un campo no es válido, se guarda un mensaje de error aquí para mostrarlo en la pantalla.
    var nameError by remember { mutableStateOf<String?>(null) }
    var lastNameError by remember { mutableStateOf<String?>(null) }
    var emailError by remember { mutableStateOf<String?>(null) }
    var passwordError by remember { mutableStateOf<String?>(null) }
    var confirmPasswordError by remember { mutableStateOf<String?>(null) }
    var phoneError by remember { mutableStateOf<String?>(null) }
    var communeError by remember { mutableStateOf<String?>(null) }
    var houseOrApartmentError by remember { mutableStateOf<String?>(null) }
    var streetError by remember { mutableStateOf<String?>(null) }

    // QUÉ ES: Un estado que controla si el menú de comunas está abierto o cerrado.
    // PARA QUÉ SIRVE: Para mostrar u ocultar la lista de comunas cuando el usuario hace clic.
    var isCommuneDropdownExpanded by remember { mutableStateOf(false) }

    // QUÉ ES: Una función que comprueba si los datos del formulario son correctos.
    // PARA QUÉ SIRVE: Verifica cada campo (que no esté vacío, que el email sea válido, etc.). Si algo está mal, guarda el mensaje de error correspondiente.
    fun validate(): Boolean {
        nameError = if (name.isBlank()) "El nombre es obligatorio" else null
        lastNameError = if (lastName.isBlank()) "El apellido es obligatorio" else null
        emailError = if (email.isBlank()) "El email es obligatorio" else if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) "El formato del correo no es válido" else null
        passwordError = if (password.isBlank()) "La contraseña es obligatoria" else null
        confirmPasswordError = if (confirmPassword.isBlank()) "Confirme la contraseña" else if (password != confirmPassword) "Las contraseñas no coinciden" else null
        phoneError = if (phone.isBlank()) "El teléfono es obligatorio" else if (!phone.matches(Regex("^\\+569\\d{8}$"))) "Formato: +569XXXXXXXX" else null
        communeError = if (commune.isBlank()) "La comuna es obligatoria" else null
        houseOrApartmentError = if (houseOrApartment.isBlank()) "La casa o departamento es obligatorio" else null
        streetError = if (street.isBlank()) "La calle es obligatoria" else null

        // Devuelve 'true' solo si no hay ningún error.
        return nameError == null && lastNameError == null && emailError == null && passwordError == null && confirmPasswordError == null && phoneError == null && communeError == null && houseOrApartmentError == null && streetError == null
    }

    // QUÉ ES: El contenedor principal de la pantalla.
    // PARA QUÉ SIRVE: Ocupa toda la pantalla y le pone un fondo con un gradiente de colores.
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Brush.verticalGradient(colors = listOf(Color(0xFF2C3E50), Color(0xFF4A235A))))
    ) {
        // QUÉ ES: Una columna que organiza los elementos verticalmente.
        // PARA QUÉ SIRVE: Contiene todos los elementos de la pantalla (título, campos de texto, botón) y permite hacer scroll si no caben en la pantalla.
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Título de la pantalla
            Text("Crea tu Cuenta", fontSize = 24.sp, color = Color.White)
            Spacer(modifier = Modifier.height(24.dp)) // Espacio vertical

            // --- Campo de texto para el Nombre ---
            OutlinedTextField(value = name, onValueChange = { name = it; nameError = null }, label = { Text("Nombre") }, modifier = Modifier.fillMaxWidth(), isError = nameError != null)
            nameError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) } // Muestra el error si existe
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para el Apellido ---
            OutlinedTextField(value = lastName, onValueChange = { lastName = it; lastNameError = null }, label = { Text("Apellido") }, modifier = Modifier.fillMaxWidth(), isError = lastNameError != null)
            lastNameError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para el Gmail ---
            OutlinedTextField(value = email, onValueChange = { email = it; emailError = null }, label = { Text("Gmail") }, modifier = Modifier.fillMaxWidth(), isError = emailError != null)
            emailError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))
            
            // --- Campo de texto para el Teléfono ---
            OutlinedTextField(value = phone, onValueChange = { phone = it; phoneError = null }, label = { Text("Número de Teléfono (+569...)") }, modifier = Modifier.fillMaxWidth(), isError = phoneError != null)
            phoneError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para la Contraseña ---
            OutlinedTextField(value = password, onValueChange = { password = it; passwordError = null }, label = { Text("Contraseña") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), isError = passwordError != null)
            passwordError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para confirmar la Contraseña ---
            OutlinedTextField(value = confirmPassword, onValueChange = { confirmPassword = it; confirmPasswordError = null }, label = { Text("Confirmar Contraseña") }, visualTransformation = PasswordVisualTransformation(), modifier = Modifier.fillMaxWidth(), isError = confirmPasswordError != null)
            confirmPasswordError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))
            
            // QUÉ ES: Un menú desplegable para seleccionar la comuna.
            // PARA QUÉ SIRVE: Permite al usuario elegir una comuna de una lista predefinida, evitando errores de escritura.
            ExposedDropdownMenuBox(
                expanded = isCommuneDropdownExpanded,
                onExpandedChange = { isCommuneDropdownExpanded = !isCommuneDropdownExpanded }
            ) {
                TextField(
                    value = commune,
                    onValueChange = {},
                    readOnly = true,
                    label = { Text("Comuna") },
                    trailingIcon = {
                        ExposedDropdownMenuDefaults.TrailingIcon(expanded = isCommuneDropdownExpanded)
                    },
                    modifier = Modifier.menuAnchor().fillMaxWidth(),
                    isError = communeError != null
                )
                ExposedDropdownMenu(
                    expanded = isCommuneDropdownExpanded,
                    onDismissRequest = { isCommuneDropdownExpanded = false }
                ) {
                    comunasChile.forEach { selectedCommune ->
                        DropdownMenuItem(
                            text = { Text(selectedCommune) },
                            onClick = {
                                commune = selectedCommune // Guarda la comuna seleccionada
                                isCommuneDropdownExpanded = false // Cierra el menú
                                communeError = null // Limpia el error
                            }
                        )
                    }
                }
            }
            communeError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))
            
            // --- Campo de texto para Casa o Departamento ---
            OutlinedTextField(value = houseOrApartment, onValueChange = { houseOrApartment = it; houseOrApartmentError = null }, label = { Text("Casa o Departamento") }, modifier = Modifier.fillMaxWidth(), isError = houseOrApartmentError != null)
            houseOrApartmentError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(8.dp))

            // --- Campo de texto para la Calle ---
            OutlinedTextField(value = street, onValueChange = { street = it; streetError = null }, label = { Text("Calle") }, modifier = Modifier.fillMaxWidth(), isError = streetError != null)
            streetError?.let { Text(text = it, color = Color.Red, fontSize = 12.sp) }
            Spacer(modifier = Modifier.height(24.dp))

            // QUÉ ES: El botón para finalizar el registro.
            // PARA QUÉ SIRVE: Cuando se presiona, primero valida los datos. Si son correctos, guarda la información del usuario y lo lleva a la pantalla de inicio de sesión.
            Button(
                onClick = {
                    if (validate()) { // Solo procede si la validación es exitosa
                        scope.launch { // Ejecuta el guardado en segundo plano
                            userDataStore.saveUser(name, lastName, email, password, phone, commune, houseOrApartment, street)
                            navController.navigate("login") // Navega a la pantalla de login
                        }
                    }
                },
                modifier = Modifier.width(200.dp)
            ) {
                Text("Registrarse")
            }
        }
    }
}

// QUÉ ES: Una función de previsualización.
// PARA QUÉ SIRVE: Le permite a Android Studio mostrar cómo se ve esta pantalla sin necesidad de ejecutar toda la aplicación.
@Preview(showBackground = true)
@Composable
fun RegistrationScreenPreview() {
    RegistrationScreen(navController = rememberNavController())
}