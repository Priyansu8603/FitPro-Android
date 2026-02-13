package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.repository.CartRepository
import com.example.fitpro.ui.cart.CartEvent
import com.example.fitpro.ui.cart.CartUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CartViewModel @Inject constructor(
    private val cartRepository: CartRepository
) : ViewModel() {

    // ---------------- STATE ----------------

    private val _uiState = MutableStateFlow(CartUiState())
    val uiState: StateFlow<CartUiState> = _uiState

    // ---------------- EVENTS ----------------

    private val _event = MutableSharedFlow<CartEvent>()
    val event: SharedFlow<CartEvent> = _event

    init {
        refreshCart()
    }

    // ---------------- REFRESH ----------------

    fun refreshCart() {
        viewModelScope.launch {
            cartRepository.refreshCart().collect { result ->
                when (result) {

                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = true,
                            error = null
                        )
                    }

                    is NetworkResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            cart = result.data,
                            error = null
                        )
                    }

                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = result.message
                        )

                        _event.emit(
                            CartEvent.ShowMessage(result.message ?: "Something went wrong")
                        )
                    }
                }
            }
        }
    }

    // ---------------- REMOVE ITEM ----------------

    fun removeItem(cartItemId: String) {
        viewModelScope.launch {
            cartRepository.removeCartItem(cartItemId).collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }

                    is NetworkResult.Success -> {
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            cart = result.data
                        )
                    }

                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        _event.emit(
                            CartEvent.ShowMessage(result.message ?: "Failed to remove item")
                        )
                    }
                }
            }
        }
    }

    // ---------------- UPDATE QUANTITY ----------------

    fun updateQuantity(cartItemId: String, quantity: Int) {
        viewModelScope.launch {
            cartRepository.updateCartItem(cartItemId, quantity)
                .collect { result ->

                    when (result) {

                        is NetworkResult.Success -> {
                            _uiState.value = _uiState.value.copy(
                                cart = result.data
                            )
                        }

                        is NetworkResult.Error -> {
                            _event.emit(
                                CartEvent.ShowMessage(result.message ?: "Failed to update quantity")
                            )
                        }

                        else -> Unit
                    }
                }
        }
    }

    // ---------------- CLEAR CART ----------------

    fun clearCart() {
        viewModelScope.launch {
            cartRepository.clearCart().collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _uiState.value = _uiState.value.copy(isLoading = true)
                    }

                    is NetworkResult.Success -> {
                        _uiState.value = CartUiState() // Reset state
                        _event.emit(CartEvent.CartCleared)
                    }

                    is NetworkResult.Error -> {
                        _uiState.value = _uiState.value.copy(isLoading = false)
                        _event.emit(
                            CartEvent.ShowMessage(result.message ?: "Failed to clear cart")
                        )
                    }
                }
            }
        }
    }

    // ---------------- CHECKOUT ----------------

    fun proceedToCheckout() {
        val cart = _uiState.value.cart ?: return

        viewModelScope.launch {
            _event.emit(CartEvent.NavigateToCheckout(cart.id))
        }
    }
}