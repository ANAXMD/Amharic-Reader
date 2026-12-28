package com.birhane.medihaft.ui

import android.app.Application
import android.util.Log
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.os.LocaleListCompat
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.birhane.medihaft.data.BookDownloadHelper
import com.birhane.medihaft.data.BooksRepository
import com.birhane.medihaft.data.CloudCatalogSyncController
import com.birhane.medihaft.data.db.AppDatabase
import com.birhane.medihaft.data.db.BookmarkEntity
import com.birhane.medihaft.data.db.HistoryEntity
import com.birhane.medihaft.data.db.NoteEntity
import com.birhane.medihaft.data.FirebaseRepository
import com.birhane.medihaft.data.SampleBooks
import com.birhane.medihaft.model.Book
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

private const val TAG = "MainViewModel"

/**
 * Main ViewModel for the application.
 * Manages locale state and acts as a gateway to the BooksRepository for History and Bookmarks.
 */
class MainViewModel(application: Application) : AndroidViewModel(application) {

    private val repository = BooksRepository(AppDatabase.getInstance(application))
    private val firebaseRepository = FirebaseRepository()

    // ── Library Logic ────────────────────────────────────────────────────────

    /**
     * Starts with SampleBooks immediately so the UI is never empty.
     * Cloud data and local Room data are layered on top asynchronously.
     */
    private val _libraryBooks = MutableStateFlow(
        (SampleBooks.all + SampleBooks.featured).distinctBy { it.id }.sortedBy { it.id }
    )
    val libraryBooks: StateFlow<List<Book>> = _libraryBooks.asStateFlow()

    private val cloudCatalogSync = CloudCatalogSyncController(
        scope = viewModelScope,
        cloudBooksFlow = { firebaseRepository.getCloudBooks() },
        onCloudBooks = { cloudBooks -> rebuildLibrary(cloudBooks = cloudBooks) },
        onError = { e -> Log.e(TAG, "Cloud flow ERROR: ${e.message}", e) },
    )

    val catalogError: StateFlow<String?> = cloudCatalogSync.catalogError

    init {
        retryCloudSync()

        // Collect local Room books
        viewModelScope.launch {
            repository.getAllLocalBooks()
                .catch { e ->
                    Log.e(TAG, "Room flow ERROR: ${e.message}", e)
                }
                .collect { localBooks ->
                    rebuildLibrary(localBooks = localBooks)
                }
        }
    }

    fun retryCloudSync() {
        cloudCatalogSync.startOrRetrySync()
    }

    fun clearCatalogError() {
        cloudCatalogSync.clearCatalogError()
    }

    // Cached latest emissions so each collector can trigger a full rebuild
    private var latestCloudBooks: List<Book> = emptyList()
    private var latestLocalBooks: List<Book> = emptyList()

    @Synchronized
    private fun rebuildLibrary(
        cloudBooks: List<Book>? = null,
        localBooks: List<Book>? = null
    ) {
        if (cloudBooks != null) latestCloudBooks = cloudBooks
        if (localBooks != null) latestLocalBooks = localBooks

        val finalMap = mutableMapOf<Int, Book>()

        // 1. Start with ALL sample books as the baseline
        val samples = (SampleBooks.all + SampleBooks.featured).distinctBy { it.id }
        samples.forEach { finalMap[it.id] = it }

        // 2. Process cloud books - match by title or add as discovery
        latestCloudBooks.forEach { cloudBook ->
            val matchedSample = samples.find { sample ->
                sample.title.trim() == cloudBook.title.trim()
            }

            if (matchedSample != null) {
                // PATCH: Cloud data enriches the sample
                finalMap[matchedSample.id] = matchedSample.copy(
                    cloudId = cloudBook.cloudId,
                    summary = cloudBook.summary.ifEmpty { matchedSample.summary },
                    authorBio = cloudBook.authorBio.ifEmpty { matchedSample.authorBio },
                    content = cloudBook.content.ifEmpty { matchedSample.content },
                    isDownloaded = false
                )
            } else {
                // NEW DISCOVERY
                val discoveryId = 1000 + (cloudBook.cloudId?.hashCode()?.let { kotlin.math.abs(it) % 9000 } ?: 0)
                finalMap[discoveryId] = cloudBook.copy(id = discoveryId)
            }
        }

        // 3. Local Room books always win (they are downloaded)
        latestLocalBooks.forEach { localBook ->
            finalMap[localBook.id] = localBook
        }

        val result = finalMap.values.toList().sortedBy { it.id }
        _libraryBooks.value = result
    }

