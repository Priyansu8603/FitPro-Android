package com.example.fitpro.ui.category

import com.example.fitpro.domain.models.ProductListModel

data class CategoryUiState(
    val isLoading: Boolean = true,
    val products: List<ProductListModel> = emptyList(),
    val categoryName: String? = null,
    val error: String? = null
)