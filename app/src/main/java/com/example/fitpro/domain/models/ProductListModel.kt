package com.example.fitpro.domain.models


data class ProductListModel(
    val id: String,
    val sku: String?,
    val name: String,
    val slug: String,
    val shortDescription: String,
    val mrp: Double,
    val sellingPrice: Double,
    val discountPercent: Double,
    val primaryImage: String?,
    val brandName: String?,
    val brandSlug: String?,
    val categoryName: String?,
    val categorySlug: String?,
    val avgRating: Double,
    val reviewCount: Int,
    val isInStock: Boolean,
    val isFeatured: Boolean,
    val isBestseller: Boolean,
    val isNew: Boolean
)