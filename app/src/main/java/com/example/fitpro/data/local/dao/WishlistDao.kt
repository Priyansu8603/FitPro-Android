package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fitpro.data.local.entities.WishlistItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for wishlist_items table.
 * Manages wishlist with price tracking for price drop notifications.
 */
@Dao
interface WishlistDao {

    // ==================== Insert/Update Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: WishlistItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<WishlistItemEntity>)

    @Update
    suspend fun update(item: WishlistItemEntity)

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM wishlist_items WHERE id = :id")
    suspend fun getById(id: Long): WishlistItemEntity?

    @Query("SELECT * FROM wishlist_items WHERE id = :id")
    fun observeById(id: Long): Flow<WishlistItemEntity?>

    @Query("SELECT * FROM wishlist_items ORDER BY added_at DESC")
    fun observeAll(): Flow<List<WishlistItemEntity>>

    @Query("SELECT * FROM wishlist_items ORDER BY added_at DESC")
    suspend fun getAll(): List<WishlistItemEntity>

    // ==================== Product-based Queries ====================

    @Query("SELECT * FROM wishlist_items WHERE product_id = :productId")
    suspend fun getByProductId(productId: String): WishlistItemEntity?

    @Query("SELECT * FROM wishlist_items WHERE product_id = :productId")
    fun observeByProductId(productId: String): Flow<WishlistItemEntity?>

    /**
     * Check if product is in wishlist
     */
    @Query("SELECT EXISTS(SELECT 1 FROM wishlist_items WHERE product_id = :productId)")
    suspend fun isInWishlist(productId: String): Boolean

    @Query("SELECT EXISTS(SELECT 1 FROM wishlist_items WHERE product_id = :productId)")
    fun observeIsInWishlist(productId: String): Flow<Boolean>

    // ==================== Count ====================

    @Query("SELECT COUNT(*) FROM wishlist_items")
    fun observeCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM wishlist_items")
    suspend fun getCount(): Int

    // ==================== Price Tracking ====================

    /**
     * Update current price for price drop detection
     */
    @Query("UPDATE wishlist_items SET current_price = :currentPrice WHERE product_id = :productId")
    suspend fun updateCurrentPrice(productId: String, currentPrice: String)

    /**
     * Batch update prices (used during sync)
     */
    @Query("UPDATE wishlist_items SET current_price = :currentPrice WHERE product_id = :productId")
    suspend fun updatePrice(productId: String, currentPrice: String)

    /**
     * Get items with price drops
     * Note: Comparison done in code since Room can't compare string BigDecimals
     */
    @Query("SELECT * FROM wishlist_items ORDER BY added_at DESC")
    suspend fun getAllForPriceCheck(): List<WishlistItemEntity>

    /**
     * Observe items for price drop notifications
     */
    @Query("SELECT * FROM wishlist_items")
    fun observeAllForPriceCheck(): Flow<List<WishlistItemEntity>>

    // ==================== Sorted Queries ====================

    @Query("SELECT * FROM wishlist_items ORDER BY added_at DESC")
    fun observeByDateAdded(): Flow<List<WishlistItemEntity>>

    @Query("SELECT * FROM wishlist_items ORDER BY product_name ASC")
    fun observeByName(): Flow<List<WishlistItemEntity>>

    @Query("SELECT * FROM wishlist_items ORDER BY CAST(current_price AS REAL) ASC")
    fun observeByPriceLowToHigh(): Flow<List<WishlistItemEntity>>

    @Query("SELECT * FROM wishlist_items ORDER BY CAST(current_price AS REAL) DESC")
    fun observeByPriceHighToLow(): Flow<List<WishlistItemEntity>>

    // ==================== Toggle Operations ====================

    /**
     * Add to wishlist if not present, returns new row ID
     * Use in combination with isInWishlist check
     */
    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addIfNotExists(item: WishlistItemEntity): Long

    // ==================== Delete Operations ====================

    @Query("DELETE FROM wishlist_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM wishlist_items WHERE product_id = :productId")
    suspend fun deleteByProductId(productId: String)

    @Query("DELETE FROM wishlist_items")
    suspend fun deleteAll()

    // ==================== Product IDs ====================

    @Query("SELECT product_id FROM wishlist_items")
    suspend fun getAllProductIds(): List<String>

    @Query("SELECT product_id FROM wishlist_items")
    fun observeAllProductIds(): Flow<List<String>>

    // ==================== Wishlist Sync ====================

    /**
     * Get all wishlist items for syncing to server
     */
    @Query("SELECT * FROM wishlist_items ORDER BY added_at ASC")
    suspend fun getAllForSync(): List<WishlistItemEntity>
}
