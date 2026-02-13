package com.example.fitpro.ui.cart

import com.example.fitpro.domain.models.CartModel

data class CartUiState(
    val isLoading: Boolean = true,
    val cart: CartModel? = null,
    val error: String? = null
)