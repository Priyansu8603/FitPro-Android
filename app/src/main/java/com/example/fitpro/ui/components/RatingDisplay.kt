package com.example.fitpro.ui.components

import androidx.compose.foundation.layout.*
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * Rating display size variants.
 */
enum class RatingSize {
    SMALL,  // Product cards: small stars
    MEDIUM, // List items: medium stars
    LARGE   // PDP: large stars
}

/**
 * Star rating display component with optional review count.
 *
 * @param rating Rating value (0-5)
 * @param reviewCount Optional review count text (displayed as-is, e.g., "53.1k", "4.3.116")
 * @param modifier Modifier for the component
 * @param size Display size variant
 * @param showNumericRating Whether to show numeric rating value
 */
@Composable
fun RatingDisplay(
    rating: Float,
    reviewCount: String? = null,
    modifier: Modifier = Modifier,
    size: RatingSize = RatingSize.SMALL,
    showNumericRating: Boolean = false
) {
    val starSize: Dp
    val textSize: Int
    val spacing: Dp

    when (size) {
        RatingSize.SMALL -> {
            starSize = 12.dp
            textSize = 11
            spacing = 1.dp
        }
        RatingSize.MEDIUM -> {
            starSize = 16.dp
            textSize = 12
            spacing = 2.dp
        }
        RatingSize.LARGE -> {
            starSize = 24.dp
            textSize = 14
            spacing = 3.dp
        }
    }

    val semanticsDesc = buildString {
        append("Rating: ${rating} out of 5 stars")
        if (reviewCount != null) {
            append(", $reviewCount reviews")
        }
    }

    Row(
        modifier = modifier.semantics { contentDescription = semanticsDesc },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(spacing)
    ) {
        // Star icons
        repeat(5) { index ->
            val starValue = index + 1
            val icon = when {
                rating >= starValue -> Icons.Default.Star
                rating >= starValue - 0.5f -> Icons.Default.StarHalf
                else -> Icons.Default.StarBorder
            }
            val tint = when {
                rating >= starValue - 0.5f -> RatingColors.StarFilled
                else -> RatingColors.StarEmpty
            }

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(starSize)
            )
        }

        // Numeric rating
        if (showNumericRating) {
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = String.format("%.1f", rating),
                fontSize = textSize.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        }

        // Review count
        if (reviewCount != null) {
            Spacer(modifier = Modifier.width(4.dp))
            Text(
                text = if (showNumericRating) "($reviewCount)" else reviewCount,
                fontSize = textSize.sp,
                color = RatingColors.RatingText
            )
        }
    }
}

/**
 * Compact rating display with just stars.
 *
 * @param rating Rating value (0-5)
 * @param modifier Modifier for the component
 * @param size Star size
 */
@Composable
fun StarRating(
    rating: Float,
    modifier: Modifier = Modifier,
    size: Dp = 16.dp
) {
    Row(
        modifier = modifier.semantics { contentDescription = "Rating: $rating out of 5 stars" },
        horizontalArrangement = Arrangement.spacedBy(1.dp)
    ) {
        repeat(5) { index ->
            val starValue = index + 1
            val icon = when {
                rating >= starValue -> Icons.Default.Star
                rating >= starValue - 0.5f -> Icons.Default.StarHalf
                else -> Icons.Default.StarBorder
            }
            val tint = when {
                rating >= starValue - 0.5f -> RatingColors.StarFilled
                else -> RatingColors.StarEmpty
            }

            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = tint,
                modifier = Modifier.size(size)
            )
        }
    }
}

/**
 * Rating summary with large rating number and stars.
 * Used on PDP screens.
 *
 * @param rating Rating value (0-5)
 * @param reviewCount Number of reviews
 * @param modifier Modifier for the component
 */
@Composable
fun RatingSummary(
    rating: Float,
    reviewCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.semantics {
            contentDescription = "Rating: $rating out of 5 stars, based on $reviewCount reviews"
        },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(
            text = String.format("%.1f", rating),
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = TextPrimary
        )

        Column {
            StarRating(rating = rating, size = 20.dp)
            Spacer(modifier = Modifier.height(2.dp))
            Text(
                text = "${formatReviewCount(reviewCount)} reviews",
                fontSize = 12.sp,
                color = TextSecondary
            )
        }
    }
}

/**
 * Single line rating with icon and text.
 * Compact format: ★ 4.3 (116)
 *
 * @param rating Rating value
 * @param reviewCount Number of reviews
 * @param modifier Modifier for the component
 */
@Composable
fun RatingBadge(
    rating: Float,
    reviewCount: Int,
    modifier: Modifier = Modifier
) {
    Row(
        modifier = modifier.semantics {
            contentDescription = "Rating: $rating, $reviewCount reviews"
        },
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Icon(
            imageVector = Icons.Default.Star,
            contentDescription = null,
            tint = RatingColors.StarFilled,
            modifier = Modifier.size(14.dp)
        )
        Text(
            text = String.format("%.1f", rating),
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium,
            color = TextPrimary
        )
        Text(
            text = "(${formatReviewCount(reviewCount)})",
            fontSize = 12.sp,
            color = TextTertiary
        )
    }
}

private fun formatReviewCount(count: Int): String {
    return when {
        count >= 1000000 -> String.format("%.1fM", count / 1000000.0)
        count >= 1000 -> String.format("%.1fk", count / 1000.0)
        else -> count.toString()
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Rating Small")
@Composable
private fun RatingSmallPreview() {
    InstaMedsTheme {
        RatingDisplay(
            rating = 4.3f,
            reviewCount = "116",
            size = RatingSize.SMALL,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Rating Medium")
@Composable
private fun RatingMediumPreview() {
    InstaMedsTheme {
        RatingDisplay(
            rating = 4.5f,
            reviewCount = "53.1k",
            size = RatingSize.MEDIUM,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Rating Large")
@Composable
private fun RatingLargePreview() {
    InstaMedsTheme {
        RatingDisplay(
            rating = 4.0f,
            reviewCount = "2,345",
            size = RatingSize.LARGE,
            showNumericRating = true,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Star Rating Only")
@Composable
private fun StarRatingPreview() {
    InstaMedsTheme {
        StarRating(
            rating = 3.5f,
            size = 24.dp,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Rating Summary")
@Composable
private fun RatingSummaryPreview() {
    InstaMedsTheme {
        RatingSummary(
            rating = 4.3f,
            reviewCount = 1234,
            modifier = Modifier.padding(16.dp)
        )
    }
}

@Preview(showBackground = true, name = "Rating Badge")
@Composable
private fun RatingBadgePreview() {
    InstaMedsTheme {
        RatingBadge(
            rating = 4.5f,
            reviewCount = 116,
            modifier = Modifier.padding(16.dp)
        )
    }
}
