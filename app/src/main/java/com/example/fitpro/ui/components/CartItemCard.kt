package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Star
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.data.network.dto.*
import com.example.fitpro.ui.theme.*
import java.math.BigDecimal

/**
 * Cart item data class for cart display.
 */
data class CartItem(
    val product: Supplement,
    val quantity: Int,
    val selectedFlavorId: String? = null,
    val selectedSizeId: String? = null
) {
    val totalPrice: BigDecimal
        get() = product.currentPrice * BigDecimal(quantity)

    val selectedFlavor: Flavor?
        get() = selectedFlavorId?.let { id -> product.flavors.find { it.id == id } }

    val selectedSize: Size?
        get() = selectedSizeId?.let { id -> product.sizes.find { it.id == id } }
}

/**
 * Cart item card for cart screen.
 * Horizontal layout with image, details, price, and quantity controls.
 *
 * @param item Cart item to display
 * @param onQuantityChange Callback when quantity is changed
 * @param onRemove Callback when item is removed
 * @param modifier Modifier for the component
 * @param onClick Optional callback when card is tapped
 */
@Composable
fun CartItemCard(
    item: CartItem,
    onQuantityChange: (Int) -> Unit,
    onRemove: () -> Unit,
    modifier: Modifier = Modifier,
    onClick: (() -> Unit)? = null
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clickable(onClick = onClick) else Modifier)
            .semantics { contentDescription = "Cart item: ${item.product.name}, quantity ${item.quantity}" },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = CardBackground)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            // Product image
            AsyncImage(
                model = item.product.primaryImage,
                contentDescription = item.product.name,
                modifier = Modifier
                    .size(80.dp)
                    .clip(RoundedCornerShape(8.dp))
                    .background(SurfaceVariant),
                contentScale = ContentScale.Fit
            )

            Spacer(modifier = Modifier.width(12.dp))

            // Details
            Column(
                modifier = Modifier.weight(1f)
            ) {
                Text(
                    text = item.product.name,
                    fontSize = 14.sp,
                    fontWeight = FontWeight.Medium,
                    color = TextPrimary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )

                Spacer(modifier = Modifier.height(4.dp))

                // Rating stars
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(1.dp)
                ) {
                    repeat(5) { index ->
                        val rating = item.product.rating ?: 0f
                        Icon(
                            imageVector = Icons.Default.Star,
                            contentDescription = null,
                            tint = if (index < rating.toInt()) RatingColors.StarFilled else RatingColors.StarEmpty,
                            modifier = Modifier.size(12.dp)
                        )
                    }
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Price
                Text(
                    text = item.product.toDisplayPrice(),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold,
                    color = TextPrimary
                )

                // Variant info
                val variantText = buildString {
                    item.selectedSize?.let { append(it.displayName) }
                    item.selectedFlavor?.let {
                        if (isNotEmpty()) append(" • ")
                        append(it.name)
                    }
                }
                if (variantText.isNotEmpty()) {
                    Text(
                        text = variantText,
                        fontSize = 12.sp,
                        color = TextSecondary
                    )
                }
            }

            Spacer(modifier = Modifier.width(8.dp))

            // Quantity controls and remove
            Column(
                horizontalAlignment = Alignment.End
            ) {
                // Remove button
                IconButton(
                    onClick = onRemove,
                    modifier = Modifier.size(32.dp)
                ) {
                    Icon(
                        imageVector = Icons.Default.Delete,
                        contentDescription = "Remove from cart",
                        tint = Error,
                        modifier = Modifier.size(20.dp)
                    )
                }

                Spacer(modifier = Modifier.height(8.dp))

                // Quantity selector
                QuantitySelector(
                    quantity = item.quantity,
                    onQuantityChange = onQuantityChange,
                    minQuantity = 1,
                    maxQuantity = item.product.stockQuantity.coerceAtMost(10)
                )
            }
        }
    }
}

