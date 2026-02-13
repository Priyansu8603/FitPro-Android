package com.example.fitpro.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.fitpro.ui.theme.*

/**
 * Home screen app bar with menu, title, search, and notification icons.
 *
 * @param onMenuClick Callback when hamburger menu is tapped
 * @param onSearchClick Callback when search icon is tapped
 * @param onNotificationClick Callback when notification bell is tapped
 * @param modifier Modifier for the component
 * @param notificationCount Badge count for notifications (0 = no badge)
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitProHomeAppBar(
    onMenuClick: () -> Unit,
    onSearchClick: () -> Unit,
    onNotificationClick: () -> Unit,
    modifier: Modifier = Modifier,
    notificationCount: Int = 0
) {
    TopAppBar(
        modifier = modifier.semantics { contentDescription = "Home app bar" },
        title = {
            Text(
                text = "Home",
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        },
        navigationIcon = {
            IconButton(onClick = onMenuClick) {
                Icon(
                    imageVector = Icons.Default.Menu,
                    contentDescription = "Open menu",
                    tint = TextPrimary
                )
            }
        },
        actions = {
            IconButton(onClick = onSearchClick) {
                Icon(
                    imageVector = Icons.Default.Search,
                    contentDescription = "Search",
                    tint = TextPrimary
                )
            }
            IconButton(onClick = onNotificationClick) {
                if (notificationCount > 0) {
                    BadgedBox(
                        badge = {
                            Badge(
                                containerColor = Error
                            ) {
                                Text(
                                    text = if (notificationCount > 9) "9+" else notificationCount.toString(),
                                    color = OnError
                                )
                            }
                        }
                    ) {
                        Icon(
                            imageVector = Icons.Default.Notifications,
                            contentDescription = "Notifications, $notificationCount new",
                            tint = TextPrimary
                        )
                    }
                } else {
                    Icon(
                        imageVector = Icons.Default.Notifications,
                        contentDescription = "Notifications",
                        tint = TextPrimary
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Surface
        )
    )
}

/**
 * Standard screen app bar with back button and title.
 *
 * @param title Screen title
 * @param onBackClick Callback when back arrow is tapped
 * @param modifier Modifier for the component
 * @param actions Optional action buttons for the right side
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitProScreenAppBar(
    title: String,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    actions: @Composable RowScope.() -> Unit = {}
) {
    TopAppBar(
        modifier = modifier.semantics { contentDescription = "$title screen" },
        title = {
            Text(
                text = title,
                fontSize = 20.sp,
                fontWeight = FontWeight.Medium,
                color = TextPrimary
            )
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Go back",
                    tint = TextPrimary
                )
            }
        },
        actions = actions,
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Surface
        )
    )
}

/**
 * Search screen app bar with search input field.
 *
 * @param query Current search query
 * @param onQueryChange Callback when query changes
 * @param onBackClick Callback when back arrow is tapped
 * @param onClearClick Callback when clear X is tapped
 * @param modifier Modifier for the component
 * @param placeholder Placeholder text for empty search field
 * @param autoFocus Whether to auto-focus the search field
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitProSearchAppBar(
    query: String,
    onQueryChange: (String) -> Unit,
    onBackClick: () -> Unit,
    onClearClick: () -> Unit,
    modifier: Modifier = Modifier,
    placeholder: String = "Search supplements...",
    autoFocus: Boolean = true
) {
    val focusRequester = remember { FocusRequester() }

    LaunchedEffect(autoFocus) {
        if (autoFocus) {
            focusRequester.requestFocus()
        }
    }

    TopAppBar(
        modifier = modifier.semantics { contentDescription = "Search screen" },
        title = {
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(40.dp)
                    .background(SurfaceVariant, RoundedCornerShape(8.dp))
                    .padding(horizontal = 12.dp),
                contentAlignment = Alignment.CenterStart
            ) {
                if (query.isEmpty()) {
                    Text(
                        text = placeholder,
                        color = TextTertiary,
                        fontSize = 16.sp
                    )
                }
                BasicTextField(
                    value = query,
                    onValueChange = onQueryChange,
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(focusRequester),
                    textStyle = TextStyle(
                        color = TextPrimary,
                        fontSize = 16.sp
                    ),
                    singleLine = true,
                    cursorBrush = SolidColor(Primary)
                )
            }
        },
        navigationIcon = {
            IconButton(onClick = onBackClick) {
                Icon(
                    imageVector = Icons.Default.ArrowBack,
                    contentDescription = "Go back",
                    tint = TextPrimary
                )
            }
        },
        actions = {
            if (query.isNotEmpty()) {
                IconButton(onClick = onClearClick) {
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Clear search",
                        tint = TextSecondary
                    )
                }
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = Surface
        )
    )
}

/**
 * App bar with cart icon and count badge.
 *
 * @param title Screen title
 * @param onBackClick Callback when back arrow is tapped
 * @param onCartClick Callback when cart icon is tapped
 * @param cartItemCount Number of items in cart
 * @param modifier Modifier for the component
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun FitProAppBarWithCart(
    title: String,
    onBackClick: () -> Unit,
    onCartClick: () -> Unit,
    cartItemCount: Int = 0,
    modifier: Modifier = Modifier
) {
    FitProScreenAppBar(
        title = title,
        onBackClick = onBackClick,
        modifier = modifier,
        actions = {
            IconButton(onClick = onCartClick) {
                if (cartItemCount > 0) {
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
                            imageVector = Icons.Default.ShoppingCart,
                            contentDescription = "Cart, $cartItemCount items",
                            tint = TextPrimary
                        )
                    }
                } else {
                    Icon(
                        imageVector = Icons.Default.ShoppingCart,
                        contentDescription = "Cart",
                        tint = TextPrimary
                    )
                }
            }
        }
    )
}

// =============================================================================
// PREVIEWS
// =============================================================================

@Preview(showBackground = true, name = "Home App Bar")
@Composable
private fun FitProHomeAppBarPreview() {
    InstaMedsTheme {
        FitProHomeAppBar(
            onMenuClick = {},
            onSearchClick = {},
            onNotificationClick = {},
            notificationCount = 3
        )
    }
}

@Preview(showBackground = true, name = "Screen App Bar")
@Composable
private fun FitProScreenAppBarPreview() {
    InstaMedsTheme {
        FitProScreenAppBar(
            title = "Categories",
            onBackClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Search App Bar - Empty")
@Composable
private fun FitProSearchAppBarEmptyPreview() {
    InstaMedsTheme {
        FitProSearchAppBar(
            query = "",
            onQueryChange = {},
            onBackClick = {},
            onClearClick = {},
            autoFocus = false
        )
    }
}

@Preview(showBackground = true, name = "Search App Bar - With Query")
@Composable
private fun FitProSearchAppBarWithQueryPreview() {
    InstaMedsTheme {
        FitProSearchAppBar(
            query = "whey protein",
            onQueryChange = {},
            onBackClick = {},
            onClearClick = {},
            autoFocus = false
        )
    }
}

@Preview(showBackground = true, name = "App Bar With Cart")
@Composable
private fun FitProAppBarWithCartPreview() {
    InstaMedsTheme {
        FitProAppBarWithCart(
            title = "Products",
            onBackClick = {},
            onCartClick = {},
            cartItemCount = 5
        )
    }
}
