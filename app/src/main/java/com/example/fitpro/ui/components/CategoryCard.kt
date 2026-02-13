package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.example.fitpro.data.network.dto.Category
import com.example.fitpro.ui.theme.*

/**
 * Category card for category grid on Categories screen.
 * Square card with category image/icon and name.
 *
 * @param category The category to display
 * @param onClick Callback when category is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun CategoryCard(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = getCategoryBackgroundColor(category.slug)

    Card(
        modifier = modifier
            .size(100.dp)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Category: ${category.name}" },
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(8.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Category image or emoji
            if (category.imageUrl != null) {
                AsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.name,
                    modifier = Modifier
                        .size(48.dp)
                        .clip(RoundedCornerShape(8.dp)),
                    contentScale = ContentScale.Fit
                )
            } else if (category.iconEmoji != null) {
                Text(
                    text = category.iconEmoji,
                    fontSize = 32.sp
                )
            } else {
                // Default placeholder
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            getCategoryIconColor(category.slug).copy(alpha = 0.3f),
                            RoundedCornerShape(8.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.name.take(2).uppercase(),
                        fontSize = 18.sp,
                        fontWeight = FontWeight.Bold,
                        color = getCategoryIconColor(category.slug)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            // Category name
            Text(
                text = category.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

/**
 * Large category card variant for featured categories.
 *
 * @param category The category to display
 * @param onClick Callback when category is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun CategoryCardLarge(
    category: Category,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = getCategoryBackgroundColor(category.slug)

    Card(
        modifier = modifier
            .width(140.dp)
            .height(120.dp)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Category: ${category.name}" },
        shape = RoundedCornerShape(16.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(12.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            // Category image or emoji
            if (category.imageUrl != null) {
                AsyncImage(
                    model = category.imageUrl,
                    contentDescription = category.name,
                    modifier = Modifier
                        .size(60.dp)
                        .clip(RoundedCornerShape(12.dp)),
                    contentScale = ContentScale.Fit
                )
            } else if (category.iconEmoji != null) {
                Text(
                    text = category.iconEmoji,
                    fontSize = 40.sp
                )
            } else {
                Box(
                    modifier = Modifier
                        .size(60.dp)
                        .background(
                            getCategoryIconColor(category.slug).copy(alpha = 0.3f),
                            RoundedCornerShape(12.dp)
                        ),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = category.name.take(2).uppercase(),
                        fontSize = 24.sp,
                        fontWeight = FontWeight.Bold,
                        color = getCategoryIconColor(category.slug)
                    )
                }
            }

            Spacer(modifier = Modifier.height(8.dp))

            Text(
                text = category.name,
                fontSize = 14.sp,
                fontWeight = FontWeight.SemiBold,
                color = TextPrimary,
                textAlign = TextAlign.Center,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )

            if (category.productCount > 0) {
                Text(
                    text = "${category.productCount} products",
                    fontSize = 11.sp,
                    color = TextSecondary
                )
            }
        }
    }
}

/**
 * Compact category chip for filtering.
 *
 * @param category The category to display
 * @param isSelected Whether the category is selected
 * @param onClick Callback when category is tapped
 * @param modifier Modifier for the component
 */
@Composable
fun CategoryChip(
    category: Category,
    isSelected: Boolean,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val backgroundColor = if (isSelected) Primary else SurfaceVariant
    val textColor = if (isSelected) OnPrimary else TextPrimary

    Card(
        modifier = modifier
            .height(36.dp)
            .clickable(onClick = onClick)
            .semantics { contentDescription = "Category: ${category.name}${if (isSelected) ", selected" else ""}" },
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = backgroundColor)
    ) {
        Row(
            modifier = Modifier
                .padding(horizontal = 12.dp, vertical = 8.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            if (category.iconEmoji != null) {
                Text(
                    text = category.iconEmoji,
                    fontSize = 16.sp
                )
            }
            Text(
                text = category.name,
                fontSize = 13.sp,
                fontWeight = FontWeight.Medium,
                color = textColor
            )
        }
    }
}

// Helper functions to get category-specific colors
private fun getCategoryBackgroundColor(slug: String): Color {
    return when (slug.lowercase()) {
        "proteins" -> CategoryColors.Proteins
        "vitamins" -> CategoryColors.Vitamins
        "pre-workout" -> CategoryColors.PreWorkout
        "fat-burners" -> CategoryColors.FatBurners
        "immunity" -> CategoryColors.Immunity
        "wellness" -> CategoryColors.Wellness
        "gainers" -> CategoryColors.Gainers
        "amino" -> CategoryColors.Amino
        "fish-oil" -> CategoryColors.FishOil
        else -> SurfaceVariant
    }
}

private fun getCategoryIconColor(slug: String): Color {
    return when (slug.lowercase()) {
        "proteins" -> CategoryColors.ProteinsIcon
        "vitamins" -> CategoryColors.VitaminsIcon
        "pre-workout" -> CategoryColors.PreWorkoutIcon
        "fat-burners" -> CategoryColors.FatBurnersIcon
        "immunity" -> CategoryColors.ImmunityIcon
        "wellness" -> CategoryColors.WellnessIcon
        "gainers" -> CategoryColors.GainersIcon
        "amino" -> CategoryColors.AminoIcon
        "fish-oil" -> CategoryColors.FishOilIcon
        else -> Primary
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Category Card")
@Composable
private fun CategoryCardPreview() {
    val category = Category(
        id = "1",
        name = "Proteins",
        slug = "proteins",
        iconEmoji = "💪",
        productCount = 42
    )
    InstaMedsTheme {
        CategoryCard(
            category = category,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Category Card Large")
@Composable
private fun CategoryCardLargePreview() {
    val category = Category(
        id = "1",
        name = "Proteins",
        slug = "proteins",
        iconEmoji = "💪",
        productCount = 42
    )
    InstaMedsTheme {
        CategoryCardLarge(
            category = category,
            onClick = {},
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Category Chip")
@Composable
private fun CategoryChipPreview() {
    val category = Category(
        id = "1",
        name = "Proteins",
        slug = "proteins",
        iconEmoji = "💪"
    )
    InstaMedsTheme {
        Row(
            modifier = Modifier.padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            CategoryChip(category = category, isSelected = false, onClick = {})
            CategoryChip(category = category, isSelected = true, onClick = {})
        }
    }
}

@Preview(showBackground = true, name = "Category Grid")
@Composable
private fun CategoryGridPreview() {
    val categories = listOf(
        Category("1", "Proteins", "proteins", iconEmoji = "💪"),
        Category("2", "Vitamins", "vitamins", iconEmoji = "💊"),
        Category("3", "Pre Workout", "pre-workout", iconEmoji = "⚡"),
        Category("4", "Fat Burners", "fat-burners", iconEmoji = "🔥"),
        Category("5", "Immunity", "immunity", iconEmoji = "🛡️"),
        Category("6", "Wellness", "wellness", iconEmoji = "🌿")
    )
    InstaMedsTheme {
        Column(modifier = Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categories.take(3).forEach { category ->
                    CategoryCard(category = category, onClick = {})
                }
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                categories.drop(3).forEach { category ->
                    CategoryCard(category = category, onClick = {})
                }
            }
        }
    }
}
