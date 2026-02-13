package com.example.fitpro.ui.theme

import androidx.compose.ui.graphics.Color

// =============================================================================
// PRIMARY PALETTE (from wireframes)
// =============================================================================

val Primary = Color(0xFF91a751)          // App bar titles, buttons, links, CTAs
val PrimaryDark = Color(0xFF6C7C43)      // Pressed states
val PrimaryLight = Color(0xFFBBDEFB)     // Subtle backgrounds
val OnPrimary = Color(0xFFFFFFFF)        // Text on primary buttons

// =============================================================================
// SECONDARY PALETTE (Orange/Coral)
// =============================================================================

val Secondary = Color(0xFFFF7043)        // Badges, discount tags, cart actions
val SecondaryDark = Color(0xFFE64A19)
val SecondaryLight = Color(0xFFFFCCBC)
val OnSecondary = Color(0xFFFFFFFF)

// =============================================================================
// TERTIARY/ACCENT (for additional emphasis)
// =============================================================================

val Tertiary = Color(0xFF7E57C2)         // Purple accent
val TertiaryDark = Color(0xFF5E35B1)
val TertiaryLight = Color(0xFFE1BEE7)
val OnTertiary = Color(0xFFFFFFFF)

// =============================================================================
// SEMANTIC COLORS
// =============================================================================

val Success = Color(0xFF4CAF50)          // "Genuine Product" checkmark, verification
val SuccessLight = Color(0xFFE8F5E9)
val SuccessDark = Color(0xFF388E3C)
val OnSuccess = Color(0xFFFFFFFF)

val Warning = Color(0xFFFFC107)          // Star ratings, alerts
val WarningLight = Color(0xFFFFF8E1)
val WarningDark = Color(0xFFFFA000)
val OnWarning = Color(0xFF212121)

val Error = Color(0xFFF44336)            // Error states, out of stock
val ErrorLight = Color(0xFFFFEBEE)
val ErrorDark = Color(0xFFD32F2F)
val OnError = Color(0xFFFFFFFF)

val Info = Color(0xFF2196F3)

// =============================================================================
// SURFACE COLORS - LIGHT THEME (clean white design from wireframes)
// =============================================================================

val Background = Color(0xFFFFFFFF)
val Surface = Color(0xFFFFFFFF)
val SurfaceVariant = Color(0xFFF5F5F5)   // Subtle gray for sections
val SurfaceContainer = Color(0xFFFAFAFA)
val SurfaceContainerHigh = Color(0xFFF0F0F0)
val SurfaceContainerLow = Color(0xFFFDFDFD)
val CardBackground = Color(0xFFFFFFFF)
val CardShadow = Color(0x1F000000)        // 12% opacity black

val OnBackground = Color(0xFF212121)
val OnSurface = Color(0xFF212121)
val OnSurfaceVariant = Color(0xFF757575) // Secondary text, brand names

val Outline = Color(0xFFBDBDBD)
val OutlineVariant = Color(0xFFE0E0E0)
val Divider = Color(0xFFEEECEC)

// =============================================================================
// SURFACE COLORS - DARK THEME
// =============================================================================

val DarkBackground = Color(0xFF121212)
val DarkSurface = Color(0xFF1E1E1E)
val DarkSurfaceVariant = Color(0xFF2C2C2C)
val DarkSurfaceContainer = Color(0xFF252525)
val DarkCardBackground = Color(0xFF1E1E1E)
val DarkOnBackground = Color(0xFFFFFFFF)
val DarkOnSurface = Color(0xFFFFFFFF)
val DarkOnSurfaceVariant = Color(0xFFBDBDBD)
val DarkOutline = Color(0xFF424242)
val DarkOutlineVariant = Color(0xFF373737)

// =============================================================================
// TEXT COLORS
// =============================================================================

val TextPrimary = Color(0xFF212121)
val TextSecondary = Color(0xFF757575)
val TextTertiary = Color(0xFF9E9E9E)
val TextDisabled = Color(0xFFBDBDBD)
val TextOnPrimary = Color(0xFFFFFFFF)
val TextOnSecondary = Color(0xFFFFFFFF)
val TextLink = Color(0xFF2196F3)

// Dark theme text
val DarkTextPrimary = Color(0xFFFFFFFF)
val DarkTextSecondary = Color(0xFFBDBDBD)
val DarkTextTertiary = Color(0xFF9E9E9E)

