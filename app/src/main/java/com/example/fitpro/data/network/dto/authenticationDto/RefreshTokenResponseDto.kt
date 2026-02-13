package com.example.fitpro.data.network.dto.authenticationDto

data class RefreshTokenResponseDto(
    val accessToken: String,
    val refreshToken: String
)
