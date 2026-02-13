package com.example.fitpro.navigation


sealed class AuthScreen(val route: String) {

    object NextAvailableScreen : AuthScreen("next_screen")

    object OnBoarding : AuthScreen("onboarding")
    object Login : AuthScreen("login")
    object AuthSelection : AuthScreen("auth_selection")
    object Signup : AuthScreen("signup")
    object OtpVerification : AuthScreen("otp_verification/{phoneNumber}") {
        fun createRoute(phoneNumber: String) =
            "otp_verification/$phoneNumber"
    }
}


