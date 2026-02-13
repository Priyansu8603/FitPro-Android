package com.example.fitpro.ui.components

import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.fitpro.ui.theme.*

/**
 * Navigation destinations for bottom navigation.
 */
sealed class FitProNavDestination(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Home : FitProNavDestination(
        route = "home",
        title = "Home",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    )

    object Categories : FitProNavDestination(
        route = "categories",
        title = "Categories",
        selectedIcon = Icons.Filled.GridView,
        unselectedIcon = Icons.Outlined.GridView
    )

    object Search : FitProNavDestination(
        route = "search",
        title = "Search",
        selectedIcon = Icons.Filled.Search,
        unselectedIcon = Icons.Outlined.Search
    )

    object Cart : FitProNavDestination(
        route = "cart",
        title = "Cart",
        selectedIcon = Icons.Filled.ShoppingCart,
        unselectedIcon = Icons.Outlined.ShoppingCart
    )

    object Profile : FitProNavDestination(
        route = "profile",
        title = "Profile",
        selectedIcon = Icons.Filled.Person,
        unselectedIcon = Icons.Outlined.Person
    )

    companion object {
        val all = listOf(Home, Categories, Search, Cart, Profile)

        fun fromRoute(route: String?): FitProNavDestination {
            return all.find { it.route == route } ?: Home
        }
    }
}

/**
 * Bottom navigation bar for FitPro app.
 * 5 items: Home, Categories, Search, Cart, Profile
 *
 * @param currentRoute Currently selected route
 * @param onNavigate Callback when navigation item is selected
 * @param modifier Modifier for the component
 * @param cartItemCount Number of items in cart (shows badge if > 0)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitProBottomNavigation(
    currentRoute: String,
    onNavigate: (String) -> Unit,
    modifier: Modifier = Modifier,
    cartItemCount: Int = 0
) {
    NavigationBar(
        modifier = modifier.semantics { contentDescription = "Bottom navigation" },
        containerColor = NavColors.BottomNavBackground,
        tonalElevation = 8.dp
    ) {
        FitProNavDestination.all.forEach { destination ->
            val isSelected = currentRoute == destination.route

            NavigationBarItem(
                selected = isSelected,
                onClick = { onNavigate(destination.route) },
                icon = {
                    val icon = if (isSelected) destination.selectedIcon else destination.unselectedIcon

                    if (destination == FitProNavDestination.Cart && cartItemCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(containerColor = Secondary) {
                                    Text(
                                        text = if (cartItemCount > 9) "9+" else cartItemCount.toString(),
                                        color = OnSecondary
                                    )
                                }
                            }
                        ) {
                            Icon(
                                imageVector = icon,
                                contentDescription = "${destination.title}, $cartItemCount items",
                                modifier = Modifier.size(24.dp)
                            )
                        }
                    } else {
                        Icon(
                            imageVector = icon,
                            contentDescription = destination.title,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                },
                label = {
                    Text(
                        text = destination.title,
                        style = MaterialTheme.typography.labelSmall
                    )
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NavColors.BottomNavSelected,
                    selectedTextColor = NavColors.BottomNavSelected,
                    unselectedIconColor = NavColors.BottomNavUnselected,
                    unselectedTextColor = NavColors.BottomNavUnselected,
                    indicatorColor = NavColors.BottomNavIndicator
                )
            )
        }
    }
}

/**
 * Sealed class for bottom navigation items.
 * Used for backwards compatibility with existing code.
 */
sealed class BottomNavItem(
    val route: String,
    val title: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    object Home : BottomNavItem("home", "Home", Icons.Filled.Home, Icons.Outlined.Home)
    object Categories : BottomNavItem("categories", "Category", Icons.Filled.GridView, Icons.Outlined.GridView)
    object Search : BottomNavItem("search", "Search", Icons.Filled.Search, Icons.Outlined.Search)
    object Cart : BottomNavItem("cart", "Cart", Icons.Filled.ShoppingCart, Icons.Outlined.ShoppingCart)
    object Profile : BottomNavItem("profile", "Profile", Icons.Filled.Person, Icons.Outlined.Person)
}

/**
 * Simplified bottom navigation using BottomNavItem sealed class.
 * Maintained for backwards compatibility with existing code.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomNavBar(
    selectedItem: BottomNavItem,
    cartItemCount: Int = 0,
    onItemSelected: (BottomNavItem) -> Unit
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Categories,
        BottomNavItem.Search,
        BottomNavItem.Cart,
        BottomNavItem.Profile
    )

    NavigationBar(
        containerColor = NavColors.BottomNavBackground,
        tonalElevation = 8.dp
    ) {
        items.forEach { item ->
            val isSelected = selectedItem == item

            NavigationBarItem(
                selected = isSelected,
                onClick = { onItemSelected(item) },
                icon = {
                    val icon = if (isSelected) item.selectedIcon else item.unselectedIcon

                    if (item == BottomNavItem.Cart && cartItemCount > 0) {
                        BadgedBox(
                            badge = {
                                Badge(containerColor = Secondary) {
                                    Text(
                                        text = if (cartItemCount > 9) "9+" else cartItemCount.toString()
                                    )
                                }
                            }
                        ) {
                            Icon(icon, item.title, Modifier.size(24.dp))
                        }
                    } else {
                        Icon(icon, item.title, Modifier.size(24.dp))
                    }
                },
                label = {
                    Text(item.title, style = MaterialTheme.typography.labelSmall)
                },
                colors = NavigationBarItemDefaults.colors(
                    selectedIconColor = NavColors.BottomNavSelected,
                    selectedTextColor = NavColors.BottomNavSelected,
                    unselectedIconColor = NavColors.BottomNavUnselected,
                    unselectedTextColor = NavColors.BottomNavUnselected,
                    indicatorColor = NavColors.BottomNavIndicator
                )
            )
        }
    }
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Bottom Navigation - Home Selected")
@Composable
private fun FitProBottomNavigationHomePreview() {
    InstaMedsTheme {
        FitProBottomNavigation(
            currentRoute = "home",
            onNavigate = {}
        )
    }
}

@Preview(showBackground = true, name = "Bottom Navigation - Cart With Badge")
@Composable
private fun FitProBottomNavigationCartPreview() {
    InstaMedsTheme {
        FitProBottomNavigation(
            currentRoute = "cart",
            onNavigate = {},
            cartItemCount = 3
        )
    }
}

@Preview(showBackground = true, name = "Bottom Navigation - Categories")
@Composable
private fun FitProBottomNavigationCategoriesPreview() {
    InstaMedsTheme {
        FitProBottomNavigation(
            currentRoute = "categories",
            onNavigate = {}
        )
    }
}
