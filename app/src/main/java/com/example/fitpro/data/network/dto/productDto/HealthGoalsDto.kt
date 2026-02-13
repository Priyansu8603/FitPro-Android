package com.example.fitpro.data.network.dto.productDto

data class HealthGoalDto(
    val id: String,
    val name: String,
    val slug: String,
    val description: String?,
    val iconUrl: String?,
    val productCount: Int?,
    val sortOrder: Int?
)
