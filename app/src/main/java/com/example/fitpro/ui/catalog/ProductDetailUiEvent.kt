package com.example.fitpro.ui.catalog

sealed class ProductDetailUiEvent {

    data class ShowMessage(val message: String) : ProductDetailUiEvent()
    object AddedToCart : ProductDetailUiEvent()

    object NavigateToCart : ProductDetailUiEvent()

}