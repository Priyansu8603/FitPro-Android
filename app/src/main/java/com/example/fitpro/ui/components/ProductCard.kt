package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.ui.theme.*
import java.math.BigDecimal

/**
 * Product card display variants for different screen contexts.
 */
enum class ProductCardVariant {
    GRID,    // 2-column grid on product listing screens
    LIST,    // Full-width list item for search results
    CART,    // Cart list item with quantity controls
    SEARCH   // Compact search dropdown item
}

/**
 * Main product display component with multiple layout variants.
 * Matches wireframe styling from product listing screens.
 *
 * @param product The supplement product to display
 * @param onProductClick Callback when product is tapped
 * @param onAddToCart Callback when add to cart button is pressed
 * @param modifier Modifier for the component
 * @param variant Display variant (GRID, LIST, CART, SEARCH)
 * @param brandName Optional brand name to display
 * @param isWishlisted Whether product is in wishlist
 * @param onWishlistClick Callback for wishlist toggle
 * @param badgeText Custom badge text (defaults to "ADD")
 */
@Composable
fun ProductCard(
    product: Supplement,
    onProductClick: (String) -> Unit,
    onAddToCart: (String) -> Unit,
    modifier: Modifier = Modifier,
    variant: ProductCardVariant = ProductCardVariant.GRID,
    brandName: String = "",
    isWishlisted: Boolean = false,
    onWishlistClick: ((String) -> Unit)? = null,
    badgeText: String = "ADD"
) {
    when (variant) {
        ProductCardVariant.GRID -> GridProductCard(
            product = product,
            brandName = brandName,
            isWishlisted = isWishlisted,
            onWishlistClick = { onWishlistClick?.invoke(product.id) },
            onAddToCartClick = { onAddToCart(product.id) },
            onClick = { onProductClick(product.id) },
            badgeText = badgeText,
            modifier = modifier
        )
        ProductCardVariant.LIST -> ListProductCard(
            product = product,
            brandName = brandName,
            onClick = { onProductClick(product.id) },
            onAddToCart = { onAddToCart(product.id) },
            badgeText = badgeText,
            modifier = modifier
        )
        ProductCardVariant.CART -> CartProductCard(
            product = product,
            brandName = brandName,
            onClick = { onProductClick(product.id) },
            modifier = modifier
        )
        ProductCardVariant.SEARCH -> SearchProductCard(
            product = product,
            onClick = { onProductClick(product.id) },
            modifier = modifier
        )
    }
}

/**
 * GRID variant - 2 column grid on product listing screens.
 * White card with 12dp corners, subtle shadow, image on top, details below.
 */
@Composable
private fun GridProductCard(
    product: Supplement,
    brandName: String,
    isWishlisted: Boolean,
    onWishlistClick: () -> Unit,
    onAddToCartClick: () -> Unit,
    onClick: () -> Unit,
    badgeText: String,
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
                    model = product.primaryImage,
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
                if (product.hasDiscount) {
                    Surface(
                        color = BadgeColors.Discount,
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

                // Out of stock overlay
                if (!product.isInStock) {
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
                        val rating = product.rating ?: 0f
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < rating.toInt()) RatingColors.StarFilled else RatingColors.StarEmpty,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = formatReviewCount(product.reviewCount),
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
                            text = product.toDisplayPrice(),
                            style = MaterialTheme.typography.titleMedium,
                            fontWeight = FontWeight.Bold,
                            fontSize = 16.sp,
                            color = TextPrimary
                        )
                        if (product.mrp > product.sellingPrice) {
                            Text(
                                text = product.toDisplayMrp(),
                                style = MaterialTheme.typography.labelSmall,
                                color = TextTertiary,
                                textDecoration = TextDecoration.LineThrough,
                                fontSize = 12.sp
                            )
                        }
                    }

                    // Action badge button
                    ActionBadgeButton(
                        text = badgeText,
                        onClick = onAddToCartClick,
                        enabled = product.isInStock
                    )
                }
            }
        }
    }
}

/**
 * LIST variant - Full width horizontal layout for search results.
 * ~80dp height, Image | Details | Price + Badge
 */
@Composable
private fun ListProductCard(
    product: Supplement,
    brandName: String,
    onClick: () -> Unit,
    onAddToCart: () -> Unit,
    badgeText: String,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Product: ${product.name}" },
        shape = RoundedCornerShape(8.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product image - 60x60
            AsyncImage(
                model = product.primaryImage,
                contentDescription = product.name,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceVariant),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Details - flex
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = TextPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(2.dp))

                // Rating stars
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    repeat(5) { index ->
                        val rating = product.rating ?: 0f
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < rating.toInt()) RatingColors.StarFilled else RatingColors.StarEmpty,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = formatReviewCount(product.reviewCount),
                        style = MaterialTheme.typography.labelSmall,
                        color = TextTertiary,
                        fontSize = 10.sp
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Price + Badge
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = product.toDisplayPrice(),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                ActionBadgeButton(
                    text = badgeText,
                    onClick = onAddToCart,
                    enabled = product.isInStock
                )
            }
        }
    }
}

