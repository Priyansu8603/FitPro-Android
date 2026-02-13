package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.fitpro.data.local.entities.CategoryEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for categories table.
 * Supports parent-child category hierarchy.
 */
@Dao
interface CategoryDao {

    // ==================== Insert ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(categories: List<CategoryEntity>)

    // ==================== Read ====================

    @Query("""
        SELECT * FROM categories
        ORDER BY sort_order ASC, name ASC
    """)
    suspend fun getAll(): List<CategoryEntity>

    @Query("""
        SELECT * FROM categories
        ORDER BY sort_order ASC, name ASC
    """)
    fun observeAll(): Flow<List<CategoryEntity>>

    @Query("SELECT * FROM categories WHERE id = :id")
    suspend fun getById(id: String): CategoryEntity?

    @Query("SELECT * FROM categories WHERE slug = :slug")
    suspend fun getBySlug(slug: String): CategoryEntity?

    @Query("""
        SELECT * FROM categories
        WHERE parent_id = :parentId
        ORDER BY sort_order ASC, name ASC
    """)
    suspend fun getChildren(parentId: String?): List<CategoryEntity>

    // ==================== Search ====================

    @Query("""
        SELECT * FROM categories
        WHERE name LIKE '%' || :query || '%'
           OR description LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun search(query: String): Flow<List<CategoryEntity>>

    // ==================== Sync / Maintenance ====================

    @Query("DELETE FROM categories")
    suspend fun deleteAll()

    @Query("DELETE FROM categories WHERE synced_at < :olderThan")
    suspend fun deleteOlderThan(olderThan: Long)

    @Query("SELECT id FROM categories WHERE id IN (:ids)")
    suspend fun getExistingIds(ids: List<String>): List<String>
}
