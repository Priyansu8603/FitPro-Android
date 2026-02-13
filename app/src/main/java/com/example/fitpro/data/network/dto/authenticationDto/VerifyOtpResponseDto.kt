package com.example.fitpro.data.network.dto.authenticationDto


data class VerifyOtpResponseDto(
    val message: String,
    val purpose: String,
    val expiresAt: String?,
    val attemptsRemaining: Int?
)

