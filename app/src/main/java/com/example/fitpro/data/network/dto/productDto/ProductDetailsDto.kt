package com.example.fitpro.data.network.dto.productDto

import java.math.BigDecimal


data class ProductDetail(
    val id: String,
    val sku: String?,
    val name: String,
    val slug: String,
    val description: String?,
    val shortDescription: String?,
    val mrp: BigDecimal?,
    val sellingPrice: BigDecimal?,
    val discountPercent: BigDecimal?,
    val gstPercent: String?,

    val category: CategoryDto?,
    val brand: Brand?,
    val healthGoals: List<HealthGoalDto>?,

    val manufacturerName: String?,
    val manufacturerAddress: String?,
    val marketerName: String?,
    val countryOfOrigin: String?,
    val fssaiLicense: String?,

    val form: ProductForm?,
    val flavor: String?,
    val size: String?,
    val sizeUnit: String?,
    val sizeValue: String?,
    val servingSize: String?,
    val servingsPerContainer: Int?,

    val ingredients: String?,
    val nutritionInfo: Map<String, Any>?,
    val directions: String?,
    val warnings: String?,

    val dietaryTags: List<String>?,
    val certifications: List<String>?,

    val isInStock: Boolean?,
    val stockQuantity: Int?,
    val isLowStock: Boolean?,

    val avgRating: Float?,
    val reviewCount: Int?,

    val images: List<String>,

    val estimatedDeliveryDays: Int?,
    val weightGrams: Int?,

    val status: ProductStatus?,

    val isFeatured: Boolean?,
    val isBestseller: Boolean?,
    val isNew: Boolean?,
    val isHero: Boolean?,

    val publishedAt: String?,
    val createdAt: String?
)

enum class ProductStatus{
    DRAFT,
    ACTIVE,
    INACTIVE,
    DISCONTINUED
}

enum class ProductForm{
    POWDER,
    CAPSULE,
    TABLET,
    GUMMY,
    LIQUID,
    SOFTGEL,
    BAR,
    EFFERVESCENT,
    LOZENGE,
    CHEWABLE
}



