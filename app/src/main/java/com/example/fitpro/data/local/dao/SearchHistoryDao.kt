package com.example.fitpro.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.fitpro.data.local.entities.SearchHistoryEntity
import kotlinx.coroutines.flow.Flow

/**
 * Data Access Object for search_history table.
 * Manages search history with automatic pruning and deduplication.
 */
@Dao
interface SearchHistoryDao {

    // ==================== Insert Operations ====================

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: SearchHistoryEntity): Long

    /**
     * Add search query, updating timestamp if already exists
     */
    suspend fun addSearch(query: String) {
        // Delete existing entry with same query (case-insensitive)
        deleteByQuery(query)
        // Insert new entry with current timestamp
        insert(SearchHistoryEntity(query = query))
    }

    // ==================== Basic Queries ====================

    @Query("SELECT * FROM search_history WHERE id = :id")
    suspend fun getById(id: Long): SearchHistoryEntity?

    @Query("SELECT * FROM search_history ORDER BY searched_at DESC")
    fun observeAll(): Flow<List<SearchHistoryEntity>>

    @Query("SELECT * FROM search_history ORDER BY searched_at DESC")
    suspend fun getAll(): List<SearchHistoryEntity>

    // ==================== Recent Searches ====================

    @Query("SELECT * FROM search_history ORDER BY searched_at DESC LIMIT :limit")
    fun observeRecent(limit: Int): Flow<List<SearchHistoryEntity>>

    @Query("SELECT * FROM search_history ORDER BY searched_at DESC LIMIT :limit")
    suspend fun getRecent(limit: Int): List<SearchHistoryEntity>

    /**
     * Get recent search queries as strings
     */
    @Query("SELECT query FROM search_history ORDER BY searched_at DESC LIMIT :limit")
    fun observeRecentQueries(limit: Int): Flow<List<String>>

    @Query("SELECT query FROM search_history ORDER BY searched_at DESC LIMIT :limit")
    suspend fun getRecentQueries(limit: Int): List<String>

    // ==================== Search Suggestions ====================

    /**
     * Get search suggestions matching a prefix
     */
    @Query("""
        SELECT * FROM search_history
        WHERE query LIKE :prefix || '%'
        ORDER BY searched_at DESC
        LIMIT :limit
    """)
    fun observeSuggestions(prefix: String, limit: Int = 5): Flow<List<SearchHistoryEntity>>

    @Query("""
        SELECT query FROM search_history
        WHERE query LIKE :prefix || '%'
        ORDER BY searched_at DESC
        LIMIT :limit
    """)
    suspend fun getSuggestions(prefix: String, limit: Int = 5): List<String>

    /**
     * Get search suggestions containing query anywhere
     */
    @Query("""
        SELECT query FROM search_history
        WHERE query LIKE '%' || :query || '%'
        ORDER BY
            CASE WHEN query LIKE :query || '%' THEN 0 ELSE 1 END,
            searched_at DESC
        LIMIT :limit
    """)
    suspend fun getMatchingSuggestions(query: String, limit: Int = 5): List<String>

    // ==================== Count ====================

    @Query("SELECT COUNT(*) FROM search_history")
    fun observeCount(): Flow<Int>

    @Query("SELECT COUNT(*) FROM search_history")
    suspend fun getCount(): Int

    // ==================== Duplicate Check ====================

    @Query("SELECT EXISTS(SELECT 1 FROM search_history WHERE LOWER(query) = LOWER(:query))")
    suspend fun exists(query: String): Boolean

    @Query("SELECT * FROM search_history WHERE LOWER(query) = LOWER(:query)")
    suspend fun getByQuery(query: String): SearchHistoryEntity?

    // ==================== Pruning ====================

    /**
     * Keep only the most recent N entries
     */
    @Query("""
        DELETE FROM search_history
        WHERE id NOT IN (
            SELECT id FROM search_history
            ORDER BY searched_at DESC
            LIMIT :keepCount
        )
    """)
    suspend fun pruneOldEntries(keepCount: Int = 20)

    /**
     * Delete entries older than specified time
     */
    @Query("DELETE FROM search_history WHERE searched_at < :olderThan")
    suspend fun deleteOlderThan(olderThan: Long)

    // ==================== Delete Operations ====================

    @Query("DELETE FROM search_history WHERE id = :id")
    suspend fun deleteById(id: Long)

    @Query("DELETE FROM search_history WHERE LOWER(query) = LOWER(:query)")
    suspend fun deleteByQuery(query: String)

    @Query("DELETE FROM search_history")
    suspend fun deleteAll()
}
