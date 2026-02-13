package com.example.fitpro.ui.featured

sealed interface FeaturedUiEvent {
    data class NavigateToProduct(val productId: String) : FeaturedUiEvent
    data class ShowMessage(val message: String) : FeaturedUiEvent
}