package com.example.fitpro.navigation

import android.content.Intent
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.fitpro.MainActivity
import com.example.fitpro.ui.auth.AuthSelectionScreen
import com.example.fitpro.ui.auth.CreateAccountScreen
import com.example.fitpro.ui.auth.LoginScreen
import com.example.fitpro.ui.auth.OtpVerificationScreen
import com.example.fitpro.ui.onboarding.OnBoardingScreen
import com.example.fitpro.ui.onboarding.OnBoardingState
import com.example.fitpro.viewmodel.AuthViewModel

@Composable
fun AuthNavigation(
    authViewModel: AuthViewModel,
    onAuthSuccess: () -> Unit,
    onBackPress: () -> Unit
) {
    val navController = rememberNavController()

    val onBoardingState = authViewModel.onBoardingState.collectAsState().value
    val isLoggedIn = authViewModel.isLoggedIn.collectAsState().value

    NavHost(
        navController = navController,
        startDestination = AuthScreen.NextAvailableScreen.route
    ) {

        composable(AuthScreen.NextAvailableScreen.route) {

            LaunchedEffect(onBoardingState, isLoggedIn) {

                when (onBoardingState) {

                    OnBoardingState.Loading -> Unit

                    OnBoardingState.NotCompleted -> {
                        navController.navigate(AuthScreen.OnBoarding.route) {
                            popUpTo(AuthScreen.NextAvailableScreen.route) { inclusive = true }
                        }
                    }

                    OnBoardingState.Completed -> {
                        if (isLoggedIn) {
                            onAuthSuccess()
                        } else {
                            navController.navigate(AuthScreen.AuthSelection.route) {
                                popUpTo(AuthScreen.NextAvailableScreen.route) {
                                    inclusive = true
                                }
                            }
                        }
                    }
                }
            }
        }

        composable(AuthScreen.OnBoarding.route) {
            OnBoardingScreen(authViewModel) {
                authViewModel.setOnBoardingCompleted(true)
                navController.navigate(AuthScreen.AuthSelection.route){
                    popUpTo(AuthScreen.OnBoarding.route) { inclusive = true }
                }
            }
        }

        composable(AuthScreen.AuthSelection.route) {
            AuthSelectionScreen(
                onLoginClick = {
                    navController.navigate(AuthScreen.Login.route)
                },
                onSignUpClick = {
                    navController.navigate(AuthScreen.Signup.route)
                },
                onBackPress = {
                    onBackPress()
                }
            )
        }

        composable(AuthScreen.Login.route) {
            LoginScreen(
                authViewModel = authViewModel,
                onLoginSuccess = {
                    onAuthSuccess()
                },
                onSignupClick = {
                    navController.navigate(AuthScreen.Signup.route)
                }
            )
        }

        composable(AuthScreen.Signup.route) {
            CreateAccountScreen(
                authViewModel,
                onSignUpSuccess = {phoneNumber->
                    navController.navigate(
                        AuthScreen.OtpVerification.createRoute(phoneNumber)
                    )
                }) {
                navController.navigate(AuthScreen.Login.route)
            }
        }

        composable(
            AuthScreen.OtpVerification.route,
            arguments = listOf(
                navArgument("phoneNumber") {
                    type = NavType.StringType
                }
            )
        ) {backStackEntry->

            val context = androidx.compose.ui.platform.LocalContext.current
            val activity = context as? android.app.Activity

            val phoneNumber =
                backStackEntry.arguments?.getString("phoneNumber") ?: ""
            OtpVerificationScreen(
                phoneNumber = phoneNumber,
                onOtpVerified = {
                    navController.navigate(AuthScreen.Login.route) {
                        popUpTo(0)
                    }
                    val intent = Intent(context, MainActivity::class.java).apply {
                        flags = Intent.FLAG_ACTIVITY_NEW_TASK or
                                Intent.FLAG_ACTIVITY_CLEAR_TASK
                    }
                    context.startActivity(intent)
                    activity?.finish()
                }
            ) {

            }
        }
    }
}


