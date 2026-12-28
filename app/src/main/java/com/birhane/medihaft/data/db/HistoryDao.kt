package com.birhane.medihaft.data.db

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO for reading and writing browsing history.
 *
 * All write operations are suspend fns so they must be called from a coroutine.
 * [getAll] returns a [Flow] so the UI reacts automatically when rows change.
 *
 * Insert strategy is REPLACE: because [HistoryEntity.bookId] is the @PrimaryKey,
 * re-inserting the same bookId removes the stale row and adds a fresh one with
 * an updated timestamp — effectively "moving to top" with no duplicates.
 */
@Dao
interface HistoryDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: HistoryEntity)

    /**
     * Returns all history rows sorted most-recent first.
     * The Flow emits a new list every time the table changes.
     */
    @Query("SELECT * FROM history ORDER BY timestamp DESC")
    fun getAll(): Flow<List<HistoryEntity>>

    /** Removes a single history entry by its bookId. */
    @Query("DELETE FROM history WHERE bookId = :bookId")
    suspend fun deleteHistoryById(bookId: Int)

    /** Wipes the entire history table. */
    @Query("DELETE FROM history")
    suspend fun clearAll()
}

