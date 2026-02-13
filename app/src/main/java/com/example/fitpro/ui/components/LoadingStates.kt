package com.example.fitpro.ui.components

import androidx.compose.animation.core.*
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.SearchOff
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * Shimmer effect for loading placeholders.
 */
@Composable
fun shimmerBrush(): Brush {
    val shimmerColors = listOf(
        ShimmerColors.Base,
        ShimmerColors.Highlight,
        ShimmerColors.Base
    )

    val transition = rememberInfiniteTransition(label = "shimmer")
    val translateAnim by transition.animateFloat(
        initialValue = 0f,
        targetValue = 1000f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 1200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "shimmer_translate"
    )

    return Brush.linearGradient(
        colors = shimmerColors,
        start = Offset(translateAnim - 500f, translateAnim - 500f),
        end = Offset(translateAnim, translateAnim)
    )
}

/**
 * Shimmer placeholder for product card.
 *
 * @param variant Product card variant to match
 * @param modifier Modifier for the component
 */
@Composable
fun ShimmerProductCard(
    variant: ProductCardVariant = ProductCardVariant.GRID,
    modifier: Modifier = Modifier
) {
    val brush = shimmerBrush()

    when (variant) {
        ProductCardVariant.GRID -> {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .semantics { contentDescription = "Loading product" },
                shape = RoundedCornerShape(12.dp),
                colors = CardDefaults.cardColors(containerColor = CardBackground)
            ) {
                Column {
                    // Image placeholder
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .background(brush)
                    )

                    Column(modifier = Modifier.padding(8.dp)) {
                        // Title placeholder
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(16.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(brush)
                        )

                        Spacer(modifier = Modifier.height(8.dp))

                        Box(
                            modifier = Modifier
                                .fillMaxWidth(0.7f)
                                .height(14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(brush)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Rating placeholder
                        Box(
                            modifier = Modifier
                                .width(80.dp)
                                .height(12.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(brush)
                        )

                        Spacer(modifier = Modifier.height(12.dp))

                        // Price and button row
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .width(60.dp)
                                    .height(18.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(brush)
                            )
                            Box(
                                modifier = Modifier
                                    .width(50.dp)
                                    .height(24.dp)
                                    .clip(RoundedCornerShape(4.dp))
                                    .background(brush)
                            )
                        }
                    }
                }
            }
        }
        ProductCardVariant.LIST, ProductCardVariant.CART -> {
            Card(
                modifier = modifier
                    .fillMaxWidth()
                    .height(80.dp)
                    .semantics { contentDescription = "Loading product" },
                shape = RoundedCornerShape(8.dp),
                colors = CardDefaults.cardColors(containerColor = CardBackground)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    // Image placeholder
                    Box(
                        modifier = Modifier
                            .size(60.dp)
                            .clip(RoundedCornerShape(8.dp))
                            .background(brush)
                    )

                    Spacer(modifier = Modifier.width(12.dp))

                    Column(modifier = Modifier.weight(1f)) {
                        Box(
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(14.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(brush)
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Box(
                            modifier = Modifier
                                .width(60.dp)
                                .height(12.dp)
                                .clip(RoundedCornerShape(4.dp))
                                .background(brush)
                        )
                    }

                    Spacer(modifier = Modifier.width(8.dp))

                    Box(
                        modifier = Modifier
                            .width(50.dp)
                            .height(16.dp)
                            .clip(RoundedCornerShape(4.dp))
                            .background(brush)
                    )
                }
            }
        }
        ProductCardVariant.SEARCH -> {
            Row(
                modifier = modifier
                    .fillMaxWidth()
                    .height(56.dp)
                    .padding(horizontal = 12.dp, vertical = 8.dp)
                    .semantics { contentDescription = "Loading product" },
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(40.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(brush)
                )
                Spacer(modifier = Modifier.width(12.dp))
                Box(
                    modifier = Modifier
                        .weight(1f)
                        .height(14.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(brush)
                )
                Spacer(modifier = Modifier.width(8.dp))
                Box(
                    modifier = Modifier
                        .width(50.dp)
                        .height(14.dp)
                        .clip(RoundedCornerShape(4.dp))
                        .background(brush)
                )
            }
        }
    }
}

/**
 * Shimmer grid for loading multiple products.
 *
 * @param columns Number of columns
 * @param itemCount Number of placeholder items
 * @param modifier Modifier for the component
 */
@Composable
fun ShimmerProductGrid(
    columns: Int = 2,
    itemCount: Int = 6,
    modifier: Modifier = Modifier
) {
    LazyVerticalGrid(
        columns = GridCells.Fixed(columns),
        modifier = modifier
            .fillMaxWidth()
            .semantics { contentDescription = "Loading products" },
        contentPadding = PaddingValues(16.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        items(itemCount) {
            ShimmerProductCard(variant = ProductCardVariant.GRID)
        }
    }
}

/**
 * Loading overlay that shows over content.
 *
 * @param isLoading Whether to show the loading overlay
 * @param modifier Modifier for the component
 * @param content Content to show behind the overlay
 */
@Composable
fun LoadingOverlay(
    isLoading: Boolean,
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(modifier = modifier) {
        content()

        if (isLoading) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Surface.copy(alpha = 0.8f))
                    .semantics { contentDescription = "Loading" },
                contentAlignment = Alignment.Center
            ) {
                CircularProgressIndicator(
                    color = Primary,
                    modifier = Modifier.size(48.dp)
                )
            }
        }
    }
}

