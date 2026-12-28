package com.birhane.medihaft.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Persists a user's free-text annotation for a specific book.
 *
 * [bookId] is the @PrimaryKey so each book can only ever have one note.
 * Calling upsertNote again on the same [bookId] replaces the old text
 * (OnConflictStrategy.REPLACE) — there are never duplicate rows.
 *
 * @param bookId    ID of the annotated book
 * @param noteText  The user's note content
 * @param timestamp Unix-millis of the last save — used for ordering in Library
 */
@Entity(tableName = "notes")
data class NoteEntity(
    @PrimaryKey val bookId: Int,
    val noteText: String,
    val timestamp: Long = System.currentTimeMillis(),
)
