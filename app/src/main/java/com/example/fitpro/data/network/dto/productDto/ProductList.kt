package com.example.fitpro.data.network.dto.productDto

import java.math.BigDecimal

data class ProductList(
    val id: String,
    val sku: String?,
    val name: String,
    val slug: String,
    val shortDescription: String?,
    val mrp: String?,
    val sellingPrice: String?,
    val discountPercent: BigDecimal?,
    val primaryImage: String?,
    val brandName: String?,
    val brandSlug: String?,
    val categoryName: String?,
    val categorySlug: String?,
    val avgRating: String?,
    val reviewCount: Int?,
    val isInStock: Boolean?,
    val isFeatured: Boolean?,
    val isBestseller: Boolean?,
    val isNew: Boolean?
)
