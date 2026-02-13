package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey
import java.math.BigDecimal

/**
 * Room entity for guest cart persistence.
 * Cart items are stored locally until user logs in, then synced to server.
 */
@Entity(
    tableName = "cart_items",
    indices = [
        Index(value = ["product_id"])
    ]
)
data class CartItemEntity(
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

    @ColumnInfo(name = "selected_flavor_id")
    val selectedFlavorId: String?,

    @ColumnInfo(name = "selected_flavor_name")
    val selectedFlavorName: String?,

    @ColumnInfo(name = "selected_size_id")
    val selectedSizeId: String?,

    @ColumnInfo(name = "selected_size_name")
    val selectedSizeName: String?,

    @ColumnInfo(name = "quantity")
    val quantity: Int,

    @ColumnInfo(name = "unit_price")
    val unitPrice: String,  // BigDecimal as String

    @ColumnInfo(name = "unit_mrp")
    val unitMrp: String,

    @ColumnInfo(name = "added_at")
    val addedAt: Long = System.currentTimeMillis(),

    @ColumnInfo(name = "updated_at")
    val updatedAt: Long = System.currentTimeMillis()
) {
    /**
     * Calculate line total price
     */
    val lineTotal: BigDecimal
        get() = BigDecimal(unitPrice) * BigDecimal(quantity)

    /**
     * Calculate line total MRP
     */
    val lineMrpTotal: BigDecimal
        get() = BigDecimal(unitMrp) * BigDecimal(quantity)

    /**
     * Calculate savings for this line item
     */
    val lineSavings: BigDecimal
        get() = lineMrpTotal - lineTotal
}

/**
 * Cart item display model for UI
 */
data class CartItemDisplay(
    val id: Long,
    val productId: String,
    val productName: String,
    val productImageUrl: String?,
    val brandName: String,
    val selectedFlavorName: String?,
    val selectedSizeName: String?,
    val quantity: Int,
    val unitPrice: BigDecimal,
    val unitMrp: BigDecimal,
    val lineTotal: BigDecimal,
    val lineSavings: BigDecimal
)

/**
 * Convert CartItemEntity to display model
 */
fun CartItemEntity.toDisplay(): CartItemDisplay = CartItemDisplay(
    id = id,
    productId = productId,
    productName = productName,
    productImageUrl = productImageUrl,
    brandName = brandName,
    selectedFlavorName = selectedFlavorName,
    selectedSizeName = selectedSizeName,
    quantity = quantity,
    unitPrice = BigDecimal(unitPrice),
    unitMrp = BigDecimal(unitMrp),
    lineTotal = lineTotal,
    lineSavings = lineSavings
)
