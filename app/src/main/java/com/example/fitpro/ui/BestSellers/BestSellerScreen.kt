package com.example.fitpro.ui.BestSellers

import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import coil.compose.AsyncImage
import com.example.fitpro.domain.models.ProductListModel
import com.example.fitpro.ui.components.ActionBadgeButton
import com.example.fitpro.ui.components.TopBar
import com.example.fitpro.ui.theme.CardBackground
import com.example.fitpro.ui.theme.Error
import com.example.fitpro.ui.theme.Primary
import com.example.fitpro.ui.theme.RatingColors
import com.example.fitpro.ui.theme.Surface
import com.example.fitpro.ui.theme.SurfaceVariant
import com.example.fitpro.ui.theme.TextPrimary
import com.example.fitpro.ui.theme.TextSecondary
import com.example.fitpro.ui.theme.TextTertiary
import com.example.fitpro.viewmodel.BestSellerViewModel

@Composable
fun BestSellerScreen(
    modifier : Modifier = Modifier ,
    onBackClick : () -> Unit,
    onProductClick: (String) -> Unit
)
{
    val viewModel: BestSellerViewModel = hiltViewModel()
    val state by viewModel.state.collectAsState()
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.event.collect { event ->
            when (event) {
                is BestSellerUiEvent.NavigateToProduct ->
                    onProductClick(event.productId)

                is BestSellerUiEvent.ShowMessage ->
                    Toast.makeText(
                        context,
                        event.message,
                        Toast.LENGTH_SHORT
                    ).show()
            }
        }
    }

    TopBar(title = "Best Seller") {
        onBackClick()
    }
    Column(
        modifier = modifier
            .fillMaxSize()
            .background(Color(0xFFF7F8FA))
    ) {

        TopBar("Best Seller Products") { onBackClick() }

        when {
            state.isLoading -> {
                BestSellerGridShimmer()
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
                    items(state.products, key = { it.id }) { product ->
                        ProductGridCard(
                            product = product, // mapper if needed
                            isWishlisted = false,
                            onWishlistClick = {},
                            onAddToCartClick = {
                                viewModel.onAddToCartClick(product)
                            },
                            onClick = {
                                viewModel.onProductClick(product.id)
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun ProductGridCard(
    product: ProductListModel,
    isWishlisted: Boolean,
    onWishlistClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Product: ${product.name}" },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Column {
            // Image section with badges
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(120.dp)
                    .clip(RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp))
                    .background(SurfaceVariant)
            ) {
                AsyncImage(
                    model = product.primaryImage?.firstOrNull(),
                    contentDescription = product.name,
                    modifier = Modifier.fillMaxSize(),
                    contentScale = ContentScale.Fit
                )

                // Wishlist button - top left
                if (onWishlistClick != {}) {
                    IconButton(
                        onClick = onWishlistClick,
                        modifier = Modifier
                            .align(Alignment.TopStart)
                            .padding(4.dp)
                            .size(28.dp)
                            .background(Surface.copy(alpha = 0.9f), CircleShape)
                    ) {
                        Icon(
                            imageVector = if (isWishlisted) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                            contentDescription = if (isWishlisted) "Remove from wishlist" else "Add to wishlist",
                            tint = if (isWishlisted) Error else TextSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }

                // Discount badge - top right
                product.discountPercent?.toFloat()?.let {
                    if (it > 0f) {
                        Surface(
                            color = Primary,
                            shape = RoundedCornerShape(bottomStart = 8.dp),
                            modifier = Modifier.align(Alignment.TopEnd)
                        ) {
                            Text(
                                text = "${product.discountPercent.toInt()}% OFF",
                                color = Color.White,
                                fontSize = 10.sp,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                            )
                        }
                    }
                }

                // Out of stock overlay
                product.isInStock?.let {
                    if (!it) {
                        Box(
                            modifier = Modifier
                                .fillMaxSize()
                                .background(Color.Black.copy(alpha = 0.6f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "Out of Stock",
                                color = Color.White,
                                style = MaterialTheme.typography.labelMedium,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Details section
            Column(modifier = Modifier.padding(8.dp)) {
                // Product name - 14sp Medium, max 2 lines
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = TextPrimary,
                    maxLines = 2,
                    minLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Rating row
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(2.dp)
                ) {
                    repeat(5) { index ->
                        val rating = product.avgRating ?: 0f
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < rating.toInt()) RatingColors.StarFilled else RatingColors.StarEmpty,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = product.reviewCount.toString()?:"0",
                        style = MaterialTheme.typography.labelSmall,
                        color = TextTertiary,
                        fontSize = 11.sp
                    )
                }

                Spacer(modifier = Modifier.height(6.dp))

                // Price row with action badge
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Column {
                        Text(
                            text = product.sellingPrice?.toString() ?: "",
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TextPrimary
                        )
                        if (
                            product.mrp != null &&
                            product.sellingPrice != null &&
                            product.mrp > product.sellingPrice
                        ) {
                            Text(
                                text = product.mrp.toString(),
                                style = MaterialTheme.typography.labelSmall,
                                color = TextTertiary,
                                textDecoration = TextDecoration.LineThrough,
                                fontSize = 12.sp
                            )
                        }

                    }

                    // Action badge button
                    ActionBadgeButton(
                        text = "Add to Cart",
                        onClick = onAddToCartClick,
                        enabled = product.isInStock == true
                    )
                }
            }
        }
    }
}