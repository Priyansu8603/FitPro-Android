package com.example.fitpro.data.local.entities

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for tracking sync metadata.
 * Used to determine when to refresh cached data.
 */
@Entity(tableName = "sync_metadata")
data class SyncMetadataEntity(
    @PrimaryKey
    @ColumnInfo(name = "entity_type")
    val entityType: String,  // "products", "categories", "brands", "health_goals"

    @ColumnInfo(name = "last_synced_at")
    val lastSyncedAt: Long,

    @ColumnInfo(name = "etag")
    val etag: String?,

    @ColumnInfo(name = "total_count")
    val totalCount: Int?
) {
    companion object {
        const val TYPE_PRODUCTS = "products"
        const val TYPE_CATEGORIES = "categories"
        const val TYPE_BRANDS = "brands"
        const val TYPE_HEALTH_GOALS = "health_goals"
    }
}
