package com.example.fitpro.ui.auth

data class LoginUiState(
    val emailError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false
)
