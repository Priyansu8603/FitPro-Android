package com.example.fitpro.ui.featured

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fitpro.ui.BestSellers.ProductGridCard
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.viewmodel.FeaturedViewModel

@Composable
fun FeaturedScreen(
    modifier: Modifier = Modifier,
    onBackClick: () -> Unit,
    onProductClick: (String) -> Unit
) {

    val viewModel: FeaturedViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is FeaturedUiEvent.NavigateToProduct ->
                    onProductClick(event.productId)

                is FeaturedUiEvent.ShowMessage ->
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

        TopBar("Featured Products") { onBackClick() }

        when {
            state.isLoading -> {
                FeaturedGridShimmer()
            }

            state.error != null -> {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(state.error ?: "")
                }
            }

            else -> {
                LazyVerticalGrid(
                    columns = GridCells.Fixed(2),
                    contentPadding = PaddingValues(16.dp),
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalArrangement = Arrangement.spacedBy(16.dp)
                ) {
                    items(
                        items = state.products,
                        key = { it.id }
                    ) { product ->
                        ProductGridCard(
                            product = product,
                            isWishlisted = product.isInStock,
                            onWishlistClick = {},
                            onAddToCartClick = {
                                viewModel.onAddToCartClick(product)
                            },
                            onClick = {
                                viewModel.onProductClick(product.id)
                            },
                            modifier = modifier
                        )
                    }
                }
            }
        }
    }
}