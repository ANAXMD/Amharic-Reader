package com.birhane.medihaft.data.db

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import kotlinx.coroutines.flow.Flow

/**
 * DAO for reading and writing bookmarks.
 *
 * [getAll] and [isBookmarked] return Flows so the UI reflects DB changes
 * immediately without any manual refresh.
 */
@Dao
interface BookmarkDao {

    /**
     * Inserts a bookmark. REPLACE strategy means calling this again
     * simply refreshes the timestamp (no duplicate rows).
     */
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entry: BookmarkEntity)

    @Delete
    suspend fun delete(entry: BookmarkEntity)

    /** Returns all bookmarks sorted most-recently added first. */
    @Query("SELECT * FROM bookmarks ORDER BY timestamp DESC")
    fun getAll(): Flow<List<BookmarkEntity>>

    /**
     * Emits `true` when the given book is bookmarked, `false` otherwise.
     * Automatically updates whenever the bookmarks table changes.
     */
    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE bookId = :bookId)")
    fun isBookmarked(bookId: Int): Flow<Boolean>

    /**
     * One-shot (non-Flow) version for use inside suspend functions.
     * Returns `true` if the book is currently bookmarked.
     */
    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE bookId = :bookId)")
    suspend fun isBookmarkedOnce(bookId: Int): Boolean
}
