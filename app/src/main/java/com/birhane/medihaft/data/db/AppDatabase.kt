package com.birhane.medihaft.data.db

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

import com.birhane.medihaft.model.Book

/**
 * Single Room database for the app.
 *
 * Version history:
 *  1 — initial: history + bookmarks tables
 *  2 — added reading_progress table
 *  3 — history table: bookId is now the @PrimaryKey (no more auto-generated id),
 *      enabling true upsert behaviour (REPLACE on same bookId)
 *  4 — added notes table for book annotations
 *  5 — added books table for local library cache
 *
 * Access via the thread-safe [getInstance] companion factory.
 */
@Database(
    entities = [
        HistoryEntity::class,
        BookmarkEntity::class,
        ReadingProgressEntity::class,
        NoteEntity::class,
        Book::class
    ],
    version = 5,
    exportSchema = false,
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun historyDao(): HistoryDao
    abstract fun bookmarkDao(): BookmarkDao
    abstract fun readingProgressDao(): ReadingProgressDao
    abstract fun noteDao(): NoteDao
    abstract fun bookDao(): BookDao

    companion object {
        @Volatile
        private var INSTANCE: AppDatabase? = null

        /**
         * Returns the singleton database instance, creating it on first call.
         * Thread-safe via double-checked locking.
         */
        fun getInstance(context: Context): AppDatabase =
            INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    AppDatabase::class.java,
                    "amharic_reader.db",
                ).fallbackToDestructiveMigration().build().also { INSTANCE = it }
            }
    }
}
