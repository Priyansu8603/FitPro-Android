package com.example.fitpro.data.network.dto.profileDto

data class ProfileResponseDto(
    val customerId: String,
    val fullName: String,
    val email: String,
    val mobile: String,
    val emailVerified: Boolean,
    val mobileVerified: Boolean,
    val dob: String?,
    val gender: String?,
    val profileImageUrl: String?,
    val preferredLanguage: String,
    val createdAt: String,
    val updatedAt: String
)
