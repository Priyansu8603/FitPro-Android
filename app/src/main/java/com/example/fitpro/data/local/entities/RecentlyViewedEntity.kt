package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity for tracking recently viewed products.
 * Used to show "Recently Viewed" section on home screen.
 */
@Entity(
    tableName = "recently_viewed",
    indices = [
        Index(value = ["product_id"], unique = true),
        Index(value = ["viewed_at"])
    ]
)
data class RecentlyViewedEntity(
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "id")
    val id: Long = 0,

    @ColumnInfo(name = "product_id")
    val productId: String,

    @ColumnInfo(name = "viewed_at")
    val viewedAt: Long = System.currentTimeMillis()
)
