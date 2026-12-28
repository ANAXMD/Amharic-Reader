package com.birhane.medihaft.ui.screens

import com.birhane.medihaft.model.Book
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.outlined.History
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.birhane.medihaft.R
import com.birhane.medihaft.data.SampleBooks
import com.birhane.medihaft.data.db.HistoryEntity
import com.birhane.medihaft.ui.components.HistoryListItem
import com.birhane.medihaft.ui.components.StatCard
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

private val Crimson = Color(0xFFC6154F)

/**
 * History Screen — ታሪክ
 * Displays recently read books and stats.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HistoryScreen(
    history: List<HistoryEntity>,
    allBooks: List<Book>,
    onClearHistory: () -> Unit,
    onDeleteEntry: (Int) -> Unit,
    onBookClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = stringResource(R.string.title_history),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Crimson,
                        fontWeight = FontWeight.Bold,
                        fontFamily = AbyssinicaSIL,
                    )
                },
                actions = {
                    if (history.isNotEmpty()) {
                        IconButton(onClick = onClearHistory) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = stringResource(R.string.clear_history),
                                tint = Crimson
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        if (history.isEmpty()) {
            EmptyHistoryState(modifier = Modifier.fillMaxSize().padding(innerPadding))
        } else {
            LazyColumn(
                modifier = modifier
                    .fillMaxSize()
                    .padding(innerPadding),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                // ── Section 1: History List ────────────────────────────────
                items(history) { entry ->
                    // Check allBooks first, then fall back to the featured book
                    val book = remember(entry.bookId, allBooks) {
                        allBooks.find { it.id == entry.bookId }
                            ?: SampleBooks.featured.takeIf { it.id == entry.bookId }
                    }
                    if (book != null) {
                        HistoryListItem(
                            book = book,
                            timestamp = "Just now",
                            onDelete = { onDeleteEntry(entry.bookId) },
                            modifier = Modifier.clickable { onBookClick(book.id) }
                        )
                    }
                }

                item {
                    Spacer(Modifier.height(32.dp))
                    
                    // ── Section 2: Stats Cards ──────────────────────────────
                    val readTimeHours = if (history.size > 1) {
                        val first = history.minOf { it.timestamp }
                        val last = history.maxOf { it.timestamp }
                        val diffMillis = last - first
                        ((diffMillis / (1000 * 60 * 60)).coerceAtLeast(1L)).toString()
                    } else if (history.isNotEmpty()) {
                        "1"
                    } else {
                        "0"
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(16.dp)
                    ) {
                        StatCard(
                            value = history.size.toString(),
                            label = stringResource(R.string.stat_viewed_label),
                            containerColor = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.5f),
                            contentColor = Crimson,
                            modifier = Modifier.weight(1f)
                        )
                        StatCard(
                            value = readTimeHours,
                            label = stringResource(R.string.stat_reading_time_label),
                            containerColor = Crimson,
                            contentColor = Color.White,
                            modifier = Modifier.weight(1f)
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyHistoryState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.History,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = Crimson.copy(alpha = 0.25f)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.no_history), // "ታሪክ የለም"
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                fontFamily = AbyssinicaSIL,
            )
        }
    }
}

