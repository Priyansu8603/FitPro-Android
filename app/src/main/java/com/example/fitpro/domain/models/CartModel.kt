package com.example.fitpro.domain.models

import com.example.fitpro.data.network.dto.cartDto.CartState

data class CartModel(
    val id: String,
    val customerId: String,
    val state: CartState,
    val items: List<CartItemModel>,
    val subtotal: Double,
    val totalItemCount: Int,
    val uniqueProductCount: Int
)

data class CartItemModel(
    val id: String,
    val productId: String,
    val productName: String,
    val productMrp: Double,
    val quantity: Int,
    val prescriptionRequired: Boolean,
    val lineTotal: Double
)