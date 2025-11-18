package com.example.ship__smile

object CartManager {
    data class CartItem(
        val name: String,
        val desc: String,
        val price: Int,
        val image: Int,
        var quantity: Int = 1
    )

    private val cartItems = mutableListOf<CartItem>()

    fun addItem(item: CartItem) {
        // If already in cart → increase qty
        val existing = cartItems.find { it.name == item.name }
        if (existing != null) {
            existing.quantity += item.quantity
        } else {
            cartItems.add(item)
        }
    }

    fun updateQuantity(name: String, qty: Int) {
        cartItems.find { it.name == name }?.apply {
            quantity = qty
        }
    }

    fun removeItem(name: String) {
        cartItems.removeAll { it.name == name }
    }

    fun getItems(): List<CartItem> = cartItems

    fun getTotalPrice(): Int {
        return cartItems.sumOf { it.price * it.quantity }
    }

    fun clearCart() {
        cartItems.clear()
    }
}
