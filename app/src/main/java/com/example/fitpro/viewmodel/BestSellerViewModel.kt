package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.repository.ProductRepository
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.ui.BestSellers.BestSellerUiEvent
import com.example.fitpro.ui.BestSellers.BestSellerUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class BestSellerViewModel @Inject constructor(
    private val productRepository: ProductRepository,
//    private val cartRepository: CartRepository // optional but realistic
) : ViewModel() {

    private val _state = MutableStateFlow(BestSellerUiState())
    val state: StateFlow<BestSellerUiState> = _state.asStateFlow()

    private val _event = MutableSharedFlow<BestSellerUiEvent>()
    val event = _event.asSharedFlow()

    init {
        loadBestSellers()
    }

    fun loadBestSellers() {
        viewModelScope.launch {
            productRepository.getBestSellerProducts()
                .collect { result ->
                    when (result) {

                        is NetworkResult.Loading -> {
                            _state.value = BestSellerUiState(isLoading = true)
                        }

                        is NetworkResult.Success -> {
                            _state.value = BestSellerUiState(
                                products = result.data
                            )
                        }

                        is NetworkResult.Error -> {
                            _state.value = BestSellerUiState(
                                error = result.message ?: "Failed to load products"
                            )
                        }
                    }
                }
        }
    }

    fun onProductClick(productId: String) {
        viewModelScope.launch {
            _event.emit(
                BestSellerUiEvent.NavigateToProduct(productId)
            )
        }
    }

    fun onAddToCartClick(product: ProductListModel) {
//        viewModelScope.launch {
//            try {
//                cartRepository.addToCart(product)
//                _event.emit(
//                    BestSellerUiEvent.ShowMessage("Added to cart")
//                )
//            } catch (e: Exception) {
//                _event.emit(
//                    BestSellerUiEvent.ShowMessage("Failed to add to cart")
//                )
//            }
//        }
    }

    fun refresh() {
        loadBestSellers()
    }
}