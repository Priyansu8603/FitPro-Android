package com.example.fitpro.ui.home

sealed class HomeUiEvent {

    data class NavigateFromAd(
        val bannerUrl: String
    ) : HomeUiEvent()

    data class NavigateToSeeAll(
        val type: SeeAllType
    ) : HomeUiEvent()

    data class NavigateToProductDetails(
        val productId: String
    ) : HomeUiEvent()

    data class NavigateToCategory(
        val categoryId: String
    ) : HomeUiEvent()
}

enum class SeeAllType {
    BEST_SELLERS,
    FEATURED,
    HEALTH_GOALS,
    CATEGORIES
}
