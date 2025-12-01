package com.example.techcore.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.techcore.R
import com.example.techcore.ui.home.Product
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

// QUÉ ES: Una clase de datos que representa un item dentro del carrito de compras.
// PARA QUÉ SIRVE: Almacena el producto y la cantidad que el usuario desea comprar.
data class CartItem(val product: Product, val quantity: Int)

class HomeViewModel : ViewModel() {

    val products = listOf(
        Product(1, "SSD Ultrarrápido", "Disco de estado sólido de 1TB para un rendimiento extremo.", 120.00, R.drawable.ssd),
        Product(2, "Monitor Curvo Gamer", "Monitor de 27 pulgadas, 144Hz, para una inmersión total.", 350.50, R.drawable.monitor),
        Product(3, "Audífonos Inalámbricos", "Sonido de alta fidelidad y cancelación de ruido.", 99.99, R.drawable.audifonos)
    )

    // QUÉ ES: Un flujo de datos que contiene el estado actual del carrito de compras.
    // PARA QUÉ SIRVE: Mantiene la lista de productos en el carrito. Al ser un StateFlow, la UI se recompone automáticamente cuando el carrito cambia.
    private val _cart = MutableStateFlow<List<CartItem>>(emptyList())
    val cart: StateFlow<List<CartItem>> = _cart.asStateFlow()

    private val _toastMessage = MutableSharedFlow<String>()
    val toastMessage = _toastMessage.asSharedFlow()

    // QUÉ ES: Un flujo de datos que calcula el precio total del carrito.
    // PARA QUÉ SIRVE: Se actualiza automáticamente cada vez que el carrito cambia, sumando el precio de todos los productos por su cantidad.
    val totalCost: StateFlow<Double> = cart.map { cartItems ->
        cartItems.sumOf { it.product.price * it.quantity }
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = 0.0
    )

    // QUÉ ES: Una función para añadir un producto al carrito.
    // PARA QUÉ SIRVE: Si el producto ya está en el carrito, aumenta su cantidad. Si no, lo añade como un nuevo item.
    fun addToCart(product: Product) {
        val existingItem = _cart.value.find { it.product.id == product.id }

        if (existingItem != null) {
            _cart.value = _cart.value.map {
                if (it.product.id == product.id) {
                    it.copy(quantity = it.quantity + 1)
                } else {
                    it
                }
            }
        } else {
            _cart.value = _cart.value + CartItem(product, 1)
        }
        viewModelScope.launch {
            _toastMessage.emit("${product.name} agregado al carrito")
        }
    }

    // QUÉ ES: Una función para eliminar completamente un producto del carrito.
    // PARA QUÉ SIRVE: Elimina un item del carrito, sin importar su cantidad.
    fun removeFromCart(productId: Int) {
        _cart.value = _cart.value.filterNot { it.product.id == productId }
    }

    // QUÉ ES: Una función para aumentar la cantidad de un producto en el carrito.
    // PARA QUÉ SIRVE: Suma 1 a la cantidad del producto especificado.
    fun increaseQuantity(productId: Int) {
        _cart.value = _cart.value.map { cartItem ->
            if (cartItem.product.id == productId) {
                cartItem.copy(quantity = cartItem.quantity + 1)
            } else {
                cartItem
            }
        }
    }

    // QUÉ ES: Una función para disminuir la cantidad de un producto en el carrito.
    // PARA QUÉ SIRVE: Resta 1 a la cantidad. Si la cantidad llega a 0, elimina el producto del carrito.
    fun decreaseQuantity(productId: Int) {
        val itemToDecrease = _cart.value.find { it.product.id == productId }

        if (itemToDecrease != null) {
            if (itemToDecrease.quantity > 1) {
                _cart.value = _cart.value.map {
                    if (it.product.id == productId) {
                        it.copy(quantity = it.quantity - 1)
                    } else {
                        it
                    }
                }
            } else {
                removeFromCart(productId)
            }
        }
    }

    // QUÉ ES: Una función para vaciar completamente el carrito.
    // PARA QUÉ SIRVE: Se usa después de una compra exitosa para limpiar el carrito.
    fun clearCart() {
        _cart.value = emptyList()
    }
}