// =============================================================================
// BADGE COLORS (from product cards)
// =============================================================================

object BadgeColors {
    val Discount = Color(0xFFFF7043)      // Coral/orange - "DO-ARI", "GO CART", discount %
    val DiscountText = Color(0xFFFFFFFF)
    val Bestseller = Color(0xFFFFC107)
    val BestsellerText = Color(0xFF212121)
    val NewArrival = Color(0xFF9C27B0)
    val NewArrivalText = Color(0xFFFFFFFF)
    val OutOfStock = Color(0xFF9E9E9E)
    val OutOfStockText = Color(0xFFFFFFFF)
    val Premium = Color(0xFF6366F1)
    val PremiumText = Color(0xFFFFFFFF)
    val LowStock = Color(0xFFFFA000)
    val LowStockText = Color(0xFF212121)
    val Vegan = Color(0xFF4CAF50)
    val VeganText = Color(0xFFFFFFFF)
    val Organic = Color(0xFF8BC34A)
    val OrganicText = Color(0xFFFFFFFF)
}

// =============================================================================
// TRUST BADGE COLORS
// =============================================================================

object TrustColors {
    val GenuineProduct = Color(0xFF4CAF50)    // Green checkmark
    val GenuineProductBg = Color(0xFFE8F5E9)
    val Verified = Color(0xFF2196F3)
    val VerifiedBg = Color(0xFFE3F2FD)
    val FSSAI = Color(0xFF1565C0)
    val FSSAIBg = Color(0xFFE3F2FD)
    val Authentic = Color(0xFF43A047)
    val AuthenticBg = Color(0xFFE8F5E9)
    val GMP = Color(0xFF7E57C2)
    val GMPBg = Color(0xFFEDE7F6)
}

// =============================================================================
// RATING COLORS
// =============================================================================

object RatingColors {
    val StarFilled = Color(0xFFFFC107)    // Gold/yellow
    val StarHalf = Color(0xFFFFC107)
    val StarEmpty = Color(0xFFE0E0E0)
    val RatingText = Color(0xFF757575)
}

// =============================================================================
// NAVIGATION COLORS
// =============================================================================

object NavColors {
    val BottomNavBackground = Color(0xFFFFFFFF)
    val BottomNavSelected = Color(0xFF2196F3)
    val BottomNavUnselected = Color(0xFF757575)
    val BottomNavIndicator = Color(0xFFE3F2FD)
    val DrawerBackground = Color(0xFFFFFFFF)
    val DrawerSelectedItem = Color(0xFFE3F2FD)
    val DrawerSelectedText = Color(0xFF2196F3)
    val DrawerUnselectedText = Color(0xFF757575)

    // Dark theme nav
    val DarkBottomNavBackground = Color(0xFF1E1E1E)
    val DarkBottomNavSelected = Color(0xFF90CAF9)
    val DarkBottomNavUnselected = Color(0xFF9E9E9E)
    val DarkDrawerBackground = Color(0xFF1E1E1E)
    val DarkDrawerSelectedItem = Color(0xFF1A237E)
}

// =============================================================================
// PRICE COLORS
// =============================================================================

object PriceColors {
    val Current = Color(0xFF212121)       // Bold selling price
    val Original = Color(0xFF9E9E9E)      // Strikethrough MRP
    val Discount = Color(0xFFFF7043)      // Discount text
    val Savings = Color(0xFF4CAF50)       // "You save" text

    // Dark theme
    val DarkCurrent = Color(0xFFFFFFFF)
    val DarkOriginal = Color(0xFF9E9E9E)
    val DarkDiscount = Color(0xFFFF8A65)
}

// =============================================================================
// GOAL COLORS (from "Shop by Goal" section)
// =============================================================================

object GoalColors {
    val MuscleGain = Color(0xFFE53935)    // Red
    val MuscleGainBg = Color(0xFFFFEBEE)
    val WeightLoss = Color(0xFF43A047)    // Green
    val WeightLossBg = Color(0xFFE8F5E9)
    val Wellness = Color(0xFF29B6F6)      // Light blue
    val WellnessBg = Color(0xFFE1F5FE)
    val Immunity = Color(0xFF26A69A)      // Teal
    val ImmunityBg = Color(0xFFE0F2F1)
    val PreWorkout = Color(0xFF7E57C2)    // Purple
    val PreWorkoutBg = Color(0xFFEDE7F6)
    val FatBurner = Color(0xFFFF7043)     // Orange
    val FatBurnerBg = Color(0xFFFBE9E7)
    val Energy = Color(0xFFFFA000)        // Amber
    val EnergyBg = Color(0xFFFFF8E1)
    val Sleep = Color(0xFF5C6BC0)         // Indigo
    val SleepBg = Color(0xFFE8EAF6)
    val JointHealth = Color(0xFF00ACC1)   // Cyan
    val JointHealthBg = Color(0xFFE0F7FA)
}

