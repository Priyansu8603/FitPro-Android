package com.example.fitpro.ui.home

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.fitpro.data.network.NetworkResult
import com.example.fitpro.data.network.dto.Product
import com.example.fitpro.data.repository.BannerRepository
import com.example.fitpro.data.repository.CategoryRepository
import com.example.fitpro.data.repository.HealthGoalRepository
import com.example.fitpro.data.repository.ProductRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableSharedFlow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asSharedFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val productRepository: ProductRepository,
    private val healthGoalRepository: HealthGoalRepository,
    private val bannerRepository: BannerRepository,
    private val categoryRepository: CategoryRepository,
) : ViewModel() {

    private val _state = MutableStateFlow(HomeState())
    val state: StateFlow<HomeState> = _state.asStateFlow()

    private val _homeUiEvent = MutableSharedFlow<HomeUiEvent>()
    val homeUiEvent = _homeUiEvent.asSharedFlow()

    init {
        loadHome()
    }

    fun loadHome() {
        loadBanners()
        loadHealthGoals()
        loadBestSellers()
        loadFeatured()
    }


    // ====================================================
    // Pull To Refresh
    // ====================================================
    fun refresh() {
        viewModelScope.launch {
            _state.update { it.copy(isRefreshing = true) }

            loadHome()

            _state.update { it.copy(isRefreshing = false) }
        }
    }


    // ====================================================
    // BANNERS
    // ====================================================
    private fun loadBanners() {
        viewModelScope.launch {
            bannerRepository.getBanners().collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _state.update {
                            it.copy(
                                banners = it.banners.copy(
                                    isLoading = true,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Success -> {
                        Log.d("DataApi", "loadBanners: ${result.data}")
                        _state.update {
                            it.copy(
                                banners = UiSectionState(
                                    data = result.data,
                                    isLoading = false,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Error -> {
                        _state.update {
                            it.copy(
                                banners = it.banners.copy(
                                    isLoading = false,
                                    error = result.message
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    // ====================================================
    // HEALTH GOALS
    // ====================================================
    private fun loadHealthGoals() {
        viewModelScope.launch {
            healthGoalRepository.getHealthGoals().collect { result ->

                when (result) {

                    NetworkResult.Loading -> {
                        _state.update {
                            it.copy(
                                healthGoals = it.healthGoals.copy(
                                    isLoading = true,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Success -> {
                        _state.update {
                            Log.d("DataApi", "loadHealthGoals: ${result.data}")
                            it.copy(
                                healthGoals = it.healthGoals.copy(
                                    data = result.data.toUiModelList().take(4),
                                    isLoading = false,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Error -> {
                        _state.update {
                            it.copy(
                                healthGoals = it.healthGoals.copy(
                                    isLoading = false,
                                    error = result.message
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    // ====================================================
    // BEST SELLERS
    // ====================================================
    private fun loadBestSellers() {
        viewModelScope.launch {
            productRepository.getBestSellerProducts().collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _state.update {
                            it.copy(
                                bestSellers = it.bestSellers.copy(
                                    isLoading = true,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Success -> {
                        Log.d("DataApi", "LoadBestSeller: ${result.data}")
                        _state.update {
                            it.copy(
                                bestSellers = UiSectionState(
                                    data = result.data,
                                    isLoading = false
                                )
                            )
                        }
                    }

                    is NetworkResult.Error -> {
                        _state.update {
                            it.copy(
                                bestSellers = it.bestSellers.copy(
                                    isLoading = false,
                                    error = result.message
                                )
                            )
                        }
                    }
                }
            }
        }
    }

    // ====================================================
    // FEATURED
    // ====================================================
    private fun loadFeatured() {
        viewModelScope.launch {
            productRepository.getFeaturedProducts().collect { result ->

                when (result) {

                    is NetworkResult.Loading -> {
                        _state.update {
                            it.copy(
                                featured = it.featured.copy(
                                    isLoading = true,
                                    error = null
                                )
                            )
                        }
                    }

                    is NetworkResult.Success -> {
                        Log.d("DataApi", "loadFeatured: ${result.data}")
                        _state.update {
                            it.copy(
                                featured = UiSectionState(
                                    data = result.data,
                                    isLoading = false
                                )
                            )
                        }
                    }

                    is NetworkResult.Error -> {
                        _state.update {
                            it.copy(
                                featured = it.featured.copy(
                                    isLoading = false,
                                    error = result.message
                                )
                            )
                        }
                    }
                }
            }
        }
    }

//    private fun loadCategory() {
//        viewModelScope.launch {
//            categoryRepository.getAllCategories().collect { result ->
//                when (result) {
//                    is NetworkResult.Loading -> {
//                        _state.update {
//                            it.copy(
//                                categories = it.categories.copy(
//                                    isLoading = true,
//                                    error = null
//                                )
//                            )
//                        }
//                    }
//
//                    is NetworkResult.Success -> {
//                        Log.d("DataApi", "loadCategory: ${result.data}")
//                        _state.update {
//                            it.copy(
//                                categories = UiSectionState(
//                                    data = result.data.,
//                                    isLoading = false
//                                )
//                            )
//                        }
//                    }
//
//                    is NetworkResult.Error -> {
//                        _state.update {
//                            it.copy(
//                                categories = it.categories.copy(
//                                    isLoading = false,
//                                    error = result.message
//                                )
//                            )
//                        }
//                    }
//                }
//            }
//        }
//    }


    // ====================================================
    // UI EVENTS
    // ====================================================
    fun onSeeAllClick(type: SeeAllType) {
        viewModelScope.launch {
            _homeUiEvent.emit(HomeUiEvent.NavigateToSeeAll(type))
        }
    }

    fun onCategoryClick(categoryId: String) {
        viewModelScope.launch{
            _homeUiEvent.emit(HomeUiEvent.NavigateToCategory(categoryId))
        }
    }

    fun onProductClick(productId: String) {
        viewModelScope.launch {
            _homeUiEvent.emit(HomeUiEvent.NavigateToProductDetails(productId))
        }
    }
}

private fun sampleFeatured() = listOf(
    Product(
        id = "d1000001-0001-4000-8000-000000000001",
        name = "ON Gold Standard 100% Whey - Double Rich Chocolate (2kg)",
        manufacturer = "Optimum Nutrition",
        description = "24g protein per serving with 5.5g BCAAs.",
        price = 5999.0,
        mrp = 7499.0,
        discount = 20.0,
        requiresPrescription = false,
        scheduleX = false,
        category = "Whey Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 100
    ),

    Product(
        id = "d1000001-0003-4000-8000-000000000003",
        name = "ON Gold Standard 100% Whey - Double Rich Chocolate (1kg)",
        manufacturer = "Optimum Nutrition",
        description = "24g protein per serving.",
        price = 3299.0,
        mrp = 3999.0,
        discount = 17.5,
        requiresPrescription = false,
        scheduleX = false,
        category = "Whey Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 150
    ),

    Product(
        id = "d1000001-0005-4000-8000-000000000005",
        name = "ON Gold Standard 100% Isolate - Chocolate Bliss",
        manufacturer = "Optimum Nutrition",
        description = "25g protein per serving. Low lactose, low fat.",
        price = 7999.0,
        mrp = 9499.0,
        discount = 15.8,
        requiresPrescription = false,
        scheduleX = false,
        category = "Whey Isolate",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 60
    ),

    Product(
        id = "d1000001-0007-4000-8000-000000000007",
        name = "ON Gold Standard 100% Casein - Chocolate Supreme",
        manufacturer = "Optimum Nutrition",
        description = "Slow-digesting casein protein for overnight recovery.",
        price = 3699.0,
        mrp = 4499.0,
        discount = 17.8,
        requiresPrescription = false,
        scheduleX = false,
        category = "Casein Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 50
    ),

    Product(
        id = "d1000001-0008-4000-8000-000000000008",
        name = "ON Serious Mass - Chocolate",
        manufacturer = "Optimum Nutrition",
        description = "50g protein and 1250 calories per serving.",
        price = 3999.0,
        mrp = 4999.0,
        discount = 20.0,
        requiresPrescription = false,
        scheduleX = false,
        category = "Mass Gainer",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 70
    ),

    Product(
        id = "d1000001-0010-4000-8000-000000000010",
        name = "NOW Sports Pea Protein - Unflavored",
        manufacturer = "NOW Sports",
        description = "24g plant protein per serving. Vegan.",
        price = 1999.0,
        mrp = 2499.0,
        discount = 20.0,
        requiresPrescription = false,
        scheduleX = false,
        category = "Plant Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 90
    ),

    Product(
        id = "d1000001-0015-4000-8000-000000000015",
        name = "Carbamide Forte Raw Whey Protein - Unflavored",
        manufacturer = "Carbamide Forte",
        description = "24g protein per serving. Best value raw whey.",
        price = 1199.0,
        mrp = 1599.0,
        discount = 25.0,
        requiresPrescription = false,
        scheduleX = false,
        category = "Whey Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 200
    ),

    Product(
        id = "d1000001-0021-4000-8000-000000000021",
        name = "Carbamide Forte Mass Gainer XXL - Chocolate",
        manufacturer = "Carbamide Forte",
        description = "60g protein and 1000 calories per serving.",
        price = 1899.0,
        mrp = 2499.0,
        discount = 24.0,
        requiresPrescription = false,
        scheduleX = false,
        category = "Mass Gainer",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 90
    ),

    Product(
        id = "d1000001-0023-4000-8000-000000000023",
        name = "Tata 1mg Whey Protein - Chocolate",
        manufacturer = "Tata 1mg",
        description = "24g protein per serving from Tata.",
        price = 1399.0,
        mrp = 1799.0,
        discount = 22.2,
        requiresPrescription = false,
        scheduleX = false,
        category = "Whey Protein",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 100
    )
)


private fun samplePopular() = listOf(
    Product(
        id = "P001",
        name = "Paracetamol 500mg",
        manufacturer = "Cipla Ltd",
        description = "Used to treat mild to moderate pain and fever.",
        price = 25.0,
        mrp = 30.0,
        discount = 16.67,
        requiresPrescription = false,
        scheduleX = false,
        category = "Medicines",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 120
    ),
    Product(
        id = "P002",
        name = "Azithromycin 250mg",
        manufacturer = "Sun Pharma",
        description = "Antibiotic used for bacterial infections.",
        price = 98.0,
        mrp = 120.0,
        discount = 18.33,
        requiresPrescription = true,
        scheduleX = false,
        category = "Medicines",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 60
    ),
    Product(
        id = "P003",
        name = "Digital Thermometer",
        manufacturer = "Dr Trust",
        description = "Fast and accurate digital body thermometer.",
        price = 220.0,
        mrp = 299.0,
        discount = 26.42,
        requiresPrescription = false,
        scheduleX = false,
        category = "Medical Devices",
        imageUrl = "https://res.cloudinary.com/dlnz6ukow/image/upload/v1768906491/ChatGPT_Image_Jan_20_2026_04_24_18_PM_wvozoe.png",
        inStock = true,
        quantity = 40
    )
)
