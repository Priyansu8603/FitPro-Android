package com.example.fitpro.ui.home

import com.example.fitpro.data.mock.Banner
import com.example.fitpro.data.network.dto.GoalUiModel
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.ui.category.CategoryUi

data class UiSectionState<T>(
    val data: T,
    val isLoading: Boolean = false,
    val error: String? = null
)

data class HomeState(
    val isRefreshing: Boolean = false,

    val banners: UiSectionState<List<Banner>> =
        UiSectionState(emptyList()),

    val healthGoals: UiSectionState<List<GoalUiModel>> =
        UiSectionState(emptyList()),

    val bestSellers: UiSectionState<List<ProductListModel>> =
        UiSectionState(emptyList()),

    val featured: UiSectionState<List<ProductListModel>> =
        UiSectionState(emptyList()),

    val categories :UiSectionState<List<CategoryUi>>
    = UiSectionState(emptyList())
)