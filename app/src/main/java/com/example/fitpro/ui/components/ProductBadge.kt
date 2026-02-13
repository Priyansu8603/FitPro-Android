package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * Discount badge overlay - positioned top-left of image.
 * Shows percentage off in coral/orange background.
 *
 * @param percent Discount percentage to display
 * @param modifier Modifier for positioning
 */
@Composable
fun DiscountBadge(
    percent: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "$percent percent off" },
        color = BadgeColors.Discount,
        shape = RoundedCornerShape(bottomEnd = 8.dp)
    ) {
        Text(
            text = "$percent% OFF",
            color = BadgeColors.DiscountText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Bestseller badge - amber/gold background.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun BestsellerBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Bestseller" },
        color = BadgeColors.Bestseller,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "BESTSELLER",
            color = BadgeColors.BestsellerText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * New arrival badge - purple background.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun NewBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "New arrival" },
        color = BadgeColors.NewArrival,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "NEW",
            color = BadgeColors.NewArrivalText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Out of stock badge - gray overlay for product images.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun OutOfStockBadge(
    modifier: Modifier = Modifier
) {
    Box(
        modifier = modifier
            .background(Color.Black.copy(alpha = 0.6f))
            .semantics { contentDescription = "Out of stock" },
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "OUT OF STOCK",
            color = Color.White,
            fontSize = 12.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp
        )
    }
}

/**
 * Low stock badge - amber/orange warning badge.
 *
 * @param quantity Remaining stock quantity
 * @param modifier Modifier for the component
 */
@Composable
fun LowStockBadge(
    quantity: Int,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Only $quantity left in stock" },
        color = BadgeColors.LowStock,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "ONLY $quantity LEFT",
            color = BadgeColors.LowStockText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Vegan badge - green background.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun VeganBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Vegan product" },
        color = BadgeColors.Vegan,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "VEGAN",
            color = BadgeColors.VeganText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Organic badge - light green background.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun OrganicBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Organic product" },
        color = BadgeColors.Organic,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "ORGANIC",
            color = BadgeColors.OrganicText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Premium badge - purple/indigo background for premium products.
 *
 * @param modifier Modifier for the component
 */
@Composable
fun PremiumBadge(
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = "Premium product" },
        color = BadgeColors.Premium,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = "PREMIUM",
            color = BadgeColors.PremiumText,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

/**
 * Generic product badge with customizable colors.
 *
 * @param text Badge text
 * @param backgroundColor Background color
 * @param textColor Text color
 * @param modifier Modifier for the component
 */
@Composable
fun ProductStatusBadge(
    text: String,
    backgroundColor: Color,
    textColor: Color,
    modifier: Modifier = Modifier
) {
    Surface(
        modifier = modifier.semantics { contentDescription = text },
        color = backgroundColor,
        shape = RoundedCornerShape(4.dp)
    ) {
        Text(
            text = text.uppercase(),
            color = textColor,
            fontSize = 10.sp,
            fontWeight = FontWeight.Bold,
            letterSpacing = 0.5.sp,
            modifier = Modifier.padding(horizontal = 6.dp, vertical = 2.dp)
        )
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Discount Badge")
@Composable
private fun DiscountBadgePreview() {
    InstaMedsTheme {
        DiscountBadge(percent = 20)
    }
}

@Preview(showBackground = true, name = "Bestseller Badge")
@Composable
private fun BestsellerBadgePreview() {
    InstaMedsTheme {
        BestsellerBadge()
    }
}

@Preview(showBackground = true, name = "New Badge")
@Composable
private fun NewBadgePreview() {
    InstaMedsTheme {
        NewBadge()
    }
}

@Preview(showBackground = true, name = "Out of Stock Badge")
@Composable
private fun OutOfStockBadgePreview() {
    InstaMedsTheme {
        Box(modifier = Modifier.size(120.dp)) {
            OutOfStockBadge(modifier = Modifier.fillMaxSize())
        }
    }
}

@Preview(showBackground = true, name = "Low Stock Badge")
@Composable
private fun LowStockBadgePreview() {
    InstaMedsTheme {
        LowStockBadge(quantity = 5)
    }
}

@Preview(showBackground = true, name = "Vegan Badge")
@Composable
private fun VeganBadgePreview() {
    InstaMedsTheme {
        VeganBadge()
    }
}

@Preview(showBackground = true, name = "All Badges")
@Composable
private fun AllBadgesPreview() {
    InstaMedsTheme {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            DiscountBadge(percent = 25)
            BestsellerBadge()
            NewBadge()
            LowStockBadge(quantity = 3)
            VeganBadge()
            OrganicBadge()
            PremiumBadge()
        }
    }
}
