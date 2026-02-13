package com.example.fitpro.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.sp

// =============================================================================
// MATERIAL3 TYPOGRAPHY (Poppins)
// =============================================================================

val Typography = Typography(
    // Display styles
    displayLarge = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp
    ),

    headlineSmall = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Medium,
        fontSize = 24.sp,
        lineHeight = 32.sp
    ),

    bodyLarge = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    labelLarge = TextStyle(
        fontFamily = Poppins,
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    )
)


// =============================================================================
// BASE STYLE (single source of truth for Poppins)
// =============================================================================

private val FitProBaseTextStyle = TextStyle(
    fontFamily = Poppins
)


// =============================================================================
// FITPRO CUSTOM TEXT STYLES
// =============================================================================

@Immutable
data class FitProTextStyles(

    // App Bar
    val appBarTitle: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 20.sp,
        lineHeight = 24.sp
    ),

    // Section headers
    val sectionTitle: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.15.sp
    ),

    // Product card
    val productName: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    val brandName: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
        color = OnSurfaceVariant
    ),

    // Price
    val priceMain: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Bold,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    val priceOriginal: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        letterSpacing = 0.4.sp,
        textDecoration = TextDecoration.LineThrough,
        color = PriceColors.Original
    ),

    val discountText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 10.sp,
        lineHeight = 14.sp
    ),

    val savingsText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = PriceColors.Savings
    ),

    // Rating
    val ratingText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Badges
    val badgeText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Bold,
        fontSize = 10.sp,
        lineHeight = 14.sp
    ),

    // Buttons
    val buttonText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    val buttonTextSmall: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Navigation
    val drawerItem: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    val bottomNavLabel: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Forms
    val inputLabel: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    val inputText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp
    ),

    val inputHint: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        color = TextTertiary
    ),

    val inputError: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 12.sp,
        lineHeight = 16.sp,
        color = Error
    ),

    // Order summary
    val totalPrice: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Bold,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),

    val orderSummaryLabel: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    val orderSummaryValue: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.SemiBold,
        fontSize = 14.sp,
        lineHeight = 20.sp
    ),

    // Chips
    val chipText: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 12.sp,
        lineHeight = 16.sp
    ),

    // Empty state
    val emptyStateTitle: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Medium,
        fontSize = 18.sp,
        lineHeight = 24.sp
    ),

    val emptyStateMessage: TextStyle = FitProBaseTextStyle.copy(
        fontWeight = FontWeight.Normal,
        fontSize = 14.sp,
        lineHeight = 20.sp,
        color = TextSecondary
    )
)

// =============================================================================
// COMPOSITION LOCAL
// =============================================================================

val LocalFitProTextStyles = staticCompositionLocalOf { FitProTextStyles() }

// =============================================================================
// EXTENSION FOR EASY ACCESS
// =============================================================================

object FitProTypography {
    val appBarTitle: TextStyle
        @Composable get() = LocalFitProTextStyles.current.appBarTitle

    val sectionTitle: TextStyle
        @Composable get() = LocalFitProTextStyles.current.sectionTitle

    val productName: TextStyle
        @Composable get() = LocalFitProTextStyles.current.productName

    val brandName: TextStyle
        @Composable get() = LocalFitProTextStyles.current.brandName

    val priceMain: TextStyle
        @Composable get() = LocalFitProTextStyles.current.priceMain

    val priceOriginal: TextStyle
        @Composable get() = LocalFitProTextStyles.current.priceOriginal

    val discountText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.discountText

    val ratingText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.ratingText

    val badgeText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.badgeText

    val buttonText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.buttonText

    val drawerItem: TextStyle
        @Composable get() = LocalFitProTextStyles.current.drawerItem

    val bottomNavLabel: TextStyle
        @Composable get() = LocalFitProTextStyles.current.bottomNavLabel

    val inputLabel: TextStyle
        @Composable get() = LocalFitProTextStyles.current.inputLabel

    val inputText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.inputText

    val totalPrice: TextStyle
        @Composable get() = LocalFitProTextStyles.current.totalPrice

    val orderSummaryLabel: TextStyle
        @Composable get() = LocalFitProTextStyles.current.orderSummaryLabel

    val orderSummaryValue: TextStyle
        @Composable get() = LocalFitProTextStyles.current.orderSummaryValue

    val chipText: TextStyle
        @Composable get() = LocalFitProTextStyles.current.chipText

    val emptyStateTitle: TextStyle
        @Composable get() = LocalFitProTextStyles.current.emptyStateTitle

    val emptyStateMessage: TextStyle
        @Composable get() = LocalFitProTextStyles.current.emptyStateMessage
}
