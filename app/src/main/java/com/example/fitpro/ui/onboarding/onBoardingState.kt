package com.example.fitpro.ui.onboarding

sealed class OnBoardingState {
    object Loading : OnBoardingState()
    object Completed : OnBoardingState()
    object NotCompleted : OnBoardingState()
}
