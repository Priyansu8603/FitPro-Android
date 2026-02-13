package com.example.fitpro.ui.catalog

import com.example.fitpro.domain.models.ProductDetailModel

data class ProductDetailUiState(
    val isLoading: Boolean = false,
    val product: ProductDetailModel? = null,
    val error: String? = null,
    val isAddingToCart: Boolean = false,
)