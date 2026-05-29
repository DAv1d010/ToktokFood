package com.toktok.food.models

data class User(
    val userId: String = "",
    val name: String = "",
    val phoneNumber: String = "",
    val email: String = "",
    val role: String = "customer",
    val isActive: Boolean = true,
    val vehicleType: String = "",
    val rating: Double = 0.0,
    val totalDeliveries: Int = 0
)

data class Order(
    val orderId: String = "",
    val userId: String = "",
    val items: List<OrderItem> = emptyList(),
    val totalAmount: Double = 0.0,
    val status: String = "pending",
    val timestamp: Long = System.currentTimeMillis()
)

data class OrderItem(
    val foodId: String = "",
    val name: String = "",
    val price: Double = 0.0,
    val quantity: Int = 0
)