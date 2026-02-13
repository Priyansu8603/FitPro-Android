package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.fitpro.data.local.entities.HealthGoalEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for health_goals table.
 * Supports active goals and popularity-based queries.
 */
@Dao
interface HealthGoalDao {

    // ==================== Insert ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(goals: List<HealthGoalEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(goal: HealthGoalEntity)

    // ==================== Read ====================

    @Query("""
        SELECT * FROM health_goals
        ORDER BY sort_order ASC, name ASC
    """)
    suspend fun getAll(): List<HealthGoalEntity>

    @Query("""
        SELECT * FROM health_goals
        ORDER BY sort_order ASC, name ASC
    """)
    fun observeAll(): Flow<List<HealthGoalEntity>>

    @Query("SELECT * FROM health_goals WHERE id = :id")
    suspend fun getById(id: String): HealthGoalEntity?

    @Query("SELECT * FROM health_goals WHERE id = :id")
    fun observeById(id: String): Flow<HealthGoalEntity?>

    @Query("SELECT * FROM health_goals WHERE slug = :slug")
    suspend fun getBySlug(slug: String): HealthGoalEntity?

    @Query("SELECT COUNT(*) FROM health_goals")
    suspend fun getCount(): Int

    // ==================== Search ====================

    @Query("""
        SELECT * FROM health_goals
        WHERE name LIKE '%' || :query || '%'
           OR description LIKE '%' || :query || '%'
        ORDER BY name ASC
    """)
    fun search(query: String): Flow<List<HealthGoalEntity>>

    // ==================== Sync / Maintenance ====================

    @Query("DELETE FROM health_goals")
    suspend fun deleteAll()

    @Query("DELETE FROM health_goals WHERE synced_at < :olderThan")
    suspend fun deleteOlderThan(olderThan: Long)

    @Query("SELECT id FROM health_goals WHERE id IN (:ids)")
    suspend fun getExistingIds(ids: List<String>): List<String>
}
