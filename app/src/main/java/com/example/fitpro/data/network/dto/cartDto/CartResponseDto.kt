package com.example.fitpro.data.network.dto.cartDto


import java.math.BigDecimal

data class CartResponseDto(
    val id: String,
    val customerId: String,
    val pharmacyId: String?,
    val state: CartState,
    val metadata: Map<String, Any>?,
    val deviceId: String?,
    val createdAt: String,
    val updatedAt: String,
    val expiresAt: String?,
    val checkedOutAt: String?,
    val items: List<CartItemResponse>,
    val subtotal: BigDecimal,
    val totalItemCount: Int,
    val uniqueProductCount: Int
)


data class CartItemResponse(
    val id: String,
    val productId: String,
    val productName: String,
    val productMrp: BigDecimal,
    val quantity: Int,
    val prescriptionRequired: Boolean,
    val prescriptionId: String?,
    val scheduleType: String?,
    val metadata: Map<String, Any>?,
    val createdAt: String,
    val updatedAt: String,
    val lineTotal: BigDecimal
)

enum class CartState {
    /**
     * Cart is active and can be modified.
     * This is the default state for new carts.
     */
    ACTIVE,

    /**
     * Cart has been checked out and converted to an order.
     * Terminal state - cart cannot be modified.
     */
    CHECKED_OUT,

    /**
     * Cart has expired after TTL period (7 days).
     * Terminal state - cart cannot be modified.
     * Marked by CartExpiryScheduler.
     */
    EXPIRED,

    /**
     * Cart has been abandoned by customer.
     * Terminal state - used for analytics and marketing campaigns.
     * Can be marked manually or by business logic.
     */
    ABANDONED
}

