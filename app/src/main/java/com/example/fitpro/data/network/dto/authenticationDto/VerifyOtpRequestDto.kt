package com.example.fitpro.data.network.dto.authenticationDto

data class VerifyOtpRequestDto(
    val phoneNumber: String,
    val otpCode: String,
    val purpose: String // REGISTRATION
)

