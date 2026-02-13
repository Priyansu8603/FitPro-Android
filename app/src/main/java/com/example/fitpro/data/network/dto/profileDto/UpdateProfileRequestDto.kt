package com.example.fitpro.data.network.dto.profileDto

data class ProfileUpdateRequest(
    val fullName: String,
    val dob: String,
    val gender: Gender,
    val profileImageUrl: String,
    val preferredLanguage: String
)

enum class Gender {
    MALE,
    FEMALE,
    OTHER
}
