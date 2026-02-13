package com.example.fitpro.data.network.dto.authenticationDto

data class RegisterRequestDto(
    val name: String,
    val email: String,
    val password: String,
    val phoneNumber: String
)
