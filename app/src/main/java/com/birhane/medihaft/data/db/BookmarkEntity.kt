package com.birhane.medihaft.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Persists a user's bookmarked book.
 *
 * [bookId] is the PrimaryKey which means each book can only be bookmarked
 * once — inserting again with REPLACE strategy will simply update the timestamp.
 *
 * @param bookId    ID of the bookmarked book
 * @param timestamp Unix-millis when the bookmark was set
 */
@Entity(tableName = "bookmarks")
data class BookmarkEntity(
    @PrimaryKey val bookId: Int,
    val timestamp: Long = System.currentTimeMillis(),
)
