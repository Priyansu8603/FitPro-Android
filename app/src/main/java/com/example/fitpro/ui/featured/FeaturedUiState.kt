package com.example.fitpro.ui.featured

import com.example.fitpro.domain.models.ProductListModel

data class FeaturedUiState(
    val isLoading: Boolean = false,
    val products: List<ProductListModel> = emptyList(),
    val error: String? = null
)