/**
 * CART variant - Cart list item with "ON CART" style badge.
 */
@Composable
private fun CartProductCard(
    product: Supplement,
    brandName: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .height(80.dp)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Cart item: ${product.name}" },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product image - 60x60
            AsyncImage(
                model = product.primaryImage,
                contentDescription = product.name,
                modifier = Modifier
                    .size(60.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceVariant),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Name + Rating
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = product.name,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Medium,
                    fontSize = 14.sp,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    repeat(5) { index ->
                        val rating = product.rating ?: 0f
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < rating.toInt()) RatingColors.StarFilled else RatingColors.StarEmpty,
                            modifier = Modifier.size(10.dp)
                        )
                    }
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Price
            Column(
                horizontalAlignment = Alignment.End
            ) {
                Text(
                    text = product.toDisplayPrice(),
                    style = MaterialTheme.typography.titleSmall,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                Spacer(modifier = Modifier.height(4.dp))

                // ON CART badge
                Surface(
                    color = Primary,
                    shape = RoundedCornerShape(4.dp)
                ) {
                    Text(
                        text = "ON CART",
                        color = Color.White,
                        fontSize = 10.sp,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
                    )
                }
            }
        }
    }
}

/**
 * SEARCH variant - Compact search dropdown item.
 */
@Composable
private fun SearchProductCard(
    product: Supplement,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .height(56.dp)
            .clickable(onClick = onClick)
            .padding(horizontal = 12.dp, vertical = 8.dp)
            .semantics { contentDescription = "Search result: ${product.name}" },
        verticalAlignment = Alignment.CenterVertically
    ) {
        // Small product image
        AsyncImage(
            model = product.primaryImage,
            contentDescription = product.name,
            modifier = Modifier
                .size(40.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(SurfaceVariant),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.width(12.dp))

        // Name
        Text(
            text = product.name,
            style = MaterialTheme.typography.bodyMedium,
            color = TextPrimary,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f)
        )

        Spacer(modifier = Modifier.width(8.dp))

        // Price
        Text(
            text = product.toDisplayPrice(),
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
    }
}

/**
 * Action badge button - coral/orange buttons on product cards.
 */
@Composable
fun ActionBadgeButton(
    text: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    backgroundColor: Color = Primary,
    textColor: Color = Color.White
) {
    Surface(
        modifier = modifier
            .clickable(enabled = enabled, onClick = onClick)
            .semantics { contentDescription = "$text button" },
        color = if (enabled) backgroundColor else BadgeColors.OutOfStock,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = text,
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
        )
    }
}

private fun formatReviewCount(count: Int): String {
    return when {
        count >= 1000 -> "${(count / 1000.0).toString().take(3)}k"
        else -> count.toString()
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Grid Variant - Light")
@Composable
private fun ProductCardGridPreview() {
    val sampleProduct = createSampleProduct()
    InstaMedsTheme {
        ProductCard(
            product = sampleProduct,
            onProductClick = {},
            onAddToCart = {},
            variant = ProductCardVariant.GRID,
            modifier = Modifier.width(160.dp)
        )
    }
}

@Preview(showBackground = true, name = "List Variant - Light")
@Composable
private fun ProductCardListPreview() {
    val sampleProduct = createSampleProduct()
    InstaMedsTheme {
        ProductCard(
            product = sampleProduct,
            onProductClick = {},
            onAddToCart = {},
            variant = ProductCardVariant.LIST
        )
    }
}

@Preview(showBackground = true, name = "Cart Variant - Light")
@Composable
private fun ProductCardCartPreview() {
    val sampleProduct = createSampleProduct()
    InstaMedsTheme {
        ProductCard(
            product = sampleProduct,
            onProductClick = {},
            onAddToCart = {},
            variant = ProductCardVariant.CART
        )
    }
}

@Preview(showBackground = true, name = "Search Variant - Light")
@Composable
private fun ProductCardSearchPreview() {
    val sampleProduct = createSampleProduct()
    InstaMedsTheme {
        ProductCard(
            product = sampleProduct,
            onProductClick = {},
            onAddToCart = {},
            variant = ProductCardVariant.SEARCH
        )
    }
}

private fun createSampleProduct() = Supplement(
    id = "1",
    sku = "WP001",
    name = "Whey Protein X Pure Isolate",
    slug = "whey-protein-x",
    mrp = BigDecimal("1799"),
    sellingPrice = BigDecimal("1499"),
    categoryId = "proteins",
    brandId = "brand1",
    form = ProductForm.POWDER,
    rating = 4.3f,
    reviewCount = 116,
    isInStock = true,
    stockQuantity = 50
)
