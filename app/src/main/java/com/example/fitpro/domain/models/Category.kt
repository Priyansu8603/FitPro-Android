package com.example.fitpro.domain.models

data class Category(
    val id: String,
    val name: String,
    val slug: String,
    val description: String,
    val imageUrl: String,
    val iconUrl: String,
    val parentId: String?,
    val level: Int,
    val path: String,
    val productCount: Int,
    val sortOrder: Int,
    val children: List<Category> = emptyList()
)

