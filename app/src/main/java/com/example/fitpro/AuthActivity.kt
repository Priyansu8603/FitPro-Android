package com.example.fitpro

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.collectAsState
import androidx.core.splashscreen.SplashScreen.Companion.installSplashScreen
import androidx.hilt.navigation.compose.hiltViewModel
import com.example.fitpro.navigation.AuthNavigation
import com.example.fitpro.ui.onboarding.OnBoardingState
import com.example.fitpro.ui.theme.InstaMedsTheme
import com.example.fitpro.viewmodel.AuthViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class AuthActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        val splashScreen = installSplashScreen()
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            InstaMedsTheme {

                val authViewModel: AuthViewModel = hiltViewModel()
                val onBoardingState =
                    authViewModel.onBoardingState.collectAsState().value

                splashScreen.setKeepOnScreenCondition {
                    onBoardingState is OnBoardingState.Loading
                }

                AuthNavigation(
                    authViewModel = authViewModel,
                    onAuthSuccess = {
                        startActivity(
                            Intent(this@AuthActivity, MainActivity::class.java)
                        )
                        finish()
                    },
                    onBackPress = {
                        finish()
                    }
                )
            }
        }
    }
}

