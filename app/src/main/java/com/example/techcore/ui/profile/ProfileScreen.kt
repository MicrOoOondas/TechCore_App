package com.example.techcore.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.techcore.R

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {

    // QUÉ ES: Un estado que controla si la pantalla está en modo de edición.
    // PARA QUÉ SIRVE: Para cambiar entre mostrar la información y permitir editarla.
    var isEditing by remember { mutableStateOf(false) }

    // QUÉ ES: Estados para guardar la información del usuario.
    // PARA QUÉ SIRVE: Almacenan los datos del perfil. Por ahora, usamos datos de ejemplo.
    var name by remember { mutableStateOf("John") }
    var lastName by remember { mutableStateOf("Doe") }
    var email by remember { mutableStateOf("john.doe@example.com") }
    var phone by remember { mutableStateOf("+56912345678") }

    Scaffold(
        topBar = { TopAppBar(title = { Text("Perfil de Usuario") }) }
    ) {
        Column(
            modifier = Modifier
                .padding(it)
                .fillMaxSize()
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // QUÉ ES: La imagen de perfil del usuario.
            // PARA QUÉ SIRVE: Muestra la foto de perfil. Al hacer clic, en el futuro, permitirá cambiarla.
            Image(
                painter = painterResource(id = R.drawable.logo_techcore), // TODO: Usar una imagen de perfil real
                contentDescription = "Foto de perfil",
                modifier = Modifier
                    .size(150.dp)
                    .clip(CircleShape)
                    .clickable { /* TODO: Implementar selección de imagen (cámara/galería) */ }
            )
            Spacer(modifier = Modifier.height(24.dp))

            // --- Campos de Información ---
            ProfileInfoRow("Nombre", name, isEditing) { name = it }
            ProfileInfoRow("Apellido", lastName, isEditing) { lastName = it }
            ProfileInfoRow("Email", email, isEditing) { email = it }
            ProfileInfoRow("Teléfono", phone, isEditing) { phone = it }

            Spacer(modifier = Modifier.height(32.dp))

            Button(
                onClick = { isEditing = !isEditing },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (isEditing) "Guardar Cambios" else "Editar Perfil")
            }
        }
    }
}

// QUÉ ES: Un Composable para mostrar una fila de información del perfil.
// PARA QUÉ SIRVE: Muestra una etiqueta y el valor correspondiente. Se convierte en un campo de texto si está en modo de edición.
@Composable
fun ProfileInfoRow(label: String, value: String, isEditing: Boolean, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)) {
        Text(label, fontWeight = FontWeight.Bold, fontSize = 16.sp)
        if (isEditing) {
            TextField(
                value = value,
                onValueChange = onValueChange,
                modifier = Modifier.fillMaxWidth()
            )
        } else {
            Text(value, fontSize = 18.sp, modifier = Modifier.padding(top = 4.dp))
        }
    }
}