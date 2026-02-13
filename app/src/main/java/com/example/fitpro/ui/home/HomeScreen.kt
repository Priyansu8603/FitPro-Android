package com.example.fitpro.ui.home

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.ScrollableDefaults
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.material3.Divider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fitpro.ui.home.uicomponents.BannerShimmer
import com.example.fitpro.ui.home.uicomponents.CategoryGrid
import com.example.fitpro.ui.home.uicomponents.GoalHorizontalRow
import com.example.fitpro.ui.home.uicomponents.GoalShimmerRow
import com.example.fitpro.ui.home.uicomponents.ProductCard
import com.example.fitpro.ui.home.uicomponents.ProductRowShimmer
import com.example.fitpro.ui.home.uicomponents.PromoBannerPager
import com.example.fitpro.ui.home.uicomponents.SearchBar
import com.example.fitpro.ui.home.uicomponents.SectionHeader
import com.example.fitpro.ui.home.uicomponents.TopHeader
import com.example.fitpro.ui.theme.Background
import com.example.fitpro.ui.theme.Divider

@Composable
fun HomeScreen(
    modifier: Modifier = Modifier,
    viewModel: HomeViewModel = hiltViewModel(),
    onProfileClick: () -> Unit,
    onSearchClick: () -> Unit,
    onNavigate: (HomeUiEvent) -> Unit,
    ) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    val listState = rememberLazyListState()

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.homeUiEvent.collect { event ->
            onNavigate(event)
        }
    }


    LazyColumn(
        state = listState,
        flingBehavior = ScrollableDefaults.flingBehavior(),
        modifier = modifier
            .fillMaxSize()
            .background(Background),

        contentPadding = PaddingValues(
            bottom = WindowInsets.navigationBars
                .asPaddingValues()
                .calculateBottomPadding()
        )

    ) {

        item("header") {
            Spacer(Modifier.height(16.dp))
            TopHeader("Priyansu", {onProfileClick()},{} )
            Spacer(Modifier.height(16.dp))
            SearchBar { onSearchClick() }
            Spacer(Modifier.height(16.dp))
        }

        item("banners") {

            val bannersState = state.banners

            when {
                bannersState.isLoading -> {
                    BannerShimmer()
                }

                bannersState.error != null -> {
                    Toast.makeText(context, bannersState.error, Toast.LENGTH_SHORT).show()
//                    ErrorSection(
//                        message = bannersState.error,
//                        onRetry = { viewModel.loadHome() }
//                    )
                }

                bannersState.data.isNotEmpty() -> {
                    PromoBannerPager(bannersState.data)
                }
            }
        }

        item("goals") {

            val goalsState = state.healthGoals

            Spacer(Modifier.height(20.dp))

            SectionHeader("Shop By Goals") {
                viewModel.onSeeAllClick(SeeAllType.HEALTH_GOALS)
            }

            Spacer(Modifier.height(8.dp))

            when {
                goalsState.isLoading -> {
                    GoalShimmerRow()
                }

                goalsState.error != null -> {
                    Toast.makeText(context, goalsState.error, Toast.LENGTH_SHORT).show()
//                    ErrorSection(
//                        message = goalsState.error,
//                        onRetry = { viewModel.loadHome() }
//                    )
                }

                goalsState.data.isNotEmpty() -> {
                    GoalHorizontalRow(goalsState.data)
                }
            }
        }

        item("divider1") {
            Spacer(modifier = Modifier.height(30.dp))
            Divider(
                color = Divider,
                thickness = 5.dp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(30.dp))
        }

        item("best_sellers") {

            val bestSellerState = state.bestSellers

            SectionHeader("Best Sellers") {
                viewModel.onSeeAllClick(SeeAllType.BEST_SELLERS)
            }

            Spacer(Modifier.height(10.dp))

            when {
                bestSellerState.isLoading -> {
                    ProductRowShimmer()
                }

                bestSellerState.error != null -> {
                    Toast.makeText(context, bestSellerState.error, Toast.LENGTH_SHORT).show()
//                    ErrorSection(
//                        message = bestSellerState.error,
//                        onRetry = { viewModel.loadHome() }
//                    )
                }
                bestSellerState.data.isNotEmpty() -> {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(
                            items = bestSellerState.data,
                            key = { it.id }
                        ) { product ->
                            ProductCard(product) {
                                viewModel.onProductClick(it)
                            }
                        }
                    }
                }
            }
        }

        item("divider2") {
            Spacer(modifier = Modifier.height(30.dp))
            Divider(
                color = Divider,
                thickness = 5.dp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(30.dp))
        }

        item("categories") {

            val categories = state.categories

            SectionHeader("Shop By Categories") {
                viewModel.onSeeAllClick(SeeAllType.CATEGORIES)
            }
            Spacer(Modifier.height(10.dp))


            when {
                categories.isLoading -> {
                    GoalShimmerRow()
                }

                categories.error != null -> {
                    Toast.makeText(context, categories.error, Toast.LENGTH_SHORT).show()
                }

                categories.data.isNotEmpty() -> {
                    CategoryGrid(categories.data){
                        viewModel.onCategoryClick(it)
                    }

                }
            }
        }

        item("divider3") {
            Spacer(modifier = Modifier.height(30.dp))
            Divider(
                color = Divider,
                thickness = 5.dp,
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(30.dp))
        }

        item("featured") {

            val featuredState = state.featured

            SectionHeader("Featured") {
                viewModel.onSeeAllClick(SeeAllType.FEATURED)
            }

            Spacer(Modifier.height(10.dp))

            when {
                featuredState.isLoading -> {
                    ProductRowShimmer()
                }

                featuredState.error != null -> {
                    Toast.makeText(context, featuredState.error, Toast.LENGTH_SHORT).show()
                }
                featuredState.data.isNotEmpty() -> {
                    LazyRow(
                        contentPadding = PaddingValues(horizontal = 16.dp)
                    ) {
                        items(
                            items = featuredState.data,
                            key = { it.id }
                        ) { product ->
                            ProductCard(product) {
                                viewModel.onProductClick(it)
                            }
                        }
                    }
                }
            }
        }

        item { Spacer(Modifier.height(24.dp)) }
    }
}
