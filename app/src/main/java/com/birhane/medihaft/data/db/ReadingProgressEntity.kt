package com.birhane.medihaft.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "reading_progress")
data class ReadingProgressEntity(
    @PrimaryKey val bookId: Int,
    val currentPage: Int,
    val timestamp: Long = System.currentTimeMillis()
)
