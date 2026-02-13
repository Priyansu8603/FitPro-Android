package com.example.fitpro.data.network.dto.authenticationDto

data class RegisterResponseDto(
    val customerId: String,
    val message: String,
    val email: String,
    val phoneNumber: String,
    val otpSent: Boolean,
    val nextStep: String
)
