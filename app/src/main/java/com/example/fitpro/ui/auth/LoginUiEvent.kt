package com.example.fitpro.ui.auth

sealed interface LoginUiEvent {
    data object Success : LoginUiEvent
    data class ShowError(val message: String) : LoginUiEvent
}
