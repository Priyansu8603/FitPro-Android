package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.repository.ProductRepository
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.ui.featured.FeaturedUiEvent
import com.example.fitpro.ui.featured.FeaturedUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FeaturedViewModel @Inject constructor(
    private val productRepository: ProductRepository,
//    private val cartRepository: CartRepository // optional but realistic
) : ViewModel() {

    private val _state = MutableStateFlow(FeaturedUiState())
    val state: StateFlow<FeaturedUiState> = _state.asStateFlow()

    private val _event = MutableSharedFlow<FeaturedUiEvent>()
    val event = _event.asSharedFlow()

    init {
        loadFeaturedProducts()
    }

    fun loadFeaturedProducts() {
        viewModelScope.launch {
            productRepository.getFeaturedProducts()
                .collect { result ->
                    when (result) {

                        is NetworkResult.Loading -> {
                            _state.value = FeaturedUiState(isLoading = true)
                        }

                        is NetworkResult.Success -> {
                            _state.value = FeaturedUiState(
                                products = result.data
                            )
                        }

                        is NetworkResult.Error -> {
                            _state.value = FeaturedUiState(
                                error = result.message ?: "Failed to load featured products"
                            )
                        }
                    }
                }
        }
    }

    fun onProductClick(productId: String) {
        viewModelScope.launch {
            _event.emit(
                FeaturedUiEvent.NavigateToProduct(productId)
            )
        }
    }

    fun onAddToCartClick(product: ProductListModel) {
        viewModelScope.launch {
//            try {
//                cartRepository.addToCart(product)
//                _event.emit(
//                    FeaturedUiEvent.ShowMessage("Added to cart")
//                )
//            } catch (e: Exception) {
//                _event.emit(
//                    FeaturedUiEvent.ShowMessage("Failed to add to cart")
//                )
//            }
        }
    }

    fun refresh() {
        loadFeaturedProducts()
    }
}