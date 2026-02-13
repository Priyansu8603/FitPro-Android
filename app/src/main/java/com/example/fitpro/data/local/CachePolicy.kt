package com.example.fitpro.data.local

import com.example.fitpro.data.local.dao.SyncMetadataDao
import com.example.fitpro.data.local.entities.SyncMetadataEntity
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Cache policy utility for managing offline-first data freshness.
 * Determines when to refresh data from the server.
 */
@Singleton
class CachePolicy @Inject constructor(
    private val syncMetadataDao: SyncMetadataDao
) {

    companion object {
        // Cache durations in milliseconds
        const val CACHE_DURATION_PRODUCTS = 60 * 60 * 1000L        // 1 hour
        const val CACHE_DURATION_CATEGORIES = 24 * 60 * 60 * 1000L // 24 hours
        const val CACHE_DURATION_BRANDS = 24 * 60 * 60 * 1000L     // 24 hours
        const val CACHE_DURATION_HEALTH_GOALS = 24 * 60 * 60 * 1000L // 24 hours

        // Short duration for frequently changing data
        const val CACHE_DURATION_SHORT = 5 * 60 * 1000L            // 5 minutes
        const val CACHE_DURATION_MEDIUM = 30 * 60 * 1000L          // 30 minutes
        const val CACHE_DURATION_LONG = 6 * 60 * 60 * 1000L        // 6 hours
        const val CACHE_DURATION_VERY_LONG = 7 * 24 * 60 * 60 * 1000L // 7 days

        // Entity type constants (matching SyncMetadataEntity)
        const val TYPE_PRODUCTS = SyncMetadataEntity.TYPE_PRODUCTS
        const val TYPE_CATEGORIES = SyncMetadataEntity.TYPE_CATEGORIES
        const val TYPE_BRANDS = SyncMetadataEntity.TYPE_BRANDS
        const val TYPE_HEALTH_GOALS = SyncMetadataEntity.TYPE_HEALTH_GOALS
    }

    /**
     * Check if cache needs refresh based on entity type
     */
    suspend fun shouldRefresh(entityType: String): Boolean {
        val maxAge = getMaxAge(entityType)
        return syncMetadataDao.isCacheStale(entityType, maxAge)
    }

    /**
     * Check if cache needs refresh with custom max age
     */
    suspend fun shouldRefresh(entityType: String, maxAgeMillis: Long): Boolean {
        return syncMetadataDao.isCacheStale(entityType, maxAgeMillis)
    }

    /**
     * Get appropriate cache duration for entity type
     */
    fun getMaxAge(entityType: String): Long {
        return when (entityType) {
            TYPE_PRODUCTS -> CACHE_DURATION_PRODUCTS
            TYPE_CATEGORIES -> CACHE_DURATION_CATEGORIES
            TYPE_BRANDS -> CACHE_DURATION_BRANDS
            TYPE_HEALTH_GOALS -> CACHE_DURATION_HEALTH_GOALS
            else -> CACHE_DURATION_MEDIUM
        }
    }

    /**
     * Record successful sync for entity type
     */
    suspend fun recordSync(
        entityType: String,
        etag: String? = null,
        totalCount: Int? = null
    ) {
        syncMetadataDao.recordSync(entityType, etag, totalCount)
    }

    /**
     * Get last sync time for entity type
     */
    suspend fun getLastSyncTime(entityType: String): Long? {
        return syncMetadataDao.getLastSyncedAt(entityType)
    }

    /**
     * Get time since last sync in milliseconds
     */
    suspend fun getTimeSinceLastSync(entityType: String): Long? {
        return syncMetadataDao.getTimeSinceLastSync(entityType)
    }

    /**
     * Check if entity has ever been synced
     */
    suspend fun hasEverSynced(entityType: String): Boolean {
        return syncMetadataDao.hasSynced(entityType)
    }

    /**
     * Get stored ETag for conditional requests
     */
    suspend fun getEtag(entityType: String): String? {
        return syncMetadataDao.getEtag(entityType)
    }

    /**
     * Update ETag after server response
     */
    suspend fun updateEtag(entityType: String, etag: String?) {
        syncMetadataDao.updateEtag(entityType, etag)
    }

    /**
     * Clear sync metadata for entity type
     */
    suspend fun clearSyncMetadata(entityType: String) {
        syncMetadataDao.deleteByType(entityType)
    }

    /**
     * Clear all sync metadata (force full refresh)
     */
    suspend fun clearAllSyncMetadata() {
        syncMetadataDao.deleteAll()
    }

    /**
     * Get all entity types that need refresh
     */
    suspend fun getStaleEntityTypes(): List<String> {
        val allTypes = listOf(TYPE_PRODUCTS, TYPE_CATEGORIES, TYPE_BRANDS, TYPE_HEALTH_GOALS)
        return allTypes.filter { shouldRefresh(it) }
    }

    /**
     * Determine refresh strategy based on cache state
     */
    suspend fun getRefreshStrategy(entityType: String): RefreshStrategy {
        val lastSynced = syncMetadataDao.getLastSyncedAt(entityType)
            ?: return RefreshStrategy.FORCE_REFRESH

        val timeSinceSync = System.currentTimeMillis() - lastSynced
        val maxAge = getMaxAge(entityType)

        return when {
            timeSinceSync > maxAge * 2 -> RefreshStrategy.FORCE_REFRESH
            timeSinceSync > maxAge -> RefreshStrategy.BACKGROUND_REFRESH
            else -> RefreshStrategy.USE_CACHE
        }
    }

    /**
     * Cache refresh strategy
     */
    enum class RefreshStrategy {
        /** Use cached data, no refresh needed */
        USE_CACHE,

        /** Use cached data but refresh in background */
        BACKGROUND_REFRESH,

        /** Wait for fresh data from server */
        FORCE_REFRESH
    }
}

/**
 * Extension function to easily check if cache should be refreshed
 */
suspend fun SyncMetadataDao.shouldRefresh(entityType: String, maxAgeMillis: Long): Boolean {
    return isCacheStale(entityType, maxAgeMillis)
}
