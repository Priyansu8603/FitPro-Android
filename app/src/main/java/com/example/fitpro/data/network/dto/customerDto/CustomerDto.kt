package com.example.fitpro.data.network.dto.customerDto

// CustomerDto.kt
data class CustomerDto(
    val id: String,
    val name: String,
    val email: String,
    val phoneNumber: String,
    val isMobileVerified: Boolean,
    val isEmailVerified: Boolean,
    val status: String,
    val createdAt: String
)

