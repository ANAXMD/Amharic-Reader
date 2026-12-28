package com.birhane.medihaft.data

import com.birhane.medihaft.model.Book
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.awaitCancellation
import kotlinx.coroutines.cancel
import kotlinx.coroutines.channels.awaitClose
import kotlinx.coroutines.coroutineScope
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.callbackFlow
import kotlinx.coroutines.flow.flow
import kotlinx.coroutines.flow.onCompletion
import kotlinx.coroutines.launch
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeout
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test
import java.util.Collections
import java.util.concurrent.atomic.AtomicInteger

class CloudCatalogSyncControllerTest {

    @Test
    fun initialSyncReceivesSnapshots_andKeepsCatalogErrorNull() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val received = CompletableDeferred<List<Book>>()
        val sampleBook = Book(id = 0, title = "Cloud Book", cloudId = "c1")

        val controller = CloudCatalogSyncController(
            scope = scope,
            cloudBooksFlow = {
                callbackFlow {
                    trySend(listOf(sampleBook))
                    awaitClose { }
                }
            },
            onCloudBooks = { received.complete(it) },
        )

        controller.startOrRetrySync()

        val books = withTimeout(2_000) { received.await() }
        assertEquals("Cloud Book", books.single().title)
        assertNull(controller.catalogError.value)
        scope.cancel()
    }

    @Test
    fun listenerFailure_setsCatalogError_andRetryRecoversAndClearsError() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val attempt = AtomicInteger(0)
        val firstClosed = CompletableDeferred<Unit>()
        val recovered = CompletableDeferred<List<Book>>()

        val controller = CloudCatalogSyncController(
            scope = scope,
            cloudBooksFlow = {
                callbackFlow {
                    val current = attempt.incrementAndGet()
                    if (current == 1) {
                        close(RuntimeException("Firestore unavailable"))
                    } else {
                        trySend(listOf(Book(id = 0, title = "Recovered Book", cloudId = "c2")))
                    }
                    awaitClose {
                        if (current == 1) firstClosed.complete(Unit)
                    }
                }
            },
            onCloudBooks = { recovered.complete(it) },
        )

        controller.startOrRetrySync()
        withTimeout(2_000) { firstClosed.await() }
        while (controller.catalogError.value == null) {
            delay(10)
        }
        assertTrue(controller.catalogError.value!!.contains("Firestore unavailable"))

        controller.startOrRetrySync()
        val books = withTimeout(2_000) { recovered.await() }
        assertEquals("Recovered Book", books.single().title)
        assertNull(controller.catalogError.value)
        scope.cancel()
    }

    @Test
    fun retryWaitsForPreviousListenerCleanupBeforeStartingReplacement() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val events = Collections.synchronizedList(mutableListOf<String>())
        val firstStarted = CompletableDeferred<Unit>()
        val secondStarted = CompletableDeferred<Unit>()
        val attempt = AtomicInteger(0)

        val controller = CloudCatalogSyncController(
            scope = scope,
            cloudBooksFlow = {
                callbackFlow {
                    val current = attempt.incrementAndGet()
                    events.add("start-$current")
                    if (current == 1) firstStarted.complete(Unit)
                    if (current == 2) secondStarted.complete(Unit)
                    awaitClose {
                        if (current == 1) {
                            Thread.sleep(40)
                        }
                        events.add("close-$current")
                    }
                }
            },
            onCloudBooks = { },
        )

        controller.startOrRetrySync()
        withTimeout(2_000) { firstStarted.await() }

        controller.startOrRetrySync()
        withTimeout(2_000) { secondStarted.await() }

        assertEquals(listOf("start-1", "close-1", "start-2"), events)
        scope.cancel()
    }

    @Test
    fun concurrentRetryRequests_neverCreateOverlappingListeners() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val activeListeners = AtomicInteger(0)
        val maxConcurrentListeners = AtomicInteger(0)
        val startedCount = AtomicInteger(0)
        val closedCount = AtomicInteger(0)

        val controller = CloudCatalogSyncController(
            scope = scope,
            cloudBooksFlow = {
                callbackFlow {
                    val active = activeListeners.incrementAndGet()
                    maxConcurrentListeners.updateAndGet { prev -> maxOf(prev, active) }
                    startedCount.incrementAndGet()
                    awaitClose {
                        activeListeners.decrementAndGet()
                        closedCount.incrementAndGet()
                    }
                }
            },
            onCloudBooks = { },
        )

        coroutineScope {
            repeat(10) {
                launch(Dispatchers.Default) {
                    controller.startOrRetrySync()
                }
            }
        }

        // Wait until at least one listener is active and all launched retries settle.
        withTimeout(2_000) {
            while (startedCount.get() == 0) {
                delay(10)
            }
            delay(100)
        }

        assertEquals(1, maxConcurrentListeners.get())
        assertEquals(1, activeListeners.get())
        assertEquals(startedCount.get() - 1, closedCount.get())

        scope.cancel()
        withTimeout(2_000) {
            while (activeListeners.get() != 0) {
                delay(10)
            }
        }
        assertEquals(startedCount.get(), closedCount.get())
    }

    @Test
    fun staleCollectorFailure_doesNotOverwriteNewerSyncResult() = runBlocking {
        val scope = CoroutineScope(SupervisorJob() + Dispatchers.Default)
        val attempt = AtomicInteger(0)
        val onErrorCalls = AtomicInteger(0)
        val firstStarted = CompletableDeferred<Unit>()
        val staleExceptionReachedCatch = CompletableDeferred<Unit>()
        val secondDelivered = CompletableDeferred<List<Book>>()

        val controller = CloudCatalogSyncController(
            scope = scope,
            cloudBooksFlow = {
                val current = attempt.incrementAndGet()
                if (current == 1) {
                    flow<List<Book>> {
                        firstStarted.complete(Unit)
                        try {
                            awaitCancellation()
                        } finally {
                            throw RuntimeException("Stale collector failure")
                        }
                    }.onCompletion { cause ->
                        if (cause is RuntimeException && cause.message == "Stale collector failure") {
                            staleExceptionReachedCatch.complete(Unit)
                        }
                    }
                } else {
                    callbackFlow {
                        trySend(listOf(Book(id = 0, title = "Fresh Book", cloudId = "c3")))
                        awaitClose { }
                    }
                }
            },
            onCloudBooks = { books ->
                secondDelivered.complete(books)
            },
            onError = { onErrorCalls.incrementAndGet() },
        )

        controller.startOrRetrySync()
        withTimeout(2_000) { firstStarted.await() }

        controller.startOrRetrySync()
        withTimeout(2_000) { staleExceptionReachedCatch.await() }
        val books = withTimeout(2_000) { secondDelivered.await() }

        assertEquals("Fresh Book", books.single().title)
        assertEquals(0, onErrorCalls.get())
        assertNull(controller.catalogError.value)
        scope.cancel()
    }
}
