package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.repository.CartRepository
import com.example.fitpro.data.repository.ProductRepository
import com.example.fitpro.ui.catalog.ProductDetailUiEvent
import com.example.fitpro.ui.catalog.ProductDetailUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ProductDetailViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val cartRepository:CartRepository
) : ViewModel() {

    private val _state = MutableStateFlow(ProductDetailUiState())
    val state: StateFlow<ProductDetailUiState> = _state.asStateFlow()

    private val _event = MutableSharedFlow<ProductDetailUiEvent>()
    val event: SharedFlow<ProductDetailUiEvent> = _event.asSharedFlow()
    fun loadProduct(productId: String) {
        viewModelScope.launch {
            productRepository.getProductDetailById(productId)
                .collect { result ->

                    when (result) {

                        is NetworkResult.Loading -> {
                            _state.value = ProductDetailUiState(isLoading = true)
                        }

                        is NetworkResult.Success -> {
                            _state.value = ProductDetailUiState(
                                product = result.data
                            )
                        }

                        is NetworkResult.Error -> {
                            _state.value = ProductDetailUiState(
                                error = result.message
                            )
                        }
                    }
                }
        }
    }

    fun addToCart() {

        val product = _state.value.product ?: return

        viewModelScope.launch {

            cartRepository.addToCart(
                productId = product.id,
                quantity = 1,
                unitPrice = product.sellingPrice?.toDouble()?:0.0,
                productName = product.name,
                prescriptionRequired = product.isInStock ?: false,
                prescriptionId = null
            ).collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _state.value = _state.value.copy(isAddingToCart = true)
                    }

                    is NetworkResult.Success -> {

                        _state.value = _state.value.copy(isAddingToCart = false)

                        _event.emit(ProductDetailUiEvent.AddedToCart)

                        _event.emit(
                            ProductDetailUiEvent.ShowMessage("Added to cart successfully")
                        )
                    }

                    is NetworkResult.Error -> {

                        _state.value = _state.value.copy(isAddingToCart = false)

                        _event.emit(
                            ProductDetailUiEvent.ShowMessage(
                                result.message ?: "Failed to add to cart"
                            )
                        )
                    }
                }
            }
        }
    }
}