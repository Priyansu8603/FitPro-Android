package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.fitpro.data.local.entities.RecentlyViewedEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for recently_viewed table.
 * Tracks recently viewed products with automatic pruning.
 */
@Dao
interface RecentlyViewedDao {

    // ==================== Insert Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: RecentlyViewedEntity): Long

    /**
     * Add or update recently viewed entry.
     * If product already exists, update the viewed_at timestamp.
     */
    @Query("""
        INSERT OR REPLACE INTO recently_viewed (product_id, viewed_at)
        VALUES (:productId, :viewedAt)
    """)
    suspend fun upsert(productId: String, viewedAt: Long = System.currentTimeMillis())

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM recently_viewed WHERE id = :id")
    suspend fun getById(id: Long): RecentlyViewedEntity?

    @Query("SELECT * FROM recently_viewed ORDER BY viewed_at DESC")
    fun observeAll(): Flow<List<RecentlyViewedEntity>>

    @Query("SELECT * FROM recently_viewed ORDER BY viewed_at DESC")
    suspend fun getAll(): List<RecentlyViewedEntity>

    // ==================== Limited Queries ====================

    @Query("SELECT * FROM recently_viewed ORDER BY viewed_at DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<RecentlyViewedEntity>>

    @Query("SELECT * FROM recently_viewed ORDER BY viewed_at DESC LIMIT :limit")
    suspend fun getRecent(limit: Int): List<RecentlyViewedEntity>

    /**
     * Get recently viewed product IDs for joining with products table
     */
    @Query("SELECT product_id FROM recently_viewed ORDER BY viewed_at DESC LIMIT :limit")
    suspend fun getRecentProductIds(limit: Int): List<String>

    @Query("SELECT product_id FROM recently_viewed ORDER BY viewed_at DESC LIMIT :limit")
    fun observeRecentProductIds(limit: Int): Flow<List<String>>

    // ==================== Count ====================

    @Query("SELECT COUNT(*) FROM recently_viewed")
    fun observeCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM recently_viewed")
    suspend fun getCount(): Int

    // ==================== Product Check ====================

    @Query("SELECT EXISTS(SELECT 1 FROM recently_viewed WHERE product_id = :productId)")
    suspend fun hasViewed(productId: String): Boolean

    @Query("SELECT * FROM recently_viewed WHERE product_id = :productId")
    suspend fun getByProductId(productId: String): RecentlyViewedEntity?

    // ==================== Pruning ====================

    /**
     * Keep only the most recent N entries
     */
    @Query("""
        DELETE FROM recently_viewed
        WHERE id NOT IN (
            SELECT id FROM recently_viewed
            ORDER BY viewed_at DESC
            LIMIT :keepCount
        )
    """)
    suspend fun pruneOldEntries(keepCount: Int = 50)

    /**
     * Delete entries older than specified time
     */
    @Query("DELETE FROM recently_viewed WHERE viewed_at < :olderThan")
    suspend fun deleteOlderThan(olderThan: Long)

    // ==================== Delete Operations ====================

    @Query("DELETE FROM recently_viewed WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM recently_viewed WHERE product_id = :productId")
    suspend fun deleteByProductId(productId: String)

    @Query("DELETE FROM recently_viewed")
    suspend fun deleteAll()
}
