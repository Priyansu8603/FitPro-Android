package com.example.fitpro.data.mapper

import com.example.fitpro.data.network.dto.cartDto.CartItemResponse
import com.example.fitpro.data.network.dto.cartDto.CartResponseDto
import com.example.fitpro.domain.models.CartItemModel
import com.example.fitpro.domain.models.CartModel

fun CartResponseDto.toDomain(): CartModel {
    return CartModel(
        id = id,
        customerId = customerId,
        state = state,
        items = items.map { it.toDomain() },
        subtotal = subtotal.toDouble(),
        totalItemCount = totalItemCount,
        uniqueProductCount = uniqueProductCount
    )
}

fun CartItemResponse.toDomain(): CartItemModel {
    return CartItemModel(
        id = id,
        productId = productId,
        productName = productName,
        productMrp = productMrp.toDouble(),
        quantity = quantity,
        prescriptionRequired = prescriptionRequired,
        lineTotal = lineTotal.toDouble()
    )
}