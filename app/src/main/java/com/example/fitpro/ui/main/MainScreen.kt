package com.example.fitpro.ui.main

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.fitpro.navigation.AppNavigation
import com.example.fitpro.navigation.Screen
@Composable
fun MainScreen() {
    val navController = rememberNavController()

    val bottomBarRoutes = listOf(
        Screen.Home.route,
        Screen.Explore.route
    )

    val currentRoute = navController
        .currentBackStackEntryAsState().value
        ?.destination?.route

    Scaffold(
        bottomBar = {
            if (currentRoute in bottomBarRoutes) {
                BottomBar(navController)
            }
        }
    ) { paddingValues ->
        AppNavigation(
            navController = navController,
            paddingValues = paddingValues
        )
    }
}
