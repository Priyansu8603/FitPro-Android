package com.example.fitpro.ui.profile
import com.example.fitpro.data.network.dto.profileDto.ProfileResponseDto


data class ProfileUiState(
    val isLoading: Boolean = false,
    val profile: ProfileResponseDto? = null,
    val errorMessage: String? = null
)
