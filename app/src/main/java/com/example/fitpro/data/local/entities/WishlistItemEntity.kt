package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

/**
 * Room entity for wishlist persistence.
 * Tracks price when added to detect price drops.
 */
@Entity(
    tableName = "wishlist_items",
    indices = [
        Index(value = ["product_id"], unique = true)
    ]
)
data class WishlistItemEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "product_id")
    val productId: String,

    @ColumnInfo(name = "product_name")
    val productName: String,

    @ColumnInfo(name = "product_image_url")
    val productImageUrl: String?,

    @ColumnInfo(name = "brand_name")
    val brandName: String,

    @ColumnInfo(name = "price_when_added")
    val priceWhenAdded: String,  // To track price drops

    @ColumnInfo(name = "current_price")
    val currentPrice: String,

    @ColumnInfo(name = "added_at")
    val addedAt: Long = System.currentTimeMillis()
) {
    /**
     * Check if price has dropped since item was added
     */
    val hasPriceDropped: Boolean
        get() = BigDecimal(currentPrice) < BigDecimal(priceWhenAdded)

    /**
     * Calculate price drop amount
     */
    val priceDropAmount: BigDecimal
        get() = if (hasPriceDropped) {
            BigDecimal(priceWhenAdded) - BigDecimal(currentPrice)
        } else {
            BigDecimal.ZERO
        }

    /**
     * Calculate price drop percentage
     */
    val priceDropPercent: Int
        get() = if (hasPriceDropped && BigDecimal(priceWhenAdded) > BigDecimal.ZERO) {
            ((priceDropAmount * BigDecimal(100)) / BigDecimal(priceWhenAdded)).toInt()
        } else {
            0
        }
}

/**
 * Wishlist item display model for UI
 */
data class WishlistItemDisplay(
    val id: Long,
    val productId: String,
    val productName: String,
    val productImageUrl: String?,
    val brandName: String,
    val currentPrice: BigDecimal,
    val priceWhenAdded: BigDecimal,
    val hasPriceDropped: Boolean,
    val priceDropAmount: BigDecimal,
    val priceDropPercent: Int,
    val addedAt: Long
)

/**
 * Convert WishlistItemEntity to display model
 */
fun WishlistItemEntity.toDisplay(): WishlistItemDisplay = WishlistItemDisplay(
    id = id,
    productId = productId,
    productName = productName,
    productImageUrl = productImageUrl,
    brandName = brandName,
    currentPrice = BigDecimal(currentPrice),
    priceWhenAdded = BigDecimal(priceWhenAdded),
    hasPriceDropped = hasPriceDropped,
    priceDropAmount = priceDropAmount,
    priceDropPercent = priceDropPercent,
    addedAt = addedAt
)
