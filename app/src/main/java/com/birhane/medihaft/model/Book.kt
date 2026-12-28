package com.birhane.medihaft.model

import androidx.annotation.DrawableRes
import androidx.room.Entity
import androidx.room.Ignore
import androidx.room.PrimaryKey
import com.google.firebase.firestore.PropertyName

/**
 * Represents a single book in the library.
 *
 * @param id              Unique identifier
 * @param title           Amharic book title
 * @param author          Author name
 * @param category        Genre/category key (maps to chip labels)
 * @param coverColor      Fallback tint when no cover image is available (ARGB long)
 * @param pageCount       Number of pages in the book
 * @param publicationYear Year the book was first published
 * @param authorBio       Short biography of the author
 * @param summary         Plot / content summary of the book
 */
@Entity(tableName = "books")
data class Book(
    @PrimaryKey 
    @get:PropertyName("id") @set:PropertyName("id")
    var id: Int = 0,

    @get:PropertyName("Title") @set:PropertyName("Title")
    var title: String = "",

    @get:PropertyName("Author") @set:PropertyName("Author")
    var author: String = "",

    @get:PropertyName("Category") @set:PropertyName("Category")
    var category: String = "",

    @get:PropertyName("CoverColor") @set:PropertyName("CoverColor")
    var coverColor: Long = 0xFF4A3728,

    @Ignore @DrawableRes 
    var coverResId: Int? = null,

    @get:PropertyName("PageCount") @set:PropertyName("PageCount")
    var pageCount: Int = 0,

    @get:PropertyName("PublicationYear") @set:PropertyName("PublicationYear")
    var publicationYear: Int = 0,

    @get:PropertyName("AuthorBio") @set:PropertyName("AuthorBio")
    var authorBio: String = "",

    @get:PropertyName("Summary") @set:PropertyName("Summary")
    var summary: String = "",

    @get:PropertyName("Content") @set:PropertyName("Content")
    var content: String = "",

    @get:PropertyName("isDownloaded") @set:PropertyName("isDownloaded")
    var isDownloaded: Boolean = false,

    @get:PropertyName("cloudId") @set:PropertyName("cloudId")
    var cloudId: String? = null
) {
    // Secondary constructor for Room since @Ignore is used on coverResId
    constructor(
        id: Int,
        title: String,
        author: String,
        category: String,
        coverColor: Long,
        pageCount: Int,
        publicationYear: Int,
        authorBio: String,
        summary: String,
        content: String,
        isDownloaded: Boolean,
        cloudId: String?
    ) : this(
        id, title, author, category, coverColor, null,
        pageCount, publicationYear, authorBio, summary, content, isDownloaded, cloudId
    )
}

/**
 * Represents a record of a book that was recently read.
 */
data class HistoryEntry(
    val id: Int,
    val book: Book,
    val timestamp: String // Simplified relative timestamp e.g. "ከ2 ሰዓት በፊት"
)

/**
 * Represents a saved bookmark/location in a book.
 */
data class BookmarkEntry(
    val id: Int,
    val book: Book,
    val chapterTitle: String,
    val pageNumber: Int? = null
)
