package com.example.fitpro.ui.theme

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.AddShoppingCart
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Cancel
import androidx.compose.material.icons.filled.Category
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Error
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FilterList
import androidx.compose.material.icons.filled.FitnessCenter
import androidx.compose.material.icons.filled.HealthAndSafety
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.KeyboardArrowDown
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowUp
import androidx.compose.material.icons.filled.List
import androidx.compose.material.icons.filled.LocalFireDepartment
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.Payment
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Phone
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material.icons.filled.Star
import androidx.compose.material.icons.filled.StarBorder
import androidx.compose.material.icons.filled.StarHalf
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material.icons.filled.Visibility
import androidx.compose.material.icons.filled.VisibilityOff
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material.icons.outlined.ArrowBack
import androidx.compose.material.icons.outlined.Category
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Person
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

/**
 * Centralized icon definitions for the FitPro/InstaMeds app.
 * Using Material Icons for consistency with Material3 design.
 */
object FitProIcons {

    // ==========================================================================
    // NAVIGATION - Bottom Nav & App Bar
    // ==========================================================================

    val Home: ImageVector = Icons.Filled.Home
    val HomeOutlined: ImageVector = Icons.Outlined.Home

    val Categories: ImageVector = Icons.Filled.Category
    val CategoriesOutlined: ImageVector = Icons.Outlined.Category

    val Cart: ImageVector = Icons.Filled.ShoppingCart
    val CartOutlined: ImageVector = Icons.Outlined.ShoppingCart

    val Profile: ImageVector = Icons.Filled.Person
    val ProfileOutlined: ImageVector = Icons.Outlined.Person

    val Search: ImageVector = Icons.Filled.Search
    val SearchOutlined: ImageVector = Icons.Outlined.Search

    val Menu: ImageVector = Icons.Filled.Menu
    val Back: ImageVector = Icons.Filled.ArrowBack
    val BackOutlined: ImageVector = Icons.Outlined.ArrowBack
    val Close: ImageVector = Icons.Filled.Close
    val Clear: ImageVector = Icons.Filled.Clear

    // ==========================================================================
    // ACTIONS - Common user actions
    // ==========================================================================

    val AddToCart: ImageVector = Icons.Filled.AddShoppingCart
    val Add: ImageVector = Icons.Filled.Add
    val Remove: ImageVector = Icons.Filled.Remove
    val Delete: ImageVector = Icons.Filled.Delete
    val Edit: ImageVector = Icons.Filled.Edit
    val Share: ImageVector = Icons.Filled.Share
    val Filter: ImageVector = Icons.Filled.FilterList

    val Favorite: ImageVector = Icons.Filled.Favorite
    val FavoriteOutlined: ImageVector = Icons.Filled.FavoriteBorder
    val FavoriteBorder: ImageVector = Icons.Outlined.FavoriteBorder

    // ==========================================================================
    // ARROWS & NAVIGATION INDICATORS
    // ==========================================================================

    val ArrowRight: ImageVector = Icons.Filled.KeyboardArrowRight
    val ArrowDown: ImageVector = Icons.Filled.KeyboardArrowDown
    val ArrowUp: ImageVector = Icons.Filled.KeyboardArrowUp

    // ==========================================================================
    // RATINGS & REVIEWS
    // ==========================================================================

    val StarFilled: ImageVector = Icons.Filled.Star
    val StarHalf: ImageVector = Icons.Filled.StarHalf
    val StarEmpty: ImageVector = Icons.Filled.StarBorder

    // ==========================================================================
    // STATUS & FEEDBACK
    // ==========================================================================

    val Check: ImageVector = Icons.Filled.Check
    val CheckCircle: ImageVector = Icons.Filled.CheckCircle
    val Error: ImageVector = Icons.Filled.Error
    val Warning: ImageVector = Icons.Filled.Warning
    val Info: ImageVector = Icons.Filled.Info
    val Cancel: ImageVector = Icons.Filled.Cancel
    val Verified: ImageVector = Icons.Filled.Verified

    // ==========================================================================
    // ACCOUNT & SETTINGS
    // ==========================================================================

    val Settings: ImageVector = Icons.Filled.Settings
    val SettingsOutlined: ImageVector = Icons.Outlined.Settings
    val Notifications: ImageVector = Icons.Filled.Notifications
    val NotificationsOutlined: ImageVector = Icons.Outlined.Notifications
    val Logout: ImageVector = Icons.Filled.ExitToApp
    val Lock: ImageVector = Icons.Filled.Lock

    // ==========================================================================
    // FORM & INPUT
    // ==========================================================================

    val Email: ImageVector = Icons.Filled.Email
    val Phone: ImageVector = Icons.Filled.Phone
    val Visibility: ImageVector = Icons.Filled.Visibility
    val VisibilityOff: ImageVector = Icons.Filled.VisibilityOff

    // ==========================================================================
    // LOCATION & SHIPPING
    // ==========================================================================

    val Location: ImageVector = Icons.Filled.LocationOn
    val Shipping: ImageVector = Icons.Filled.LocalShipping

    // ==========================================================================
    // PAYMENT & ORDERS
    // ==========================================================================

    val Payment: ImageVector = Icons.Filled.Payment
    val Orders: ImageVector = Icons.Filled.List
    val Offer: ImageVector = Icons.Filled.LocalOffer

    // ==========================================================================
    // HEALTH & FITNESS (Supplement-specific)
    // ==========================================================================

    val Fitness: ImageVector = Icons.Filled.FitnessCenter
    val Health: ImageVector = Icons.Filled.HealthAndSafety
    val Energy: ImageVector = Icons.Filled.LocalFireDepartment
}

/**
 * Extension function to get the appropriate icon based on selection state.
 * Useful for bottom navigation items.
 */
fun getNavIcon(selected: Boolean, filledIcon: ImageVector, outlinedIcon: ImageVector): ImageVector {
    return if (selected) filledIcon else outlinedIcon
}
