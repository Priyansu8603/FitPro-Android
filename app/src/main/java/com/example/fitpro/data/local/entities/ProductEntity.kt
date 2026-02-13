package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.fitpro.data.network.dto.productDto.ProductForm
import com.example.fitpro.data.network.dto.productDto.ProductStatus
import java.math.BigDecimal

/**
 * Room entity for caching product/supplement data.
 * Supports offline browsing of the catalog.
 */

@Entity(
    tableName = "products",
    indices = [
        Index(value = ["slug"], unique = true),
        Index(value = ["category_id"]),
        Index(value = ["brand_id"])
    ]
)
data class ProductDetailEntity(

    @PrimaryKey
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

    @ColumnInfo(name = "category_id")
    val categoryId: String?,

    @ColumnInfo(name = "brand_id")
    val brandId: String?,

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
    val nutritionInfo: String?, // JSON
    val directions: String?,
    val warnings: String?,

    val dietaryTags: String?, // JSON
    val certifications: String?, // JSON
    val healthGoals: String?, // JSON list of IDs

    val isInStock: Boolean?,
    val stockQuantity: Int?,
    val isLowStock: Boolean?,

    val avgRating: Float?,
    val reviewCount: Int?,

    val images: String, // JSON list

    val estimatedDeliveryDays: Int?,
    val weightGrams: Int?,

    val status: ProductStatus?,

    val isFeatured: Boolean?,
    val isBestseller: Boolean?,
    val isNew: Boolean?,
    val isHero: Boolean?,

    val publishedAt: String?,
    val createdAt: String?,

    val syncedAt: Long = System.currentTimeMillis()
)