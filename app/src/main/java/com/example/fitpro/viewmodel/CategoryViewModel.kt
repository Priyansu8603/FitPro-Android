package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.repository.CategoryRepository
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.ui.category.CategoryUiEvent
import com.example.fitpro.ui.category.CategoryUiState
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharedFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class CategoryViewModel @Inject constructor(
    private val repository: CategoryRepository
) : ViewModel() {

    private val _state = MutableStateFlow(CategoryUiState())
    val state: StateFlow<CategoryUiState> = _state

    private val _event = MutableSharedFlow<CategoryUiEvent>()
    val event: SharedFlow<CategoryUiEvent> = _event

    fun loadCategoryProducts(categoryId: String) {
        viewModelScope.launch {
            repository.getCategoriesBySlug(categoryId)
                .collect { result ->

                    when (result) {

                        is NetworkResult.Loading -> {
                            _state.value = _state.value.copy(
                                isLoading = true
                            )
                        }

                        is NetworkResult.Success -> {
//                            _state.value = _state.value.copy(
//                                isLoading = false,
//                                products = result.data,
//                                categoryName = result.categoryName
//                            )
                        }

                        is NetworkResult.Error -> {
                            _state.value = _state.value.copy(
                                isLoading = false,
                                error = result.message
                            )

                            _event.emit(
                                CategoryUiEvent.ShowMessage(
                                    result.message ?: "Something went wrong"
                                )
                            )
                        }
                    }
                }
        }
    }

    fun onProductClick(productId: String) {
        viewModelScope.launch {
            _event.emit(CategoryUiEvent.NavigateToProduct(productId))
        }
    }

    fun onAddToCartClick(product: ProductListModel) {
        // Optional: add cart logic
    }
}