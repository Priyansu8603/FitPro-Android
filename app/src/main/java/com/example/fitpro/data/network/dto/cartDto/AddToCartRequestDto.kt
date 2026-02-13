package com.example.fitpro.data.network.dto.cartDto


import java.math.BigDecimal

data class AddToCartRequestDto(
    val productId: String,
    val quantity: Int,
    val prescriptionId: String? = null,
    val unitPrice: BigDecimal,
    val productName: String,
    val prescriptionRequired: Boolean
)