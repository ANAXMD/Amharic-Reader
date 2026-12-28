package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.runBlocking
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Assert.fail
import org.junit.Test

class BookDownloadHelperTest {

    @Test
    fun cloudBookWithChapters_savesChapterContentAndMarksDownloaded() = runBlocking {
        val book = Book(id = 1001, title = "Test Book", cloudId = "cloud-1", content = "short preview")
        var savedBook: Book? = null

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { "Chapter 1\n\nChapter 2" },
            saveLocally = { savedBook = it },
        )

        assertTrue(result.isSuccess)
        assertEquals("Chapter 1\n\nChapter 2", savedBook?.content)
        assertEquals(true, savedBook?.isDownloaded)
    }

    @Test
    fun cloudBookWhenFirestoreFails_doesNotFallbackOrMarkDownloaded() = runBlocking {
        val book = Book(id = 1002, title = "Failing Book", cloudId = "cloud-2", content = "existing preview")
        var savedCalled = false

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { throw RuntimeException("Network unavailable") },
            saveLocally = { savedCalled = true },
        )

        assertTrue(result.isFailure)
        assertFalse(savedCalled)
        assertEquals("Network unavailable", result.exceptionOrNull()?.message)
    }

    @Test
    fun cloudBookWithEmptyChaptersAndBlankContent_failsWithoutSaving() = runBlocking {
        val book = Book(id = 1003, title = "Empty Cloud Book", cloudId = "cloud-3", content = "   ")
        var savedCalled = false

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { "" },
            saveLocally = { savedCalled = true },
        )

        assertTrue(result.isFailure)
        assertFalse(savedCalled)
    }

    @Test
    fun cloudBookWithEmptyChaptersButInlineContent_failsWithoutSaving() = runBlocking {
        val book = Book(id = 1004, title = "Inline Cloud Book", cloudId = "cloud-4", content = "Sample preview text")
        var savedCalled = false

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { "" },
            saveLocally = { savedCalled = true },
        )

        assertTrue(result.isFailure)
        assertFalse(savedCalled)
    }

    @Test
    fun localSampleBookWithContent_savesLocallyWithoutCloudId() = runBlocking {
        val book = Book(id = 0, title = "Sample Book", cloudId = null, content = "Sample full text")
        var savedBook: Book? = null

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { error("Should not fetch cloud chapters when cloudId is null") },
            saveLocally = { savedBook = it },
        )

        assertTrue(result.isSuccess)
        assertEquals("Sample full text", savedBook?.content)
        assertEquals(true, savedBook?.isDownloaded)
    }

    @Test
    fun localBookWithoutContent_failsWithoutSaving() = runBlocking {
        val book = Book(id = 2, title = "Placeholder Book", cloudId = null, content = "")
        var savedCalled = false

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { "" },
            saveLocally = { savedCalled = true },
        )

        assertTrue(result.isFailure)
        assertFalse(savedCalled)
    }

    @Test
    fun localSaveFailure_returnsFailureAndDoesNotReportSuccess() = runBlocking {
        val book = Book(id = 1005, title = "Save Error Book", cloudId = "cloud-5")

        val result = BookDownloadHelper.downloadBook(
            book = book,
            fetchCloudChapters = { "Full chapter text" },
            saveLocally = { throw IllegalStateException("Disk full") },
        )

        assertTrue(result.isFailure)
        assertNull(result.getOrNull())
        assertEquals("Disk full", result.exceptionOrNull()?.message)
    }

    @Test
    fun cloudBookWhenFetchCancelled_rethrowsCancellationAndDoesNotSave() = runBlocking {
        val book = Book(id = 1006, title = "Cancelled Book", cloudId = "cloud-6")
        var savedCalled = false

        try {
            BookDownloadHelper.downloadBook(
                book = book,
                fetchCloudChapters = { throw CancellationException("Job cancelled") },
                saveLocally = { savedCalled = true },
            )
            fail("Expected CancellationException to be rethrown")
        } catch (_: CancellationException) {
            // Expected propagation
        }

        assertFalse(savedCalled)
    }
}
