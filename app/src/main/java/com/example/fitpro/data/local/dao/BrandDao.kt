package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Update
import com.example.fitpro.data.local.entities.BrandEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for brands table.
 * Supports featured brands and trust tier filtering.
 */
@Dao
interface BrandDao {

    // ==================== Insert/Update Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(brands: List<BrandEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(brand: BrandEntity)

    @Update
    suspend fun update(brand: BrandEntity)

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM brands WHERE id = :id")
    suspend fun getById(id: String): BrandEntity?

    @Query("SELECT * FROM brands WHERE id = :id")
    fun observeById(id: String): Flow<BrandEntity?>

    @Query("SELECT * FROM brands WHERE slug = :slug")
    suspend fun getBySlug(slug: String): BrandEntity?

    @Query("SELECT * FROM brands ORDER BY name ASC")
    fun observeAll(): Flow<List<BrandEntity>>

    @Query("SELECT * FROM brands ORDER BY name ASC")
    suspend fun getAll(): List<BrandEntity>

    @Query("SELECT COUNT(*) FROM brands")
    suspend fun getCount(): Int

    // ==================== Featured Queries ====================

    @Query("SELECT * FROM brands WHERE is_featured = 1 ORDER BY name ASC")
    fun observeFeatured(): Flow<List<BrandEntity>>

    @Query("SELECT * FROM brands WHERE is_featured = 1 ORDER BY name ASC")
    suspend fun getFeatured(): List<BrandEntity>

    // ==================== Trust Tier Queries ====================

    @Query("SELECT * FROM brands WHERE trust_tier = :trustTier ORDER BY name ASC")
    fun observeByTrustTier(trustTier: String): Flow<List<BrandEntity>>

    @Query("SELECT * FROM brands WHERE trust_tier = :trustTier ORDER BY name ASC")
    suspend fun getByTrustTier(trustTier: String): List<BrandEntity>

    /**
     * Get premium and verified brands (higher trust tiers)
     */
    @Query("""
        SELECT * FROM brands
        WHERE trust_tier IN ('PREMIUM', 'VERIFIED')
        ORDER BY
            CASE trust_tier
                WHEN 'PREMIUM' THEN 0
                WHEN 'VERIFIED' THEN 1
                ELSE 2
            END,
            name ASC
    """)
    fun observeTrustedBrands(): Flow<List<BrandEntity>>

    // ==================== Verified Brands ====================

    @Query("SELECT * FROM brands WHERE is_verified = 1 ORDER BY name ASC")
    fun observeVerified(): Flow<List<BrandEntity>>

    @Query("SELECT * FROM brands WHERE is_verified = 1 ORDER BY name ASC")
    suspend fun getVerified(): List<BrandEntity>

    // ==================== Product Count ====================

    @Query("UPDATE brands SET product_count = :count WHERE id = :brandId")
    suspend fun updateProductCount(brandId: String, count: Int)

    @Query("SELECT * FROM brands WHERE product_count > 0 ORDER BY product_count DESC")
    fun observeByProductCount(): Flow<List<BrandEntity>>

    @Query("SELECT * FROM brands WHERE product_count > 0 ORDER BY product_count DESC LIMIT :limit")
    fun observeTopBrands(limit: Int): Flow<List<BrandEntity>>

    // ==================== Search ====================

    @Query("""
        SELECT * FROM brands
        WHERE name LIKE '%' || :query || '%'
           OR description LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun search(query: String): Flow<List<BrandEntity>>

    @Query("""
        SELECT * FROM brands
        WHERE name LIKE '%' || :query || '%'
        ORDER BY name ASC
        LIMIT :limit
    """)
    suspend fun searchSync(query: String, limit: Int = 10): List<BrandEntity>

    // ==================== Delete Operations ====================

    @Query("DELETE FROM brands WHERE id = :id")
    suspend fun deleteById(id: String)

    @Query("DELETE FROM brands")
    suspend fun deleteAll()

    @Query("DELETE FROM brands WHERE synced_at < :olderThan")
    suspend fun deleteOlderThan(olderThan: Long)

    // ==================== Brand IDs ====================

    @Query("SELECT id FROM brands WHERE id IN (:ids)")
    suspend fun getExistingIds(ids: List<String>): List<String>
}
