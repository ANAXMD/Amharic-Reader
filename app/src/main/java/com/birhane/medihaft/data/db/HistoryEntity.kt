package com.birhane.medihaft.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Persists a book-view event in the local Room database.
 *
 * [bookId] is the primary key so that @Insert(onConflict = REPLACE) correctly
 * upserts: re-opening a book removes the old row and inserts a fresh one
 * with an updated timestamp, moving it to the top of the history list
 * with zero duplicates.
 *
 * @param bookId    ID of the viewed book — also the unique row identifier
 * @param timestamp Unix-millis when the view (or re-view) occurred
 */
@Entity(tableName = "history")
data class HistoryEntity(
    @PrimaryKey val bookId: Int,
    val timestamp: Long = System.currentTimeMillis(),
)
