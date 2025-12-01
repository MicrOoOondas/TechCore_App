package com.example.techcore.ui.profile

import androidx.compose.foundation.Image
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.Button
import androidx.compose.material3.DrawerValue
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.ModalNavigationDrawer
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.rememberDrawerState
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.techcore.R
import com.example.techcore.data.UserDataStore
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavController) {
    val context = LocalContext.current
    val userDataStore = UserDataStore(context)
    val scope = rememberCoroutineScope()
    val drawerState = rememberDrawerState(initialValue = DrawerValue.Closed)

    var isEditing by remember { mutableStateOf(false) }
    var name by remember { mutableStateOf("") }
    var lastName by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var phone by remember { mutableStateOf("") }
    var commune by remember { mutableStateOf("") }
    var houseOrApartment by remember { mutableStateOf("") }
    var street by remember { mutableStateOf("") }

    LaunchedEffect(key1 = true) {
        userDataStore.user.collect { user ->
            name = user.name
            lastName = user.lastName
            email = user.email
            phone = user.phone
            commune = user.commune
            houseOrApartment = user.houseOrApartment
            street = user.street
        }
    }

    ModalNavigationDrawer(
        drawerState = drawerState,
        drawerContent = {
            ModalDrawerSheet {
                Spacer(modifier = Modifier.height(16.dp))
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Home, contentDescription = "Inicio") },
                    label = { Text("Página Principal") },
                    selected = false,
                    onClick = { navController.navigate("home") }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.Person, contentDescription = "Perfil") },
                    label = { Text("Perfil") },
                    selected = true,
                    onClick = { scope.launch { drawerState.close() } }
                )
                NavigationDrawerItem(
                    icon = { Icon(Icons.Default.ShoppingCart, contentDescription = "Carrito") },
                    label = { Text("Carrito") },
                    selected = false,
                    onClick = { navController.navigate("shoppingCart") }
                )
            }
        }
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    title = { Text("Perfil de Usuario") },
                    navigationIcon = {
                        IconButton(onClick = { scope.launch { drawerState.open() } }) {
                            Icon(Icons.Default.Menu, contentDescription = "Menú")
                        }
                    }
                )
            }
        ) {
            Column(
                modifier = Modifier
                    .padding(it)
                    .fillMaxSize()
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                Image(
                    painter = painterResource(id = R.drawable.logo_techcore), // TODO: Usar una imagen de perfil real
                    contentDescription = "Foto de perfil",
                    modifier = Modifier
                        .size(150.dp)
                        .clip(CircleShape)
                        .clickable { /* TODO: Implementar selección de imagen (cámara/galería) */ }
                )
                Spacer(modifier = Modifier.height(24.dp))

                ProfileInfoRow("Nombre", name, isEditing) { name = it }
                ProfileInfoRow("Apellido", lastName, isEditing) { lastName = it }
                ProfileInfoRow("Email", email, isEditing) { email = it }
                ProfileInfoRow("Teléfono", phone, isEditing) { phone = it }
                ProfileInfoRow("Comuna", commune, isEditing) { commune = it }
                ProfileInfoRow("Casa/Depto", houseOrApartment, isEditing) { houseOrApartment = it }
                ProfileInfoRow("Calle", street, isEditing) { street = it }

                Spacer(modifier = Modifier.height(32.dp))

                Button(
                    onClick = {
                        if (isEditing) {
                            scope.launch {
                                userDataStore.saveUser(
                                    name = name,
                                    lastName = lastName,
                                    email = email,
                                    password = "", // La contraseña no se edita aquí por seguridad
                                    phone = phone,
                                    commune = commune,
                                    houseOrApartment = houseOrApartment,
                                    street = street
                                )
                            }
                        }
                        isEditing = !isEditing
                    },
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isEditing) "Guardar Cambios" else "Editar Perfil")
                }
            }
        }
    }
}

@Composable
fun ProfileInfoRow(label: String, value: String, isEditing: Boolean, onValueChange: (String) -> Unit) {
    Column(modifier = Modifier
        .fillMaxWidth()
        .padding(vertical = 8.dp)) {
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
