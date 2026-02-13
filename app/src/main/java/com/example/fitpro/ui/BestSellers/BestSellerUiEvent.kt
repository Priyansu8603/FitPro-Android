package com.example.fitpro.ui.BestSellers

sealed interface BestSellerUiEvent {
    data class NavigateToProduct(val productId: String) : BestSellerUiEvent
    data class ShowMessage(val message: String) : BestSellerUiEvent
}