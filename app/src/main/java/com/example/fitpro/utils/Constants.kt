package com.example.fitpro.utils

object Constants {
    const val BASE_URL = "https://api.aaztratech.com/api/customer/"
    const val TIMEOUT_SECONDS = 30L

    object EventType {
        const val LOGIN = "LOGIN"
        const val ORDER_PLACED = "ORDER_PLACED"
        const val ADD_TO_CART = "ADD_TO_CART"
    }

    object OrderStatus {
        const val PENDING = "pending"
        const val CONFIRMED = "confirmed"
        const val DELIVERED = "delivered"
        const val CANCELLED = "cancelled"
    }

    object DeliveryType {
        const val DELIVERY = "delivery"
        const val PICKUP = "pickup"
    }

    object PrescriptionStatus {
        const val PENDING = "pending"
        const val APPROVED = "approved"
        const val REJECTED = "rejected"
    }
}