/**
 * Quantity selector component with +/- buttons.
 *
 * @param quantity Current quantity
 * @param onQuantityChange Callback when quantity changes
 * @param modifier Modifier for the component
 * @param minQuantity Minimum allowed quantity
 * @param maxQuantity Maximum allowed quantity
 */
@Composable
fun QuantitySelector(
    quantity: Int,
    onQuantityChange: (Int) -> Unit,
    modifier: Modifier = Modifier,
    minQuantity: Int = 1,
    maxQuantity: Int = 10
) {
    Row(
        modifier = modifier
            .background(SurfaceVariant, RoundedCornerShape(8.dp))
            .padding(4.dp)
            .semantics { contentDescription = "Quantity: $quantity" },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        // Decrease button
        IconButton(
            onClick = { if (quantity > minQuantity) onQuantityChange(quantity - 1) },
            modifier = Modifier
                .size(28.dp)
                .background(Surface, CircleShape),
            enabled = quantity > minQuantity
        ) {
            Icon(
                imageVector = Icons.Default.Remove,
                contentDescription = "Decrease quantity",
                tint = if (quantity > minQuantity) Primary else TextDisabled,
                modifier = Modifier.size(16.dp)
            )
        }

        // Quantity text
        Text(
            text = quantity.toString(),
            fontSize = 14.sp,
            fontWeight = FontWeight.Medium,
            color = TextPrimary,
            modifier = Modifier.widthIn(min = 24.dp)
        )

        // Increase button
        IconButton(
            onClick = { if (quantity < maxQuantity) onQuantityChange(quantity + 1) },
            modifier = Modifier
                .size(28.dp)
                .background(Surface, CircleShape),
            enabled = quantity < maxQuantity
        ) {
            Icon(
                imageVector = Icons.Default.Add,
                contentDescription = "Increase quantity",
                tint = if (quantity < maxQuantity) Primary else TextDisabled,
                modifier = Modifier.size(16.dp)
            )
        }
    }
}

/**
 * Simple cart item row without quantity controls.
 * Used for order summary display.
 *
 * @param item Cart item to display
 * @param modifier Modifier for the component
 */
@Composable
fun CartItemRow(
    item: CartItem,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 8.dp)
            .semantics { contentDescription = "${item.product.name}, quantity ${item.quantity}" },
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = item.product.primaryImage,
            contentDescription = null,
            modifier = Modifier
                .size(48.dp)
                .clip(RoundedCornerShape(4.dp))
                .background(SurfaceVariant),
            contentScale = ContentScale.Fit
        )

        Spacer(modifier = Modifier.width(12.dp))

        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = item.product.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            Text(
                text = "Qty: ${item.quantity}",
                fontSize = 12.sp,
                color = TextSecondary
            )
        }

        Text(
            text = "₹${item.totalPrice.setScale(0, java.math.RoundingMode.HALF_UP)}",
            fontSize = 14.sp,
            fontWeight = FontWeight.SemiBold,
            color = TextPrimary
        )
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Cart Item Card")
@Composable
private fun CartItemCardPreview() {
    val product = Supplement(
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
    val item = CartItem(product = product, quantity = 2)

    InstaMedsTheme {
        CartItemCard(
            item = item,
            onQuantityChange = {},
            onRemove = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Quantity Selector")
@Composable
private fun QuantitySelectorPreview() {
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            QuantitySelector(quantity = 1, onQuantityChange = {})
            QuantitySelector(quantity = 5, onQuantityChange = {})
        }
    }
}

@Preview(showBackground = true, name = "Cart Item Row")
@Composable
private fun CartItemRowPreview() {
    val product = Supplement(
        id = "1",
        sku = "WP001",
        name = "Whey Protein X",
        slug = "whey-protein-x",
        mrp = BigDecimal("1799"),
        sellingPrice = BigDecimal("1499"),
        categoryId = "proteins",
        brandId = "brand1",
        form = ProductForm.POWDER
    )
    val item = CartItem(product = product, quantity = 2)

    InstaMedsTheme {
        CartItemRow(
            item = item,
            modifier = Modifier.padding(16.dp)
        )
    }
}
