package com.example.fitpro.data.network.dto.authenticationDto

import com.example.fitpro.data.network.dto.customerDto.CustomerDto


data class LoginResponseDto(
    val accessToken: String,
    val refreshToken: String,
    val tokenType: String,
    val expiresIn: Long,
    val customer: CustomerDto
)
