package com.example.fitpro.ui.main

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.QrCodeScanner
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.fitpro.navigation.Screen

sealed class BottomNavItem(
    val route: String,
    val title: String,
    val icon: ImageVector,

    ) {
    object Home : BottomNavItem(
        Screen.Home.route,
        "Home",
        Icons.Default.Home
    )

    object Categories : BottomNavItem(
        Screen.Explore.route,
        "Explore",
        Icons.Default.GridView
    )
//
//    object Wishlist : BottomNavItem(
//        Screen.Wishlist.route,
//        "Wishlist",
//        Icons.Default.FavoriteBorder
//    )

    object Cart : BottomNavItem(
        Screen.Cart.route,
        "Cart",
        Icons.Default.ShoppingCart
    )

    object Scan: BottomNavItem(
        Screen.Scan.route,
        "Scan QR",
        Icons.Default.QrCodeScanner
    )
}