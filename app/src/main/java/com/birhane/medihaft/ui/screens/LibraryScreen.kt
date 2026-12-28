package com.birhane.medihaft.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.outlined.Bookmarks
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SecondaryTabRow
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRowDefaults.SecondaryIndicator
import androidx.compose.material3.TabRowDefaults.tabIndicatorOffset
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.birhane.medihaft.R
import com.birhane.medihaft.model.Book
import com.birhane.medihaft.data.db.BookmarkEntity
import com.birhane.medihaft.data.db.NoteEntity
import com.birhane.medihaft.ui.components.BookmarkCard
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

private val Crimson = Color(0xFFC6154F)

/**
 * Library Screen — ቤተ-መጻሕፍት
 * Displays bookmarks and annotations.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LibraryScreen(
    bookmarks: List<BookmarkEntity>,
    notes: List<NoteEntity>,
    allBooks: List<Book>,
    onBookClick: (Int) -> Unit,
    onDownloadClick: (Book) -> Unit,
    isDownloadsOnly: Boolean = false,
    modifier: Modifier = Modifier
) {
    var selectedTabIndex by remember { mutableIntStateOf(0) }
    val tabs = listOf(R.string.tab_bookmarks, R.string.tab_annotations)

    val filteredBooks = if (isDownloadsOnly) {
        allBooks.filter { it.isDownloaded }
    } else emptyList()

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (isDownloadsOnly) stringResource(R.string.label_downloads)
                               else stringResource(R.string.title_library),
                        style = MaterialTheme.typography.headlineMedium,
                        color = Crimson,
                        fontWeight = FontWeight.Bold,
                        fontFamily = AbyssinicaSIL,
                    )
                },
                actions = {
                    IconButton(onClick = { /* TODO: Search in library */ }) {
                        Icon(
                            imageVector = Icons.Default.Search,
                            contentDescription = stringResource(R.string.action_search),
                            tint = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.background
                )
            )
        },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            // ── Section 1: Sub-Tabs ────────────────────────────────────
            if (!isDownloadsOnly) {
                androidx.compose.material3.TabRow(
                    selectedTabIndex = selectedTabIndex,
                    containerColor = MaterialTheme.colorScheme.background,
                    contentColor = Crimson,
                    indicator = { tabPositions ->
                        androidx.compose.material3.TabRowDefaults.SecondaryIndicator(
                            modifier = Modifier.tabIndicatorOffset(tabPositions[selectedTabIndex]),
                            color = Crimson
                        )
                    },
                    divider = {}
                ) {
                    tabs.forEachIndexed { index, titleResId ->
                        Tab(
                            selected = selectedTabIndex == index,
                            onClick = { selectedTabIndex = index },
                            text = {
                                Text(
                                    text = stringResource(titleResId),
                                    style = MaterialTheme.typography.bodyMedium,
                                    fontWeight = if (selectedTabIndex == index) FontWeight.Bold else FontWeight.Normal,
                                    color = if (selectedTabIndex == index) Crimson else MaterialTheme.colorScheme.onSurfaceVariant,
                                    fontFamily = AbyssinicaSIL,
                                )
                            }
                        )
                    }
                }
            }

            // ── Section 2: Bookmark List / Downloads ──────────────────
            if (isDownloadsOnly) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredBooks) { book ->
                        BookmarkCard(
                            book = book,
                            modifier = Modifier.clickable { onBookClick(book.id) },
                            onDownloadClick = if (!book.isDownloaded) { { onDownloadClick(book) } } else null
                        )
                    }
                }
            } else if (selectedTabIndex == 0) {
                if (bookmarks.isEmpty()) {
                    EmptyBookmarksState(modifier = Modifier.fillMaxSize())
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = stringResource(R.string.recent_bookmarks),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 8.dp),
                                fontFamily = AbyssinicaSIL,
                            )
                        }
                        items(bookmarks) { entity ->
                            val book = remember(entity.bookId, allBooks) {
                                allBooks.find { it.id == entity.bookId }
                            }
                            if (book != null) {
                                BookmarkCard(
                                    book = book,
                                    modifier = Modifier.clickable { onBookClick(book.id) },
                                    onDownloadClick = if (!book.isDownloaded) { { onDownloadClick(book) } } else null
                                )
                            }
                        }
                    }
                }
            } else {
                // ── Section 3: Notes List ────────────────────────────────
                if (notes.isEmpty()) {
                    EmptyNotesState(modifier = Modifier.fillMaxSize())
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Text(
                                text = stringResource(R.string.tab_annotations),
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant,
                                modifier = Modifier.padding(bottom = 8.dp),
                                fontFamily = AbyssinicaSIL,
                            )
                        }
                        items(notes) { entity ->
                            val book = remember(entity.bookId, allBooks) {
                                allBooks.find { it.id == entity.bookId }
                            }
                            if (book != null) {
                                BookmarkCard(
                                    book = book,
                                    modifier = Modifier.clickable { onBookClick(book.id) },
                                    onDownloadClick = if (!book.isDownloaded) { { onDownloadClick(book) } } else null
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun EmptyNotesState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Bookmarks,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = Crimson.copy(alpha = 0.25f)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.no_annotations),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                fontFamily = AbyssinicaSIL,
            )
        }
    }
}

@Composable
private fun EmptyBookmarksState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(32.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Icon(
                imageVector = Icons.Outlined.Bookmarks,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = Crimson.copy(alpha = 0.25f)
            )
            Spacer(Modifier.height(16.dp))
            Text(
                text = stringResource(R.string.no_bookmarks), // "ምንም የተቀመጡ መጽሐፍት የሉም"
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                fontFamily = AbyssinicaSIL,
            )
        }
    }
}

/**
 * Custom tab indicator mask helper (Material 2 style indicator in Material 3).
 * Simplified here just for visual demonstration.
 */
@Composable
fun Modifier.tabMask(): Modifier = this.padding(horizontal = 32.dp)

