package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fitpro.data.local.entities.CartItemEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for cart_items table.
 * Manages guest cart persistence with quantity updates and totals.
 */
@Dao
interface CartDao {

    // ==================== Insert/Update Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(item: CartItemEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(items: List<CartItemEntity>)

    @Update
    suspend fun update(item: CartItemEntity)

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM cart_items WHERE id = :id")
    suspend fun getById(id: Long): CartItemEntity?

    @Query("SELECT * FROM cart_items WHERE id = :id")
    fun observeById(id: Long): Flow<CartItemEntity?>

    @Query("SELECT * FROM cart_items ORDER BY added_at DESC")
    fun observeAll(): Flow<List<CartItemEntity>>

    @Query("SELECT * FROM cart_items ORDER BY added_at DESC")
    suspend fun getAll(): List<CartItemEntity>

    // ==================== Product-based Queries ====================

    @Query("SELECT * FROM cart_items WHERE product_id = :productId")
    suspend fun getByProductId(productId: String): CartItemEntity?

    @Query("SELECT * FROM cart_items WHERE product_id = :productId")
    fun observeByProductId(productId: String): Flow<CartItemEntity?>

    /**
     * Get cart item with specific variant selection
     */
    @Query("""
        SELECT * FROM cart_items
        WHERE product_id = :productId
          AND (selected_flavor_id = :flavorId OR (selected_flavor_id IS NULL AND :flavorId IS NULL))
          AND (selected_size_id = :sizeId OR (selected_size_id IS NULL AND :sizeId IS NULL))
    """)
    suspend fun getByProductAndVariant(
        productId: String,
        flavorId: String?,
        sizeId: String?
    ): CartItemEntity?

    /**
     * Check if product is in cart
     */
    @Query("SELECT EXISTS(SELECT 1 FROM cart_items WHERE product_id = :productId)")
    suspend fun isInCart(productId: String): Boolean

    @Query("SELECT EXISTS(SELECT 1 FROM cart_items WHERE product_id = :productId)")
    fun observeIsInCart(productId: String): Flow<Boolean>

    // ==================== Quantity Operations ====================

    @Query("UPDATE cart_items SET quantity = :quantity, updated_at = :updatedAt WHERE id = :id")
    suspend fun updateQuantity(id: Long, quantity: Int, updatedAt: Long = System.currentTimeMillis())

    @Query("UPDATE cart_items SET quantity = quantity + 1, updated_at = :updatedAt WHERE id = :id")
    suspend fun incrementQuantity(id: Long, updatedAt: Long = System.currentTimeMillis())

    @Query("UPDATE cart_items SET quantity = quantity - 1, updated_at = :updatedAt WHERE id = :id")
    suspend fun decrementQuantity(id: Long, updatedAt: Long = System.currentTimeMillis())

    @Query("SELECT quantity FROM cart_items WHERE id = :id")
    suspend fun getQuantity(id: Long): Int?

    // ==================== Cart Count ====================

    @Query("SELECT COUNT(*) FROM cart_items")
    fun observeItemCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM cart_items")
    suspend fun getItemCount(): Int

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM cart_items")
    fun observeTotalQuantity(): Flow<Int>

    @Query("SELECT COALESCE(SUM(quantity), 0) FROM cart_items")
    suspend fun getTotalQuantity(): Int

    // ==================== Cart Totals ====================

    /**
     * Calculate cart subtotal (sum of line totals)
     * Note: Actual calculation done in repository since Room can't do BigDecimal math
     */
    @Query("SELECT * FROM cart_items")
    suspend fun getAllForTotalCalculation(): List<CartItemEntity>

    // ==================== Price Updates ====================

    @Query("""
        UPDATE cart_items
        SET unit_price = :newPrice, unit_mrp = :newMrp, updated_at = :updatedAt
        WHERE product_id = :productId
    """)
    suspend fun updatePrices(
        productId: String,
        newPrice: String,
        newMrp: String,
        updatedAt: Long = System.currentTimeMillis()
    )

    // ==================== Delete Operations ====================

    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM cart_items WHERE product_id = :productId")
    suspend fun deleteByProductId(productId: String)

    @Query("DELETE FROM cart_items")
    suspend fun deleteAll()

    /**
     * Remove items with quantity <= 0
     */
    @Query("DELETE FROM cart_items WHERE quantity <= 0")
    suspend fun removeEmptyItems()

    // ==================== Cart Transfer (Guest to User) ====================

    /**
     * Get all cart items for syncing to server
     */
    @Query("SELECT * FROM cart_items ORDER BY added_at ASC")
    suspend fun getAllForSync(): List<CartItemEntity>

    /**
     * Clear cart after successful sync to server
     */
    @Query("DELETE FROM cart_items")
    suspend fun clearAfterSync()
}
