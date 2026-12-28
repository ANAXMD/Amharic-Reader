package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.cancelAndJoin
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import kotlinx.coroutines.sync.Mutex
import kotlinx.coroutines.sync.withLock
import java.util.concurrent.atomic.AtomicLong

/**
 * Manages a single active cloud catalogue collection in [scope], serializing
 * retry attempts via [syncMutex] and guarding against stale collectors.
 */
class CloudCatalogSyncController(
    private val scope: CoroutineScope,
    private val cloudBooksFlow: () -> Flow<List<Book>>,
    private val onCloudBooks: (List<Book>) -> Unit,
    private val onError: (Throwable) -> Unit = {},
) {
    private val syncMutex = Mutex()
    private val generation = AtomicLong(0L)
    private var cloudBooksJob: Job? = null

    private val _catalogError = MutableStateFlow<String?>(null)
    val catalogError: StateFlow<String?> = _catalogError.asStateFlow()

    fun clearCatalogError() {
        _catalogError.value = null
    }

    /**
     * Cancels and joins any active cloud catalogue collection (waiting for
     * `awaitClose` cleanup) before starting a fresh collection.
     */
    fun startOrRetrySync() {
        val myGeneration = generation.incrementAndGet()
        scope.launch {
            syncMutex.withLock {
                if (myGeneration != generation.get()) return@withLock

                cloudBooksJob?.cancelAndJoin()
                _catalogError.value = null

                cloudBooksJob = scope.launch {
                    cloudBooksFlow()
                        .catch { e ->
                            if (e is CancellationException) throw e
                            if (myGeneration == generation.get()) {
                                onError(e)
                                _catalogError.value = e.message?.takeIf { it.isNotBlank() }
                                    ?.let { "Cloud catalogue sync failed: $it" }
                                    ?: "Unable to sync cloud catalogue. Showing offline books."
                            }
                        }
                        .collect { cloudBooks ->
                            if (myGeneration == generation.get()) {
                                _catalogError.value = null
                                onCloudBooks(cloudBooks)
                            }
                        }
                }
            }
        }
    }
}
