package com.example.fitpro.data.network.dto.productDto

data class ProductImages(
    val id: String,
    val imageUrl: String?,
    val thumbnailUrl: String?,
    val imageType: ImageType?,
    val altText: String?,
    val isPrimary: Boolean?,
    val sortOrder: Int?
)

enum class ImageType{
    FRONT,
    BACK,
    NUTRITION_LABEL,
    LIFESTYLE,
    PACKAGING
}