/**
 * Full screen loading indicator.
 *
 * @param modifier Modifier for the component
 * @param message Optional loading message
 */
@Composable
fun FullScreenLoading(
    modifier: Modifier = Modifier,
    message: String? = null
) {
    Box(
        modifier = modifier
            .fillMaxSize()
            .background(Surface)
            .semantics { contentDescription = message ?: "Loading" },
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            CircularProgressIndicator(
                color = Primary,
                modifier = Modifier.size(48.dp)
            )
            if (message != null) {
                Spacer(modifier = Modifier.height(16.dp))
                Text(
                    text = message,
                    fontSize = 14.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

/**
 * Empty state with icon, title, message, and optional action.
 *
 * @param icon Icon to display
 * @param title Title text
 * @param message Description message
 * @param actionText Optional action button text
 * @param onAction Optional action callback
 * @param modifier Modifier for the component
 */
@Composable
fun EmptyState(
    icon: ImageVector,
    title: String,
    message: String,
    actionText: String? = null,
    onAction: (() -> Unit)? = null,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(32.dp)
            .semantics { contentDescription = "$title. $message" },
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Box(
            modifier = Modifier
                .size(80.dp)
                .background(Primary.copy(alpha = 0.1f), CircleShape),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = Primary,
                modifier = Modifier.size(40.dp)
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = title,
            fontSize = 18.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary,
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = message,
            fontSize = 14.sp,
            color = TextSecondary,
            textAlign = TextAlign.Center,
            lineHeight = 20.sp
        )

        if (actionText != null && onAction != null) {
            Spacer(modifier = Modifier.height(24.dp))
            Button(
                onClick = onAction,
                shape = RoundedCornerShape(8.dp),
                colors = ButtonDefaults.buttonColors(containerColor = Primary)
            ) {
                Text(
                    text = actionText,
                    fontWeight = FontWeight.Medium
                )
            }
        }
    }
}

/**
 * Error state with retry option.
 *
 * @param message Error message to display
 * @param onRetry Callback when retry is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun ErrorState(
    message: String,
    onRetry: () -> Unit,
    modifier: Modifier = Modifier
) {
    EmptyState(
        icon = Icons.Default.Error,
        title = "Something went wrong",
        message = message,
        actionText = "Try Again",
        onAction = onRetry,
        modifier = modifier
    )
}

/**
 * No results state for search.
 *
 * @param query Search query that returned no results
 * @param modifier Modifier for the component
 */
@Composable
fun NoResultsState(
    query: String,
    modifier: Modifier = Modifier
) {
    EmptyState(
        icon = Icons.Default.SearchOff,
        title = "No results found",
        message = "We couldn't find any products matching \"$query\". Try a different search term.",
        modifier = modifier
    )
}

/**
 * Empty cart state.
 *
 * @param onShopNow Callback when shop now is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun EmptyCartState(
    onShopNow: () -> Unit,
    modifier: Modifier = Modifier
) {
    EmptyState(
        icon = Icons.Default.ShoppingCart,
        title = "Your cart is empty",
        message = "Add some supplements to your cart and come back here to checkout.",
        actionText = "Shop Now",
        onAction = onShopNow,
        modifier = modifier
    )
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Shimmer Product Card - Grid")
@Composable
private fun ShimmerProductCardGridPreview() {
    InstaMedsTheme {
        ShimmerProductCard(
            variant = ProductCardVariant.GRID,
            modifier = Modifier
                .width(160.dp)
                .padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Shimmer Product Card - List")
@Composable
private fun ShimmerProductCardListPreview() {
    InstaMedsTheme {
        ShimmerProductCard(
            variant = ProductCardVariant.LIST,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Empty State")
@Composable
private fun EmptyStatePreview() {
    InstaMedsTheme {
        EmptyState(
            icon = Icons.Default.SearchOff,
            title = "No results found",
            message = "We couldn't find any products matching your search.",
            actionText = "Clear Search",
            onAction = {}
        )
    }
}

@Preview(showBackground = true, name = "Error State")
@Composable
private fun ErrorStatePreview() {
    InstaMedsTheme {
        ErrorState(
            message = "Unable to load products. Please check your internet connection.",
            onRetry = {}
        )
    }
}

@Preview(showBackground = true, name = "Empty Cart")
@Composable
private fun EmptyCartPreview() {
    InstaMedsTheme {
        EmptyCartState(onShopNow = {})
    }
}

@Preview(showBackground = true, name = "Full Screen Loading")
@Composable
private fun FullScreenLoadingPreview() {
    InstaMedsTheme {
        FullScreenLoading(message = "Loading products...")
    }
}
