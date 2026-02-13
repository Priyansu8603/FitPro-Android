package com.example.fitpro.navigation

import android.util.Log
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.fitpro.ui.BestSellers.BestSellerScreen
import com.example.fitpro.ui.healthGoals.HealthGoalsScreen
import com.example.fitpro.ui.cart.CartScreen
import com.example.fitpro.ui.cart.CheckoutScreen
import com.example.fitpro.ui.catalog.ProductDetailScreen
import com.example.fitpro.ui.catalog.ProductSearchScreen
import com.example.fitpro.ui.category.CategoryScreen
import com.example.fitpro.ui.category.ExploreScreen
import com.example.fitpro.ui.featured.FeaturedScreen
import com.example.fitpro.ui.home.HomeScreen
import com.example.fitpro.ui.home.HomeUiEvent
import com.example.fitpro.ui.home.SeeAllType
import com.example.fitpro.ui.orders.OrdersScreen
import com.example.fitpro.ui.orders.OrdersTracking
import com.example.fitpro.ui.profile.ProfileScreen
import com.example.fitpro.ui.profile.ProfileUiEvent
import com.example.fitpro.ui.profile.UpdateProfileScreen
import com.example.fitpro.ui.scanQR.ScanQR

@Composable
fun AppNavigation(
    navController: NavHostController,
    paddingValues: PaddingValues
) {

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {


        composable(Screen.Home.route) {
            HomeScreen(
                modifier = Modifier.padding(paddingValues),
                onProfileClick = { navController.navigate(Screen.Profile.route) },
                onSearchClick =  { navController.navigate(Screen.ProductSearch.route)}
            ){ event->
                when (event) {

                    is HomeUiEvent.NavigateFromAd -> {
                        navController.navigate(
                            "webview?url=${event.bannerUrl}"
                        )
                    }

                    is HomeUiEvent.NavigateToSeeAll -> {
                        Log.d("HomeUiEvent", "${event.type}")
                        when (event.type) {
                            SeeAllType.BEST_SELLERS ->
                                navController.navigate(Screen.BestSellers.route)

                            SeeAllType.FEATURED ->
                                navController.navigate(Screen.Featured.route)

                            SeeAllType.HEALTH_GOALS ->
                                navController.navigate(Screen.HealthGoals.route)

                            SeeAllType.CATEGORIES ->
                                navController.navigate(Screen.Explore.route)
                        }
                    }
                    is HomeUiEvent.NavigateToProductDetails -> {
                        navController.navigate(
                            Screen.ProductDetail.createRoute(event.productId)
                        )
                    }

                    is HomeUiEvent.NavigateToCategory -> {
                        navController.navigate( Screen.Categories.createRoute(event.categoryId) )
                    }

                    else -> {}
                }
            }
        }

        composable(Screen.Cart.route) {
            CartScreen(
                onCheckoutClick = { navController.navigate(Screen.Checkout.route) }
            )
            {
                navController.popBackStack()
            }
        }

        composable(Screen.Orders.route) {
            OrdersScreen(
                modifier = Modifier.padding(paddingValues),
                onOrderClick = { orderId ->
                    navController.navigate(Screen.OrderDetail.createRoute(orderId))
                }
            )
        }

        composable(Screen.Profile.route) {
            ProfileScreen(
                modifier = Modifier.padding(paddingValues),
                onNavigate = {event->
                    when (event) {
                        ProfileUiEvent.NavigateToOrders ->
                            navController.navigate(Screen.Orders.route)

                        ProfileUiEvent.NavigateToEditProfile ->
                            navController.navigate(Screen.UpdateProfile.route)

                        ProfileUiEvent.NavigateToSettings ->
                            navController.navigate(Screen.Checkout.route)

                        ProfileUiEvent.NavigateToHelp ->
                            navController.navigate(Screen.Cart.route)

                    }
                },
                onBackClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(Screen.ProductSearch.route){
            ProductSearchScreen(
                modifier = Modifier.padding(paddingValues),
                ) { }
        }

        composable(Screen.UpdateProfile.route){
            UpdateProfileScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = {navController.popBackStack()}
            ) {

            }
        }

        composable(Screen.Explore.route){
            ExploreScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = {navController.popBackStack()},
                onCategoryClick = {},
                onBrandClick = {}
            )
        }

        composable(
            route = Screen.Categories.route,
            arguments = listOf(
                navArgument("categoryId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val categoryId = backStackEntry.arguments?.getString("categoryId")
                ?: return@composable

            CategoryScreen (
                modifier = Modifier.padding(paddingValues),
                onBackClick = { navController.popBackStack()},
                categoryId = categoryId
            ){
                navController.navigate(
                    Screen.ProductDetail.createRoute(it)
                )
            }
        }


        composable(
            route = Screen.ProductDetail.route,
            arguments = listOf(
                navArgument("productId") {
                    type = NavType.StringType
                }
            )
        ) { backStackEntry ->

            val productId = backStackEntry.arguments?.getString("productId")
                ?: return@composable

            ProductDetailScreen(
                modifier = Modifier.padding(paddingValues),
                productId = productId,
                onNavigateBack = { navController.popBackStack() }
            ){
                navController.navigate(Screen.Cart.route)
            }
        }

        composable(Screen.BestSellers.route) {
            BestSellerScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = { navController.popBackStack() }
            ){productId->
                navController.navigate(
                    Screen.ProductDetail.createRoute(productId)
                )
            }
        }

        composable(Screen.Featured.route) {
            FeaturedScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = { navController.popBackStack() }
            ){
                navController.navigate(
                    Screen.ProductDetail.createRoute(it)
                )
            }
        }

        composable(Screen.HealthGoals.route) {
            HealthGoalsScreen(
                modifier = Modifier.padding(paddingValues),
                onBackClick = { navController.popBackStack() }
            )
        }

        composable(Screen.Checkout.route){
            CheckoutScreen(
                onConfirmOrder = {
                    navController.navigate(Screen.OrderTracking.route)
                }
            ) {
                navController.popBackStack()
            }
        }

        composable(Screen.OrderTracking.route) {
            OrdersTracking (
                modifier = Modifier.padding(paddingValues),
                onNavigateBack = { navController.popBackStack() }
            )
        }

        composable(Screen.Scan.route) {
            ScanQR(
                modifier = Modifier.padding(paddingValues),
                onNavigateBack = { navController.popBackStack() }
            )
        }

    }
}
