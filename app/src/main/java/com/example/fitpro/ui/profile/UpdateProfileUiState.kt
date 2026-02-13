package com.example.fitpro.ui.profile

import android.net.Uri


data class UpdateProfileUiState(
    val fullName: String = "",
    val dob: String = "",
    val gender: Gender = Gender.MALE,
    val profileImageUri: Uri? = null,
    val preferredLanguage: String = "English"
)

enum class Gender {
    MALE, FEMALE, OTHERS
}

