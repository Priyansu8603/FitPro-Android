package com.example.fitpro.ui.main

import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Color.Companion.DarkGray
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.fitpro.R
import com.example.fitpro.navigation.Screen

@Composable
fun BottomBar(
    navController: NavController
) {
    val items = listOf(
        BottomNavItem.Home,
        BottomNavItem.Categories,
//        BottomNavItem.Wishlist,
        BottomNavItem.Cart,
        BottomNavItem.Scan
    )

    val currentRoute =
        navController.currentBackStackEntryAsState().value
            ?.destination?.route

    Surface(
        color = Color.White,
        tonalElevation = 10.dp,
    ) {
        NavigationBar(
            containerColor = Color.Transparent // IMPORTANT
        ) {
            items.forEach { item ->
                NavigationBarItem(
                    selected = currentRoute == item.route,
                    onClick = {
                        navController.navigate(item.route) {
                            popUpTo(Screen.Home.route) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    },
                    icon = {
                        Icon(item.icon, contentDescription = item.title)
                    },
                    label = { Text(item.title, fontFamily = FontFamily(Font(R.font.poppins_regular))) },
                    colors = NavigationBarItemDefaults.colors(
                        selectedIconColor = MaterialTheme.colorScheme.primary,
                        selectedTextColor = MaterialTheme.colorScheme.primary,
                        unselectedIconColor = DarkGray,
                        unselectedTextColor = DarkGray,
                        indicatorColor = Color.Transparent
                    )
                )
            }
        }
    }
}
