package com.example.fitpro.ui.cart

sealed class CartEvent {

    data class ShowMessage(val message: String) : CartEvent()

    object CartCleared : CartEvent()

    data class NavigateToCheckout(val cartId: String) : CartEvent()

}