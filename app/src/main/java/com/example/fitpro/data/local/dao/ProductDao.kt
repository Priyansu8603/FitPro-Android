package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.fitpro.data.local.entities.ProductDetailEntity

/**
 * Data Access Object for products table.
 * Provides comprehensive queries for filtering, pagination, and search.
 */
@Dao
interface ProductDao {

    // 🔹 Get All Products
    @Query("SELECT * FROM products")
    suspend fun getAll(): List<ProductDetailEntity>

    // 🔹 Get by ID
    @Query("SELECT * FROM products WHERE id = :id")
    suspend fun getById(id: String): ProductDetailEntity?

    // 🔹 Get by Slug
    @Query("SELECT * FROM products WHERE slug = :slug")
    suspend fun getBySlug(slug: String): ProductDetailEntity?

    // 🔹 Insert Products
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(products: List<ProductDetailEntity>)

    // 🔹 Insert Single
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(product: ProductDetailEntity)

    @Query("SELECT * FROM products WHERE isBestseller = 1")
    suspend fun getBestSeller(): List<ProductDetailEntity>

    @Query("SELECT * FROM products WHERE isFeatured = 1")
    suspend fun getFeatured(): List<ProductDetailEntity>

    @Query("SELECT * FROM products WHERE isHero = 1")
    suspend fun getRecommended(): List<ProductDetailEntity>

    @Query("""
        SELECT * FROM products
        WHERE name LIKE '%' || :query || '%'
    """)
    suspend fun search(query: String): List<ProductDetailEntity>

    // 🔹 Clear All
    @Query("DELETE FROM products")
    suspend fun clearAll()
}