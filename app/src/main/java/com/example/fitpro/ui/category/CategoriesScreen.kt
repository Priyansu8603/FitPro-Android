package com.example.fitpro.ui.category

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.fitpro.ui.BestSellers.BestSellerGridShimmer
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.viewmodel.CategoryViewModel

@Composable
fun CategoryScreen(
    modifier: Modifier = Modifier,
    categoryId: String,
    onBackClick: () -> Unit,
    onProductClick: (String) -> Unit
) {

    val viewModel: CategoryViewModel = hiltViewModel()

    val state by viewModel.state.collectAsStateWithLifecycle()
    val context = LocalContext.current

    LaunchedEffect(categoryId) {
        viewModel.loadCategoryProducts(categoryId)
    }

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is CategoryUiEvent.NavigateToProduct ->
                    onProductClick(event.productId)

                is CategoryUiEvent.ShowMessage ->
                    Toast.makeText(
                        context,
                        event.message,
                        Toast.LENGTH_SHORT
                    ).show()
            }
        }
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
    ) {

        TopBar(
            title = state.categoryName ?: "Category",
            onBackClick = onBackClick
        )

        when {
            state.isLoading -> {
                BestSellerGridShimmer()
            }

            state.error != null -> {
                Toast.makeText(context, state.error, Toast.LENGTH_SHORT).show()
            }

            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
//                    items(
//                        items = state.products,
//                        key = { it.id }
//                    ) { product ->
//
//                        ProductGridCard(
//                            product = product,
//                            isWishlisted = false,
//                            onWishlistClick = {},
//                            onAddToCartClick = {
//                                viewModel.onAddToCartClick(product)
//                            },
//                            onClick = {
//                                viewModel.onProductClick(product.id)
//                            }
//                        )
//                    }
                }
            }
        }
    }
}