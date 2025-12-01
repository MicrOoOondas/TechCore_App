package com.example.techcore.ui.shoppingcart

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowLeft
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.techcore.R

// QUÉ ES: Una clase de datos para representar un producto en el carrito.
// PARA QUÉ SIRVE: Guarda la información de cada producto, como su nombre, precio, imagen y la cantidad que el usuario quiere comprar.
data class CartProduct(
    val id: Int,
    val name: String,
    val price: Double,
    val imageRes: Int,
    var quantity: Int
)

// QUÉ ES: La pantalla del carrito de compras.
// PARA QUÉ SIRVE: Muestra los productos que el usuario ha añadido al carrito, permite modificar la cantidad de cada uno y muestra el precio total.
@Composable
fun ShoppingCartScreen(navController: Nothing?) {

    // QUÉ ES: Una lista mutable de productos en el carrito.
    // PARA QUÉ SIRVE: Usamos 'remember' y 'mutableStateListOf' para que la pantalla se actualice automáticamente si la lista cambia (por ejemplo, si se cambia la cantidad de un producto).
    // Aquí ponemos unos productos de ejemplo para ver cómo se ve la pantalla.
    val cartProducts = remember {
        mutableStateListOf(
            CartProduct(1, "Laptop Gamer", 1200.0, R.drawable.logo_techcore, 1),
            CartProduct(2, "Teclado Mecánico", 150.0, R.drawable.logo_techcore, 2),
            CartProduct(3, "Mouse RGB", 50.0, R.drawable.logo_techcore, 1)
        )
    }

    // QUÉ ES: Una función que calcula el precio total.
    // PARA QUÉ SIRVE: Suma el precio de todos los productos en el carrito, multiplicado por su cantidad.
    fun calculateTotalPrice(): Double {
        return cartProducts.sumOf { it.price * it.quantity }
    }

    // QUÉ ES: El contenedor principal de la pantalla.
    // PARA QUÉ SIRVE: Organiza los elementos de la pantalla (la lista de productos y el total) en una columna.
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
    ) {
        // Título de la pantalla
        Text("Mi Carrito", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(16.dp))

        // QUÉ ES: Un contenedor para la lista de productos que se puede desplazar.
        // PARA QUÉ SIRVE: Si hay muchos productos, el usuario puede hacer scroll para verlos todos.
        // El 'weight(1f)' hace que ocupe todo el espacio vertical disponible, dejando sitio para el total abajo.
        Column(modifier = Modifier.weight(1f)) {
            // QUÉ ES: Un bucle que recorre la lista de productos.
            // PARA QUÉ SIRVE: Para cada producto en la lista 'cartProducts', crea un 'CartItem' para mostrarlo.
            cartProducts.forEach { product ->
                CartItem(
                    product = product,
                    onQuantityChange = { newQuantity ->
                        // QUÉ ES: Una función que se ejecuta cuando el usuario cambia la cantidad de un producto.
                        // PARA QUÉ SIRVE: Actualiza la cantidad del producto en la lista. Si la cantidad llega a 0, elimina el producto del carrito.
                        if (newQuantity > 0) {
                            val index = cartProducts.indexOf(product)
                            cartProducts[index] = product.copy(quantity = newQuantity)
                        } else {
                            cartProducts.remove(product)
                        }
                    }
                )
                Divider() // Una línea para separar los productos
            }
        }

        Spacer(modifier = Modifier.height(16.dp))

        // --- Resumen del Total ---
        // QUÉ ES: Una sección que muestra el precio total.
        // PARA QUÉ SIRVE: Muestra el resultado de 'calculateTotalPrice()' y un botón para pagar.
        Column(
            modifier = Modifier.fillMaxWidth(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Muestra el precio total formateado a dos decimales.
            Text(
                text = "Total: $%.2f".format(calculateTotalPrice()),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(
                onClick = { /* Lógica para pagar */ },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Proceder al Pago")
            }
        }
    }
}

// QUÉ ES: Un Composable para mostrar un solo item del carrito.
// PARA QUÉ SIRVE: Muestra la imagen, nombre, precio y los controles para cambiar la cantidad de un producto.
@Composable
fun CartItem(
    product: CartProduct,
    onQuantityChange: (Int) -> Unit
) {
    // QUÉ ES: Una fila que organiza los elementos horizontalmente.
    // PARA QUÉ SIRVE: Pone la imagen a la izquierda y la información del producto a la derecha.
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Imagen del producto (usamos un logo de placeholder)
        Image(
            painter = painterResource(id = product.imageRes),
            contentDescription = product.name,
            modifier = Modifier.size(64.dp)
        )
        Spacer(modifier = Modifier.width(16.dp))

        // QUÉ ES: Una columna con el nombre y precio del producto.
        // PARA QUÉ SIRVE: 'weight(1f)' hace que ocupe el espacio sobrante en la fila.
        Column(modifier = Modifier.weight(1f)) {
            Text(product.name, fontWeight = FontWeight.Bold)
            Text("$${product.price}", color = Color.Gray)
        }

        // --- Controles de Cantidad ---
        // QUÉ ES: Una fila con los botones para aumentar, disminuir y ver la cantidad.
        // PARA QUÉ SIRVE: Permite al usuario modificar la cantidad del producto.
        Row(verticalAlignment = Alignment.CenterVertically) {
            // Botón para disminuir la cantidad
            IconButton(onClick = { onQuantityChange(product.quantity - 1) }) {
                Icon(Icons.Default.KeyboardArrowLeft, contentDescription = "Disminuir cantidad")
            }
            // Muestra la cantidad actual
            Text(product.quantity.toString(), modifier = Modifier.padding(horizontal = 8.dp))
            // Botón para aumentar la cantidad
            IconButton(onClick = { onQuantityChange(product.quantity + 1) }) {
                Icon(Icons.Default.KeyboardArrowRight, contentDescription = "Aumentar cantidad")
            }
        }
    }
}


// QUÉ ES: Una función de previsualización.
// PARA QUÉ SIRVE: Permite ver cómo se ve la pantalla del carrito en Android Studio sin ejecutar la app.
@Preview(showBackground = true)
@Composable
fun ShoppingCartScreenPreview() {
    val navController = null
    ShoppingCartScreen(navController)
}
