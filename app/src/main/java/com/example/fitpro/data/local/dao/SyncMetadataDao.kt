package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fitpro.data.local.entities.SyncMetadataEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for sync_metadata table.
 * Tracks cache freshness for each entity type.
 */
@Dao
interface SyncMetadataDao {

    // ==================== Insert/Update Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(metadata: SyncMetadataEntity)

    @Update
    suspend fun update(metadata: SyncMetadataEntity)

    /**
     * Update or insert sync metadata for an entity type
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsert(metadata: SyncMetadataEntity)

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM sync_metadata WHERE entity_type = :entityType")
    suspend fun getByType(entityType: String): SyncMetadataEntity?

    @Query("SELECT * FROM sync_metadata WHERE entity_type = :entityType")
    fun observeByType(entityType: String): Flow<SyncMetadataEntity?>

    @Query("SELECT * FROM sync_metadata")
    fun observeAll(): Flow<List<SyncMetadataEntity>>

    @Query("SELECT * FROM sync_metadata")
    suspend fun getAll(): List<SyncMetadataEntity>

    // ==================== Last Synced Queries ====================

    @Query("SELECT last_synced_at FROM sync_metadata WHERE entity_type = :entityType")
    suspend fun getLastSyncedAt(entityType: String): Long?

    @Query("SELECT last_synced_at FROM sync_metadata WHERE entity_type = :entityType")
    fun observeLastSyncedAt(entityType: String): Flow<Long?>

    /**
     * Check if entity type has ever been synced
     */
    @Query("SELECT EXISTS(SELECT 1 FROM sync_metadata WHERE entity_type = :entityType)")
    suspend fun hasSynced(entityType: String): Boolean

    // ==================== ETag Queries ====================

    @Query("SELECT etag FROM sync_metadata WHERE entity_type = :entityType")
    suspend fun getEtag(entityType: String): String?

    @Query("UPDATE sync_metadata SET etag = :etag WHERE entity_type = :entityType")
    suspend fun updateEtag(entityType: String, etag: String?)

    // ==================== Total Count ====================

    @Query("SELECT total_count FROM sync_metadata WHERE entity_type = :entityType")
    suspend fun getTotalCount(entityType: String): Int?

    @Query("UPDATE sync_metadata SET total_count = :count WHERE entity_type = :entityType")
    suspend fun updateTotalCount(entityType: String, count: Int)

    // ==================== Update Operations ====================

    /**
     * Update last synced timestamp
     */
    @Query("UPDATE sync_metadata SET last_synced_at = :timestamp WHERE entity_type = :entityType")
    suspend fun updateLastSyncedAt(entityType: String, timestamp: Long = System.currentTimeMillis())

    /**
     * Record a successful sync
     */
    suspend fun recordSync(
        entityType: String,
        etag: String? = null,
        totalCount: Int? = null
    ) {
        val existing = getByType(entityType)
        if (existing != null) {
            upsert(
                existing.copy(
                    lastSyncedAt = System.currentTimeMillis(),
                    etag = etag ?: existing.etag,
                    totalCount = totalCount ?: existing.totalCount
                )
            )
        } else {
            insert(
                SyncMetadataEntity(
                    entityType = entityType,
                    lastSyncedAt = System.currentTimeMillis(),
                    etag = etag,
                    totalCount = totalCount
                )
            )
        }
    }

    // ==================== Cache Freshness ====================

    /**
     * Check if cache is stale (older than maxAge milliseconds)
     */
    suspend fun isCacheStale(entityType: String, maxAgeMillis: Long): Boolean {
        val lastSynced = getLastSyncedAt(entityType) ?: return true
        return System.currentTimeMillis() - lastSynced > maxAgeMillis
    }

    /**
     * Get time since last sync in milliseconds
     */
    suspend fun getTimeSinceLastSync(entityType: String): Long? {
        val lastSynced = getLastSyncedAt(entityType) ?: return null
        return System.currentTimeMillis() - lastSynced
    }

    // ==================== Delete Operations ====================

    @Query("DELETE FROM sync_metadata WHERE entity_type = :entityType")
    suspend fun deleteByType(entityType: String)

    @Query("DELETE FROM sync_metadata")
    suspend fun deleteAll()

    // ==================== Bulk Operations ====================

    /**
     * Get all stale entity types
     */
    @Query("""
        SELECT entity_type FROM sync_metadata
        WHERE last_synced_at < :threshold
    """)
    suspend fun getStaleEntityTypes(threshold: Long): List<String>

    /**
     * Get entity types that have never been synced
     */
    suspend fun getUnsyncedEntityTypes(allTypes: List<String>): List<String> {
        val syncedTypes = getAll().map { it.entityType }
        return allTypes.filter { it !in syncedTypes }
    }
}
