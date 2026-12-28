package com.birhane.medihaft.data

import android.util.Log
import com.birhane.medihaft.model.Book
import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.tasks.await

class FirebaseRepository {
    private val firestore = FirebaseFirestore.getInstance()

    fun getCloudBooks(): Flow<List<Book>> = callbackFlow {
        val subscription = firestore.collection("Books")
            .addSnapshotListener { snapshot, error ->
                if (error != null) {
                    Log.e("FIREBASE_REPO", "Snapshot error: ${error.message}")
                    close(error)
                    return@addSnapshotListener
                }

                val books = snapshot?.documents?.mapNotNull { doc ->
                    try {
                        val title  = doc.getString("Title") ?: doc.getString("title") ?: "Unknown Title"
                        val author = doc.getString("Author") ?: doc.getString("author") ?: "Unknown Author"

                        Book(
                            id              = 0, 
                            title           = title,
                            author          = author,
                            category        = doc.getString("Category") ?: doc.getString("category") ?: "",
                            authorBio       = doc.getString("AuthorBio") ?: "",
                            summary         = doc.getString("Summary") ?: "",
                            content         = doc.getString("Content") ?: "",
                            cloudId         = doc.id
                        )
                    } catch (e: Exception) {
                        Log.e("FIREBASE_REPO", "Failed to map document ${doc.id}: ${e.message}")
                        null
                    }
                } ?: emptyList()

                trySend(books)
            }

        awaitClose { subscription.remove() }
    }

    /**
     * Fetches all content and organizes it numerically by chapter/page number.
     * Propagates Firestore errors so callers can handle failed downloads explicitly.
     */
    suspend fun fetchFullContent(cloudId: String?): String {
        if (cloudId == null) return ""
        return try {
            val snapshot = firestore
                .collection("Books")
                .document(cloudId)
                .collection("Chapters")
                .get()
                .await()

            // Helper to extract the first number from a string (e.g. "Page10" -> 10)
            fun extractNumber(s: String): Int {
                return "\\d+".toRegex().find(s)?.value?.toInt() ?: 0
            }

            // 1. Sort the DOCUMENTS by the number in their name (Ch1, Ch2...)
            val sortedDocs = snapshot.documents.sortedBy { extractNumber(it.id) }

            // 2. Join the content
            sortedDocs.joinToString("\n\n") { doc ->
                // Also sort the FIELDS inside the document numerically (Page1, Page2...)
                val fields = doc.data ?: emptyMap()
                val sortedFieldValues = fields.keys
                    .filter { fields[it] is String }
                    .sortedBy { extractNumber(it) }
                    .map { fields[it] as String }

                sortedFieldValues.joinToString("\n\n")
            }
        } catch (e: Exception) {
            Log.e("FIREBASE_REPO", "Error fetching content: ${e.message}")
            throw e
        }
    }
}
