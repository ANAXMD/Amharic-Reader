package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import kotlinx.coroutines.CancellationException

/**
 * Coordinates fetching full book content and persisting a downloaded [Book] locally.
 *
 * Ensures a book is only marked `isDownloaded = true` after its content has been
 * retrieved without error and saved to local storage.
 */
object BookDownloadHelper {

    suspend fun downloadBook(
        book: Book,
        fetchCloudChapters: suspend (String) -> String,
        saveLocally: suspend (Book) -> Unit,
    ): Result<Book> {
        return try {
            val cloudId = book.cloudId
            val resolvedContent = if (cloudId != null) {
                val chaptersContent = fetchCloudChapters(cloudId)
                if (chaptersContent.isNotBlank()) {
                    chaptersContent
                } else {
                    return Result.failure(
                        IllegalStateException("No downloadable content available for \"${book.title}\".")
                    )
                }
            } else {
                if (book.content.isNotBlank()) {
                    book.content
                } else {
                    return Result.failure(
                        IllegalStateException("No downloadable content available for \"${book.title}\".")
                    )
                }
            }

            val downloadedBook = book.copy(
                content = resolvedContent,
                isDownloaded = true,
            )
            saveLocally(downloadedBook)
            Result.success(downloadedBook)
        } catch (ce: CancellationException) {
            throw ce
        } catch (e: Exception) {
            Result.failure(e)
        }
    }
}
