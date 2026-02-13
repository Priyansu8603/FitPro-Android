package com.example.fitpro.di

import android.content.Context
import androidx.room.Room
import com.example.fitpro.data.local.FitProDatabase
import com.example.fitpro.data.local.dao.BrandDao
import com.example.fitpro.data.local.dao.CartDao
import com.example.fitpro.data.local.dao.CategoryDao
import com.example.fitpro.data.local.dao.HealthGoalDao
import com.example.fitpro.data.local.dao.ProductDao
import com.example.fitpro.data.local.dao.RecentlyViewedDao
import com.example.fitpro.data.local.dao.SearchHistoryDao
import com.example.fitpro.data.local.dao.SyncMetadataDao
import com.example.fitpro.data.local.dao.WishlistDao
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

/**
 * Hilt module providing database and DAO dependencies.
 * All DAOs are provided as singletons for consistent data access.
 */
@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    // ==================== Database ====================

    @Provides
    @Singleton
    fun provideFitProDatabase(
        @ApplicationContext context: Context
    ): FitProDatabase =
        Room.databaseBuilder(
            context.applicationContext,
            FitProDatabase::class.java,
            FitProDatabase.DATABASE_NAME
        )
            // OK for v1, remove when adding migrations
            .fallbackToDestructiveMigration()
            .build()

    // ==================== DAOs ====================

    @Provides
    fun provideProductDao(db: FitProDatabase): ProductDao =
        db.productDao()

    @Provides
    fun provideCategoryDao(db: FitProDatabase): CategoryDao =
        db.categoryDao()

    @Provides
    fun provideBrandDao(db: FitProDatabase): BrandDao =
        db.brandDao()

    @Provides
    fun provideHealthGoalDao(db: FitProDatabase): HealthGoalDao =
        db.healthGoalDao()

    @Provides
    fun provideCartDao(db: FitProDatabase): CartDao =
        db.cartDao()

    @Provides
    fun provideWishlistDao(db: FitProDatabase): WishlistDao =
        db.wishlistDao()

    @Provides
    fun provideRecentlyViewedDao(db: FitProDatabase): RecentlyViewedDao =
        db.recentlyViewedDao()

    @Provides
    fun provideSearchHistoryDao(db: FitProDatabase): SearchHistoryDao =
        db.searchHistoryDao()

    @Provides
    fun provideSyncMetadataDao(db: FitProDatabase): SyncMetadataDao =
        db.syncMetadataDao()
}
