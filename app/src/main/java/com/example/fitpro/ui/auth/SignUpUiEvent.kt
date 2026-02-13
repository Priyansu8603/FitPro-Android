package com.example.fitpro.ui.auth

sealed interface SignupUiEvent {
    data object Success : SignupUiEvent
    data class ShowError(val message: String) : SignupUiEvent
}
