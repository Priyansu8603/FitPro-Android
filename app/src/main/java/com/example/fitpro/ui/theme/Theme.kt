package com.example.fitpro.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

// =============================================================================
// MATERIAL3 COLOR SCHEMES
// =============================================================================

private val LightColorScheme = lightColorScheme(
    primary = Primary,
    onPrimary = OnPrimary,
    primaryContainer = PrimaryLight,
    onPrimaryContainer = PrimaryDark,
    secondary = Secondary,
    onSecondary = OnSecondary,
    secondaryContainer = SecondaryLight,
    onSecondaryContainer = SecondaryDark,
    tertiary = Tertiary,
    onTertiary = OnTertiary,
    tertiaryContainer = TertiaryLight,
    onTertiaryContainer = TertiaryDark,
    error = Error,
    onError = OnError,
    errorContainer = ErrorLight,
    onErrorContainer = ErrorDark,
    background = Background,
    onBackground = OnBackground,
    surface = Surface,
    onSurface = OnSurface,
    surfaceVariant = SurfaceVariant,
    onSurfaceVariant = OnSurfaceVariant,
    outline = Outline,
    outlineVariant = OutlineVariant,
    inverseSurface = DarkSurface,
    inverseOnSurface = DarkOnSurface,
    inversePrimary = PrimaryLight
)

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF90CAF9),
    onPrimary = Color(0xFF003258),
    primaryContainer = Color(0xFF004881),
    onPrimaryContainer = Color(0xFFD1E4FF),
    secondary = Color(0xFFFFAB91),
    onSecondary = Color(0xFF5F1500),
    secondaryContainer = Color(0xFF862200),
    onSecondaryContainer = Color(0xFFFFDBD0),
    tertiary = Color(0xFFB39DDB),
    onTertiary = Color(0xFF381E72),
    tertiaryContainer = Color(0xFF4F378B),
    onTertiaryContainer = Color(0xFFEADDFF),
    error = Color(0xFFFFB4AB),
    onError = Color(0xFF690005),
    errorContainer = Color(0xFF93000A),
    onErrorContainer = Color(0xFFFFDAD6),
    background = DarkBackground,
    onBackground = DarkOnBackground,
    surface = DarkSurface,
    onSurface = DarkOnSurface,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = DarkOnSurfaceVariant,
    outline = DarkOutline,
    outlineVariant = DarkOutlineVariant,
    inverseSurface = Surface,
    inverseOnSurface = OnSurface,
    inversePrimary = Primary
)

// =============================================================================
// EXTENDED COLORS (colors not in Material3 scheme)
// =============================================================================

@Immutable
data class ExtendedColors(
    // Success/Warning/Info semantic colors
    val success: Color,
    val successContainer: Color,
    val onSuccess: Color,
    val warning: Color,
    val warningContainer: Color,
    val onWarning: Color,
    val info: Color,

    // Text colors
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val textDisabled: Color,
    val textLink: Color,

    // Price colors
    val priceCurrent: Color,
    val priceOriginal: Color,
    val priceDiscount: Color,
    val priceSavings: Color,

    // Rating colors
    val starFilled: Color,
    val starEmpty: Color,

    // Badge colors
    val badgeDiscount: Color,
    val badgeDiscountText: Color,
    val badgeBestseller: Color,
    val badgeBestsellerText: Color,
    val badgeNewArrival: Color,
    val badgeNewArrivalText: Color,

    // Trust badge colors
    val trustGenuine: Color,
    val trustGenuineBg: Color,
    val trustVerified: Color,
    val trustVerifiedBg: Color,

    // Navigation colors
    val bottomNavSelected: Color,
    val bottomNavUnselected: Color,
    val bottomNavIndicator: Color,

    // Card colors
    val cardBackground: Color,
    val cardShadow: Color,

    // Divider
    val divider: Color,

    // Shimmer
    val shimmerBase: Color,
    val shimmerHighlight: Color
)

