package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import com.example.fitpro.data.network.dto.productDto.Brand
import com.example.fitpro.data.network.dto.productDto.TrustTier

/**
 * Room entity for caching brand data.
 */
@Entity(
    tableName = "brands",
    indices = [
        Index(value = ["slug"], unique = true),
        Index(value = ["trust_tier"]),
        Index(value = ["is_featured"])
    ]
)
data class BrandEntity(
    @PrimaryKey
    @ColumnInfo(name = "id")
    val id: String,

    @ColumnInfo(name = "name")
    val name: String,

    @ColumnInfo(name = "slug")
    val slug: String,

    @ColumnInfo(name = "logo_url")
    val logoUrl: String?,

    @ColumnInfo(name = "banner_url")
    val bannerUrl: String?,

    @ColumnInfo(name = "description")
    val description: String?,

    @ColumnInfo(name = "website")
    val website: String?,

    @ColumnInfo(name = "trust_tier")
    val trustTier: String?,  // TrustTier enum name

    @ColumnInfo(name = "why_we_carry")
    val whyWeCarry: String?,

    @ColumnInfo(name = "ideal_for")
    val idealFor: String?,

    @ColumnInfo(name = "quality_tradeoffs")
    val qualityTradeoffs: String?,

    @ColumnInfo(name = "is_verified")
    val isVerified: Boolean = false,

    @ColumnInfo(name = "is_featured")
    val isFeatured: Boolean = false,

    @ColumnInfo(name = "product_count")
    val productCount: Int,

    @ColumnInfo(name = "country_of_origin")
    val countryOfOrigin: String?,

    @ColumnInfo(name = "synced_at")
    val syncedAt: Long = System.currentTimeMillis()
)

/**
 * Convert BrandEntity to domain Brand model.
 */
fun BrandEntity.toBrand(): Brand = Brand(
    id = id,
    name = name,
    slug = slug,
    logoUrl = logoUrl,
    bannerUrl = bannerUrl,
    description = description,
    website = website,
    trustTier = trustTier?.let { runCatching { TrustTier.valueOf(it) }.getOrNull() },
    whyWeCarry = whyWeCarry,
    idealFor = idealFor,
    qualityTradeoffs = qualityTradeoffs,
    isVerified = isVerified,
    isFeatured = isFeatured,
    productCount = productCount,
    countryOfOrigin = countryOfOrigin
)

/**
 * Convert domain Brand to BrandEntity.
 */
fun Brand.toEntity(): BrandEntity = BrandEntity(
    id = id,
    name = name,
    slug = slug,
    logoUrl = logoUrl,
    bannerUrl = bannerUrl,
    description = description,
    website = website,
    trustTier = trustTier?.name,
    whyWeCarry = whyWeCarry,
    idealFor = idealFor,
    qualityTradeoffs = qualityTradeoffs,
    isVerified = isVerified,
    isFeatured = isFeatured,
    productCount = productCount,
    countryOfOrigin = countryOfOrigin
)
