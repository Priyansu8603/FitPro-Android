package com.example.fitpro.navigation

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object ProductSearch : Screen("product_search")
    object ProductDetail : Screen("product_detail/{productId}") {
        fun createRoute(productId: String) = "product_detail/$productId"
    }
    object Cart : Screen("cart")
    object Checkout : Screen("checkout")
    object Orders : Screen("orders")
    object OrderDetail : Screen("order_detail/{orderId}") {
        fun createRoute(orderId: String) = "order_detail/$orderId"
    }
    object OrderTracking : Screen("order_tracking/{orderId}") {
        fun createRoute(orderId: String) = "order_tracking/$orderId"
    }
    object Profile : Screen("profile")
    object UpdateProfile : Screen("update_profile")
    object Explore : Screen("explore")

    object Categories : Screen("categories/{categoryId}") {
        fun createRoute(categoryId: String) = "categories/$categoryId"
    }

    object BestSellers : Screen("best_sellers")
    object Featured : Screen("featured")
    object HealthGoals : Screen("health_goals")
    object Notifications : Screen("notifications")
    object PrescriptionUpload : Screen("prescription_upload")
    object Scan : Screen("scan_qr")
}