val LightExtendedColors = ExtendedColors(
    success = Success,
    successContainer = SuccessLight,
    onSuccess = OnSuccess,
    warning = Warning,
    warningContainer = WarningLight,
    onWarning = OnWarning,
    info = Info,

    textPrimary = TextPrimary,
    textSecondary = TextSecondary,
    textTertiary = TextTertiary,
    textDisabled = TextDisabled,
    textLink = TextLink,

    priceCurrent = PriceColors.Current,
    priceOriginal = PriceColors.Original,
    priceDiscount = PriceColors.Discount,
    priceSavings = PriceColors.Savings,

    starFilled = RatingColors.StarFilled,
    starEmpty = RatingColors.StarEmpty,

    badgeDiscount = BadgeColors.Discount,
    badgeDiscountText = BadgeColors.DiscountText,
    badgeBestseller = BadgeColors.Bestseller,
    badgeBestsellerText = BadgeColors.BestsellerText,
    badgeNewArrival = BadgeColors.NewArrival,
    badgeNewArrivalText = BadgeColors.NewArrivalText,

    trustGenuine = TrustColors.GenuineProduct,
    trustGenuineBg = TrustColors.GenuineProductBg,
    trustVerified = TrustColors.Verified,
    trustVerifiedBg = TrustColors.VerifiedBg,

    bottomNavSelected = NavColors.BottomNavSelected,
    bottomNavUnselected = NavColors.BottomNavUnselected,
    bottomNavIndicator = NavColors.BottomNavIndicator,

    cardBackground = CardBackground,
    cardShadow = CardShadow,

    divider = Divider,

    shimmerBase = ShimmerColors.Base,
    shimmerHighlight = ShimmerColors.Highlight
)

val DarkExtendedColors = ExtendedColors(
    success = Color(0xFF81C784),
    successContainer = Color(0xFF1B5E20),
    onSuccess = Color(0xFF003300),
    warning = Color(0xFFFFD54F),
    warningContainer = Color(0xFF5D4200),
    onWarning = Color(0xFF3D2800),
    info = Color(0xFF90CAF9),

    textPrimary = DarkTextPrimary,
    textSecondary = DarkTextSecondary,
    textTertiary = DarkTextTertiary,
    textDisabled = Color(0xFF616161),
    textLink = Color(0xFF90CAF9),

    priceCurrent = PriceColors.DarkCurrent,
    priceOriginal = PriceColors.DarkOriginal,
    priceDiscount = PriceColors.DarkDiscount,
    priceSavings = Color(0xFF81C784),

    starFilled = RatingColors.StarFilled,
    starEmpty = Color(0xFF424242),

    badgeDiscount = Color(0xFFFF8A65),
    badgeDiscountText = Color(0xFF212121),
    badgeBestseller = Color(0xFFFFD54F),
    badgeBestsellerText = Color(0xFF212121),
    badgeNewArrival = Color(0xFFCE93D8),
    badgeNewArrivalText = Color(0xFF212121),

    trustGenuine = Color(0xFF81C784),
    trustGenuineBg = Color(0xFF1B3D1B),
    trustVerified = Color(0xFF90CAF9),
    trustVerifiedBg = Color(0xFF1A3D5C),

    bottomNavSelected = NavColors.DarkBottomNavSelected,
    bottomNavUnselected = NavColors.DarkBottomNavUnselected,
    bottomNavIndicator = Color(0xFF1A3D5C),

    cardBackground = DarkCardBackground,
    cardShadow = Color(0x40000000),

    divider = DarkOutlineVariant,

    shimmerBase = ShimmerColors.DarkBase,
    shimmerHighlight = ShimmerColors.DarkHighlight
)

val LocalExtendedColors = staticCompositionLocalOf { LightExtendedColors }

// =============================================================================
// THEME COMPOSABLE
// =============================================================================

@Composable
fun InstaMedsTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val extendedColors = if (darkTheme) DarkExtendedColors else LightExtendedColors

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = if (darkTheme) {
                DarkSurface.toArgb()
            } else {
                Primary.toArgb()
            }
            window.navigationBarColor = if (darkTheme) {
                DarkSurface.toArgb()
            } else {
                Surface.toArgb()
            }
            WindowCompat.getInsetsController(window, view).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    CompositionLocalProvider(
        LocalExtendedColors provides extendedColors,
        LocalFitProTextStyles provides FitProTextStyles(),
        LocalFitProShapes provides FitProShapes()
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = Typography,
            shapes = Shapes,
            content = content
        )
    }
}

// =============================================================================
// THEME ACCESSORS
// =============================================================================

object FitProTheme {
    val extendedColors: ExtendedColors
        @Composable get() = LocalExtendedColors.current

    val textStyles: FitProTextStyles
        @Composable get() = LocalFitProTextStyles.current

    val shapes: FitProShapes
        @Composable get() = LocalFitProShapes.current
}

// Convenience extension for quick access
val MaterialTheme.extendedColors: ExtendedColors
    @Composable get() = LocalExtendedColors.current