// =============================================================================
// CATEGORY COLORS (from Categories screen backgrounds)
// =============================================================================

object CategoryColors {
    val Proteins = Color(0xFFFFCDD2)      // Light red
    val ProteinsIcon = Color(0xFFE53935)
    val Vitamins = Color(0xFFFFF9C4)      // Light yellow
    val VitaminsIcon = Color(0xFFFBC02D)
    val PreWorkout = Color(0xFFE1BEE7)    // Light purple
    val PreWorkoutIcon = Color(0xFF7E57C2)
    val FatBurners = Color(0xFFFFE0B2)    // Light orange
    val FatBurnersIcon = Color(0xFFFF7043)
    val Immunity = Color(0xFFB2DFDB)      // Light teal
    val ImmunityIcon = Color(0xFF26A69A)
    val Wellness = Color(0xFFBBDEFB)      // Light blue
    val WellnessIcon = Color(0xFF2196F3)
    val Gainers = Color(0xFFD7CCC8)       // Light brown
    val GainersIcon = Color(0xFF795548)
    val Amino = Color(0xFFD1C4E9)         // Light deep purple
    val AminoIcon = Color(0xFF673AB7)
    val FishOil = Color(0xFFB3E5FC)       // Light light-blue
    val FishOilIcon = Color(0xFF03A9F4)
}

// =============================================================================
// INPUT/FORM COLORS
// =============================================================================

object InputColors {
    val Background = Color(0xFFFFFFFF)
    val Border = Color(0xFFE0E0E0)
    val BorderFocused = Color(0xFF2196F3)
    val BorderError = Color(0xFFF44336)
    val Placeholder = Color(0xFF9E9E9E)
    val Label = Color(0xFF757575)
    val LabelFocused = Color(0xFF2196F3)
    val Cursor = Color(0xFF2196F3)

    // Dark theme
    val DarkBackground = Color(0xFF2C2C2C)
    val DarkBorder = Color(0xFF424242)
    val DarkPlaceholder = Color(0xFF757575)
}

// =============================================================================
// BUTTON COLORS
// =============================================================================

object ButtonColors {
    val PrimaryBackground = Color(0xFF2196F3)
    val PrimaryText = Color(0xFFFFFFFF)
    val PrimaryDisabled = Color(0xFFBDBDBD)
    val PrimaryDisabledText = Color(0xFF757575)

    val SecondaryBackground = Color(0xFFFF7043)
    val SecondaryText = Color(0xFFFFFFFF)

    val OutlineBackground = Color(0x00000000)  // Transparent
    val OutlineBorder = Color(0xFF2196F3)
    val OutlineText = Color(0xFF2196F3)

    val TextButtonText = Color(0xFF2196F3)

    val AddToCartBackground = Color(0xFFFF7043)
    val AddToCartText = Color(0xFFFFFFFF)

    val CheckoutBackground = Color(0xFF2196F3)
    val CheckoutText = Color(0xFFFFFFFF)
}

// =============================================================================
// SKELETON/SHIMMER COLORS
// =============================================================================

object ShimmerColors {
    val Base = Color(0xFFE0E0E0)
    val Highlight = Color(0xFFF5F5F5)
    val DarkBase = Color(0xFF424242)
    val DarkHighlight = Color(0xFF616161)
}

// =============================================================================
// LEGACY COMPATIBILITY (for existing code)
// =============================================================================

val Accent = Secondary
val AccentDark = SecondaryDark
val Border = Outline
val TextOnPrimaryLegacy = TextOnPrimary

// Material default compatibility
val Purple80 = Color(0xFFD0BCFF)
val PurpleGrey80 = Color(0xFFCCC2DC)
val Pink80 = Color(0xFFEFB8C8)
val Purple40 = Primary
val PurpleGrey40 = TextSecondary
val Pink40 = Secondary
