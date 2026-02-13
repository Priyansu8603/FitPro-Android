package com.example.fitpro.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters
import com.example.fitpro.data.local.dao.BrandDao
import com.example.fitpro.data.local.dao.CartDao
import com.example.fitpro.data.local.dao.CategoryDao
import com.example.fitpro.data.local.dao.HealthGoalDao
import com.example.fitpro.data.local.dao.ProductDao
import com.example.fitpro.data.local.dao.RecentlyViewedDao
import com.example.fitpro.data.local.dao.SearchHistoryDao
import com.example.fitpro.data.local.dao.SyncMetadataDao
import com.example.fitpro.data.local.dao.WishlistDao
import com.example.fitpro.data.local.entities.BrandEntity
import com.example.fitpro.data.local.entities.CartItemEntity
import com.example.fitpro.data.local.entities.CategoryEntity
import com.example.fitpro.data.local.entities.HealthGoalEntity
import com.example.fitpro.data.local.entities.ProductDetailEntity
import com.example.fitpro.data.local.entities.RecentlyViewedEntity
import com.example.fitpro.data.local.entities.SearchHistoryEntity
import com.example.fitpro.data.local.entities.SyncMetadataEntity
import com.example.fitpro.data.local.entities.WishlistItemEntity

@Database(
    entities = [
        ProductDetailEntity::class,
        CategoryEntity::class,
        BrandEntity::class,
        HealthGoalEntity::class,
        CartItemEntity::class,
        WishlistItemEntity::class,
        RecentlyViewedEntity::class,
        SearchHistoryEntity::class,
        SyncMetadataEntity::class
    ],
    version = 1,
    exportSchema = false
)
@TypeConverters(FitProConverters::class)
abstract class FitProDatabase : RoomDatabase() {

    abstract fun productDao(): ProductDao
    abstract fun categoryDao(): CategoryDao
    abstract fun brandDao(): BrandDao
    abstract fun healthGoalDao(): HealthGoalDao
    abstract fun cartDao(): CartDao
    abstract fun wishlistDao(): WishlistDao
    abstract fun recentlyViewedDao(): RecentlyViewedDao
    abstract fun searchHistoryDao(): SearchHistoryDao
    abstract fun syncMetadataDao(): SyncMetadataDao

    companion object {
        const val DATABASE_NAME = "fitpro_database"
    }
}
