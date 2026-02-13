package com.example.fitpro.ui.BestSellers

import com.example.fitpro.domain.models.ProductListModel


data class BestSellerUiState(
    val isLoading: Boolean = false,
    val products: List<ProductListModel> = emptyList(),
    val error: String? = null
)