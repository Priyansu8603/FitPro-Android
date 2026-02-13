package com.example.fitpro.data.network.dto.authenticationDto

data class LoginRequestDto(
    val email: String? = null,
    val password: String? = null,
    val mobile: String? = null,
    val otp: String? = null
)

