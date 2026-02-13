package com.example.fitpro.data.network.dto.cartDto

import com.example.fitpro.data.network.dto.Flavor
import com.example.fitpro.data.network.dto.Size
import com.example.fitpro.data.network.dto.Supplement
import java.math.BigDecimal

data class CartItemDto(
    val product: Supplement,
    val quantity: Int,
    val selectedFlavorId: String? = null,
    val selectedSizeId: String? = null
) {
    val totalPrice: BigDecimal
        get() = product.currentPrice * BigDecimal(quantity)

    val selectedFlavor: Flavor?
        get() = selectedFlavorId?.let { id -> product.flavors.find { it.id == id } }

    val selectedSize: Size?
        get() = selectedSizeId?.let { id -> product.sizes.find { it.id == id } }
}