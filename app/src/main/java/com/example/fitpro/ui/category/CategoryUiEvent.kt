package com.example.fitpro.ui.category

sealed class CategoryUiEvent {

    data class NavigateToProduct(val productId: String) : CategoryUiEvent()

    data class ShowMessage(val message: String) : CategoryUiEvent()
}