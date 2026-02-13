package com.example.fitpro.ui.auth

data class SignupUiState(
    val nameError: String? = null,
    val emailError: String? = null,
    val phoneError: String? = null,
    val passwordError: String? = null,
    val isLoading: Boolean = false
)