    private val _downloadError = MutableStateFlow<String?>(null)
    val downloadError: StateFlow<String?> = _downloadError.asStateFlow()

    fun clearDownloadError() {
        _downloadError.value = null
    }

    fun downloadBook(book: Book) {
        viewModelScope.launch {
            val result = BookDownloadHelper.downloadBook(
                book = book,
                fetchCloudChapters = { cloudId -> firebaseRepository.fetchFullContent(cloudId) },
                saveLocally = { downloadedBook -> repository.saveBookLocally(downloadedBook) },
            )
            result.onFailure { error ->
                Log.e(TAG, "Download failed for '${book.title}': ${error.message}", error)
                _downloadError.value = error.message?.takeIf { it.isNotBlank() }
                    ?: "Failed to download \"${book.title}\". Please try again."
            }
        }
    }

    // ── Locale Logic ─────────────────────────────────────────────────────────

    // 0 = Amharic, 1 = English
    private val _selectedLocaleIndex = MutableStateFlow(getCurrentLocaleIndex())
    val selectedLocaleIndex = _selectedLocaleIndex.asStateFlow()

    fun setLocale(index: Int) {
        val languageTag = if (index == 0) "am" else "en"
        val appLocale: LocaleListCompat = LocaleListCompat.forLanguageTags(languageTag)
        AppCompatDelegate.setApplicationLocales(appLocale)
        _selectedLocaleIndex.value = index
    }

    private fun getCurrentLocaleIndex(): Int {
        val current = AppCompatDelegate.getApplicationLocales().toLanguageTags()
        return if (current.contains("en")) 1 else 0
    }

    // ── Global Settings Logic ──────────────────────────────────────────────

    // null = use system default, true = dark, false = light
    private val _isDarkMode = MutableStateFlow<Boolean?>(null)
    val isDarkMode = _isDarkMode.asStateFlow()

    fun setDarkMode(enabled: Boolean?) {
        _isDarkMode.value = enabled
    }

    // 1.0f = normal. Range typically 0.8f to 1.5f
    private val _textSizeMultiplier = MutableStateFlow(1.0f)
    val textSizeMultiplier = _textSizeMultiplier.asStateFlow()

    fun setTextSizeMultiplier(multiplier: Float) {
        _textSizeMultiplier.value = multiplier
    }

    // ── History & Bookmarks Logic ───────────────────────────────────────────

    val history: StateFlow<List<HistoryEntity>> = repository.getHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    /** Observable list of all bookmarked books. */
    val bookmarks: StateFlow<List<BookmarkEntity>> = repository.getBookmarks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    /** Observable list of all books with notes. */
    val notes: StateFlow<List<NoteEntity>> = repository.getAllNotes()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // ── Actions ──────────────────────────────────────────────────────────────

    fun saveNote(bookId: Int, noteText: String) {
        viewModelScope.launch {
            repository.saveNote(bookId, noteText)
        }
    }

    fun getNoteFlow(bookId: Int): Flow<NoteEntity?> {
        return repository.getNoteFlow(bookId)
    }

    fun addHistory(bookId: Int) {
        viewModelScope.launch {
            repository.addHistory(bookId)
        }
    }

    fun clearHistory() {
        viewModelScope.launch {
            repository.clearHistory()
        }
    }

    fun deleteHistoryEntry(bookId: Int) {
        viewModelScope.launch {
            repository.deleteHistoryById(bookId)
        }
    }

    fun toggleBookmark(bookId: Int) {
        viewModelScope.launch {
            repository.toggleBookmark(bookId)
        }
    }

    fun isBookmarked(bookId: Int) = repository.isBookmarked(bookId)

    // ── Reading Progress ─────────────────────────────────────────────────────

    fun saveReadingProgress(bookId: Int, page: Int) {
        viewModelScope.launch {
            repository.saveReadingProgress(bookId, page)
        }
    }

    suspend fun getReadingProgress(bookId: Int): Int {
        return repository.getReadingProgress(bookId)
    }
}
