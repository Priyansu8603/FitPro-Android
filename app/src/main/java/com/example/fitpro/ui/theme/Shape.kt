package com.example.fitpro.ui.theme

import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Shapes
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

// =============================================================================
// MATERIAL3 SHAPES (from wireframes - mostly rounded corners)
// =============================================================================

val Shapes = Shapes(
    extraSmall = RoundedCornerShape(4.dp),
    small = RoundedCornerShape(8.dp),
    medium = RoundedCornerShape(12.dp),
    large = RoundedCornerShape(16.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

// =============================================================================
// FITPRO CUSTOM SHAPES (from wireframes)
// =============================================================================

@Immutable
data class FitProShapes(
    // Product cards
    val productCard: Shape = RoundedCornerShape(12.dp),
    val productCardImage: Shape = RoundedCornerShape(topStart = 12.dp, topEnd = 12.dp),

    // Category cards
    val categoryCard: Shape = RoundedCornerShape(12.dp),
    val categoryIcon: Shape = CircleShape,

    // Goal chips
    val goalChip: Shape = RoundedCornerShape(20.dp),

    // Badges
    val badge: Shape = RoundedCornerShape(4.dp),
    val discountBadge: Shape = RoundedCornerShape(4.dp),
    val trustBadge: Shape = RoundedCornerShape(4.dp),

    // Buttons
    val button: Shape = RoundedCornerShape(8.dp),
    val buttonSmall: Shape = RoundedCornerShape(6.dp),
    val buttonLarge: Shape = RoundedCornerShape(12.dp),
    val fabButton: Shape = CircleShape,

    // Input fields
    val textField: Shape = RoundedCornerShape(8.dp),
    val searchBar: Shape = RoundedCornerShape(24.dp),

    // Dialogs and sheets
    val bottomSheet: Shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
    val dialog: Shape = RoundedCornerShape(16.dp),
    val snackbar: Shape = RoundedCornerShape(8.dp),

    // Images
    val productImage: Shape = RoundedCornerShape(8.dp),
    val avatarImage: Shape = CircleShape,
    val thumbnailImage: Shape = RoundedCornerShape(4.dp),

    // Containers
    val section: Shape = RoundedCornerShape(0.dp),
    val banner: Shape = RoundedCornerShape(12.dp),
    val carousel: Shape = RoundedCornerShape(12.dp),

    // Navigation
    val bottomNavIndicator: Shape = RoundedCornerShape(16.dp),
    val drawerItem: Shape = RoundedCornerShape(topEnd = 28.dp, bottomEnd = 28.dp),

    // Quantity selector
    val quantitySelector: Shape = RoundedCornerShape(8.dp),
    val quantityButton: Shape = CircleShape,

    // Rating
    val ratingContainer: Shape = RoundedCornerShape(4.dp),

    // Cart
    val cartItem: Shape = RoundedCornerShape(12.dp),
    val cartBadge: Shape = CircleShape,

    // Checkout
    val addressCard: Shape = RoundedCornerShape(12.dp),
    val paymentCard: Shape = RoundedCornerShape(12.dp),
    val orderSummary: Shape = RoundedCornerShape(12.dp),

    // Filter chips
    val filterChip: Shape = RoundedCornerShape(8.dp),
    val sortChip: Shape = RoundedCornerShape(20.dp)
)

val LocalFitProShapes = staticCompositionLocalOf { FitProShapes() }

// =============================================================================
// SPACING CONSTANTS
// =============================================================================

object Spacing {
    val xxSmall: Dp = 2.dp
    val extraSmall: Dp = 4.dp
    val small: Dp = 8.dp
    val medium: Dp = 12.dp
    val default: Dp = 16.dp
    val large: Dp = 20.dp
    val extraLarge: Dp = 24.dp
    val xxLarge: Dp = 32.dp
    val xxxLarge: Dp = 40.dp
    val huge: Dp = 48.dp
    val massive: Dp = 64.dp
}

// =============================================================================
// DIMENSIONS (component-specific measurements)
// =============================================================================

object Dimensions {
    // Screen padding
    val screenPadding: Dp = 16.dp
    val screenPaddingSmall: Dp = 12.dp
    val screenPaddingLarge: Dp = 24.dp

    // Card dimensions
    val cardPadding: Dp = 12.dp
    val cardPaddingSmall: Dp = 8.dp
    val cardPaddingLarge: Dp = 16.dp

    // Product card
    val productCardWidth: Dp = 160.dp
    val productCardHeight: Dp = 280.dp
    val productCardImageHeight: Dp = 140.dp
    val productCardPadding: Dp = 12.dp

    // Category card
    val categoryCardSize: Dp = 100.dp
    val categoryIconSize: Dp = 48.dp
    val categoryCardPadding: Dp = 12.dp

    // Goal chip
    val goalChipHeight: Dp = 36.dp
    val goalChipPadding: Dp = 16.dp
    val goalIconSize: Dp = 20.dp

    // Badge
    val badgeHeight: Dp = 20.dp
    val badgePaddingHorizontal: Dp = 6.dp
    val badgePaddingVertical: Dp = 2.dp

    // Button
    val buttonHeight: Dp = 48.dp
    val buttonHeightSmall: Dp = 36.dp
    val buttonHeightLarge: Dp = 56.dp
    val buttonPaddingHorizontal: Dp = 24.dp
    val buttonPaddingVertical: Dp = 12.dp
    val buttonIconSize: Dp = 20.dp
    val buttonIconSpacing: Dp = 8.dp

    // Icon sizes
    val iconSizeSmall: Dp = 16.dp
    val iconSizeMedium: Dp = 24.dp
    val iconSizeLarge: Dp = 32.dp
    val iconSizeXLarge: Dp = 48.dp

    // Navigation
    val appBarHeight: Dp = 56.dp
    val bottomNavHeight: Dp = 80.dp
    val bottomNavIconSize: Dp = 24.dp
    val bottomNavIndicatorHeight: Dp = 32.dp
    val drawerWidth: Dp = 280.dp
    val drawerItemHeight: Dp = 56.dp
    val drawerItemPadding: Dp = 16.dp

    // Search bar
    val searchBarHeight: Dp = 48.dp
    val searchBarPadding: Dp = 12.dp
    val searchIconSize: Dp = 24.dp

    // Input fields
    val textFieldHeight: Dp = 56.dp
    val textFieldPadding: Dp = 16.dp

    // Quantity selector
    val quantitySelectorHeight: Dp = 36.dp
    val quantitySelectorWidth: Dp = 120.dp
    val quantityButtonSize: Dp = 32.dp

    // Rating
    val ratingStarSize: Dp = 16.dp
    val ratingStarSizeLarge: Dp = 24.dp
    val ratingSpacing: Dp = 2.dp

    // Avatar
    val avatarSizeSmall: Dp = 32.dp
    val avatarSizeMedium: Dp = 48.dp
    val avatarSizeLarge: Dp = 64.dp
    val avatarSizeXLarge: Dp = 96.dp

    // Divider
    val dividerThickness: Dp = 1.dp
    val dividerThicknessBold: Dp = 2.dp

    // Border
    val borderWidth: Dp = 1.dp
    val borderWidthMedium: Dp = 2.dp
    val borderWidthThick: Dp = 3.dp

    // Image
    val productImageSmall: Dp = 60.dp
    val productImageMedium: Dp = 120.dp
    val productImageLarge: Dp = 200.dp
    val thumbnailSize: Dp = 48.dp

    // Banner
    val bannerHeight: Dp = 180.dp
    val bannerPadding: Dp = 16.dp

    // Carousel
    val carouselHeight: Dp = 200.dp
    val carouselIndicatorSize: Dp = 8.dp
    val carouselIndicatorSpacing: Dp = 8.dp

    // Section
    val sectionSpacing: Dp = 24.dp
    val sectionTitlePadding: Dp = 16.dp

    // Cart
    val cartItemHeight: Dp = 120.dp
    val cartItemImageSize: Dp = 80.dp
    val cartBadgeSize: Dp = 18.dp

    // Bottom sheet
    val bottomSheetPeekHeight: Dp = 56.dp
    val bottomSheetHandleWidth: Dp = 32.dp
    val bottomSheetHandleHeight: Dp = 4.dp

    // Dialog
    val dialogMinWidth: Dp = 280.dp
    val dialogMaxWidth: Dp = 560.dp
    val dialogPadding: Dp = 24.dp

    // Loading
    val progressIndicatorSize: Dp = 48.dp
    val progressIndicatorStroke: Dp = 4.dp

    // Touch targets (minimum)
    val minTouchTarget: Dp = 48.dp
}

// =============================================================================
// ELEVATION
// =============================================================================

object Elevation {
    val none: Dp = 0.dp
    val card: Dp = 2.dp
    val appBar: Dp = 4.dp
    val bottomNav: Dp = 8.dp
    val fab: Dp = 6.dp
    val dialog: Dp = 24.dp
    val drawer: Dp = 16.dp
    val snackbar: Dp = 6.dp
    val bottomSheet: Dp = 8.dp
    val menu: Dp = 8.dp
    val tooltip: Dp = 4.dp

    // Pressed states
    val cardPressed: Dp = 8.dp
    val fabPressed: Dp = 12.dp
    val buttonPressed: Dp = 2.dp
}

// =============================================================================
// CORNER RADIUS (for programmatic use)
// =============================================================================

object CornerRadius {
    val none: Dp = 0.dp
    val extraSmall: Dp = 4.dp
    val small: Dp = 8.dp
    val medium: Dp = 12.dp
    val large: Dp = 16.dp
    val extraLarge: Dp = 24.dp
    val full: Dp = 100.dp  // For pill shapes
}

// =============================================================================
// GRID SPECIFICATIONS
// =============================================================================

object Grid {
    val columns: Int = 2
    val columnsTablet: Int = 3
    val columnsLarge: Int = 4
    val columnSpacing: Dp = 12.dp
    val rowSpacing: Dp = 16.dp
}
