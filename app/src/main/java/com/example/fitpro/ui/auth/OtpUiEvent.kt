package com.example.fitpro.ui.auth

sealed interface OtpUiEvent {
    data object Success : OtpUiEvent
    data class ShowError(val message: String) : OtpUiEvent
}
