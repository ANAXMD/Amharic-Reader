package com.birhane.medihaft.data

import com.birhane.medihaft.data.db.AppDatabase
import com.birhane.medihaft.data.db.BookmarkEntity
import com.birhane.medihaft.data.db.HistoryEntity
import com.birhane.medihaft.data.db.NoteEntity
import com.birhane.medihaft.data.db.ReadingProgressEntity
import com.birhane.medihaft.model.Book
import kotlinx.coroutines.flow.Flow

/**
 * Single source of truth for History and Bookmark data.
 *
 * All suspend functions must be called from a coroutine (e.g. viewModelScope).
 * The Flow-returning functions are safe to collect from any coroutine or
 * directly in Compose via [collectAsState].
 *
 * @param db Injected Room database instance.
 */
class BooksRepository(db: AppDatabase) {

    private val historyDao  = db.historyDao()
    private val bookmarkDao = db.bookmarkDao()
    private val readingProgressDao = db.readingProgressDao()
    private val noteDao = db.noteDao()
    private val bookDao = db.bookDao()

    // ── Local Books ──────────────────────────────────────────────────────────

    fun getAllLocalBooks(): Flow<List<Book>> = bookDao.getAllBooks()

    suspend fun getLocalBookById(id: Int): Book? = bookDao.getBookById(id)

    suspend fun saveBookLocally(book: Book) {
        bookDao.insertBook(book)
    }

    suspend fun deleteAllLocalBooks() {
        bookDao.deleteAll()
    }

    // ── Reading Progress ─────────────────────────────────────────────────────

    suspend fun saveReadingProgress(bookId: Int, page: Int) {
        readingProgressDao.insertOrUpdateProgress(ReadingProgressEntity(bookId, page))
    }

    suspend fun getReadingProgress(bookId: Int): Int {
        return readingProgressDao.getProgressForBook(bookId)?.currentPage ?: 0
    }

    // ── History ──────────────────────────────────────────────────────────────

    /** Records a book-view event. Duplicate inserts just refresh the timestamp. */
    suspend fun addHistory(bookId: Int) {
        historyDao.insert(HistoryEntity(bookId = bookId))
    }

    /**
     * Live list of history entries, most-recent first.
     * Emits a new list every time the table changes.
     */
    fun getHistory(): Flow<List<HistoryEntity>> = historyDao.getAll()

    /** Removes all history rows from the database. */
    suspend fun clearHistory() = historyDao.clearAll()

    /** Removes a single history entry by bookId. */
    suspend fun deleteHistoryById(bookId: Int) = historyDao.deleteHistoryById(bookId)

    // ── Bookmarks ─────────────────────────────────────────────────────────────

    /**
     * Toggles the bookmark state for [bookId].
     * If the book is already bookmarked it is removed; otherwise it is added.
     */
    suspend fun toggleBookmark(bookId: Int) {
        val existing = BookmarkEntity(bookId = bookId)
        if (isBookmarkedNow(bookId)) {
            bookmarkDao.delete(existing)
        } else {
            bookmarkDao.insert(existing)
        }
    }

    /**
     * Live list of bookmarked books, most-recently bookmarked first.
     * Emits a new list every time the table changes.
     */
    fun getBookmarks(): Flow<List<BookmarkEntity>> = bookmarkDao.getAll()

    /**
     * Live boolean for whether a specific book is bookmarked.
     * Use [collectAsState] in Compose to react to changes automatically.
     */
    fun isBookmarked(bookId: Int): Flow<Boolean> = bookmarkDao.isBookmarked(bookId)

    // ── Notes ────────────────────────────────────────────────────────────────

    suspend fun saveNote(bookId: Int, noteText: String) {
        if (noteText.isBlank()) {
            noteDao.deleteNoteByBookId(bookId)
        } else {
            noteDao.upsert(NoteEntity(bookId, noteText))
        }
    }

    suspend fun getNote(bookId: Int): NoteEntity? {
        return noteDao.getNoteByBookId(bookId)
    }

    fun getNoteFlow(bookId: Int): Flow<NoteEntity?> {
        return noteDao.getNoteFlowByBookId(bookId)
    }

    fun getAllNotes(): Flow<List<NoteEntity>> = noteDao.getAllNotes()

    // ── Internal helpers ──────────────────────────────────────────────────────

    /** Blocking (suspend) check used inside [toggleBookmark]. */
    private suspend fun isBookmarkedNow(bookId: Int): Boolean {
        // Use a one-shot query to avoid requiring a Flow collector
        return bookmarkDao.isBookmarkedOnce(bookId)
    }
}

