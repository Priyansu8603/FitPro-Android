package com.example.fitpro.viewmodel

import androidx.lifecycle.ViewModel
import com.example.fitpro.data.network.dto.Product
import com.example.fitpro.data.repository.ProductRepository
import com.example.fitpro.utils.Resource
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import javax.inject.Inject

@HiltViewModel
class ProductViewModel @Inject constructor(
    private val productRepository: ProductRepository
) : ViewModel() {

    private val _searchResults = MutableStateFlow<Resource<List<Product>>?>(null)
    val searchResults: StateFlow<Resource<List<Product>>?> = _searchResults.asStateFlow()

    private val _productDetail = MutableStateFlow<Resource<Product>?>(null)
    val productDetail: StateFlow<Resource<Product>?> = _productDetail.asStateFlow()

    private val _recommendedProducts = MutableStateFlow<Resource<List<Product>>?>(null)
    val recommendedProducts: StateFlow<Resource<List<Product>>?> = _recommendedProducts.asStateFlow()

    init {}

//    fun searchProducts(query: String) {
//        viewModelScope.launch {
//            productRepository.searchProducts(query).collect {
//                _searchResults.value = it
//            }
//        }
//    }
//
//    fun getProductDetail(productId: String) {
//        viewModelScope.launch {
//            _productDetail.value = Resource.Loading()
//
//            kotlinx.coroutines.delay(3000)
//
//            _productDetail.value = Resource.Success(
//                Product(
//                    id = productId,
//                    name = "ON Gold Standard Whey Protein (2kg)",
//                    manufacturer = "Optimum Nutrition",
//                    description = "24g protein per serving with BCAAs for muscle recovery.",
//                    price = 5999.0,
//                    mrp = 7499.0,
//                    discount = 20.0,
//                    requiresPrescription = false,
//                    scheduleX = false,
//                    category = "Whey Protein",
//                    imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
//                    inStock = true,
//                    quantity = 100
//                )
//            )
//        }
//    }

//    private fun loadRecommendedProducts() {
//        viewModelScope.launch {
//            productRepository.getRecommendedProducts().collect {
//                _recommendedProducts.value = it
//            }
//        }
//    }
}

