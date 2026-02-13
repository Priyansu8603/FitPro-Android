package com.example.fitpro.domain.models

data class HealthGoal(
    val id: String,
    val name: String,
    val slug: String,
    val description: String,
    val iconUrl: String,
    val productCount: Int,
    val sortOrder: Int
)
