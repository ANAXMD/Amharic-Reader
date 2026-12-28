package com.birhane.medihaft.ui.screens

import com.birhane.medihaft.model.Book
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.GridItemSpan
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.SearchOff
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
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
import com.birhane.medihaft.data.SampleBooks
import com.birhane.medihaft.ui.MainViewModel
import com.birhane.medihaft.ui.components.AppTopBar
import com.birhane.medihaft.ui.components.BookGridItem
import com.birhane.medihaft.ui.components.CategoryChips
import com.birhane.medihaft.ui.components.HeroCard
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

// Brand colour reused locally
private val Crimson = Color(0xFFC6154F)

/**
 * Home / Discovery screen — ቤቱ
 *
 * Layout (top → bottom) in normal mode:
 *  1. TopBar    — logo · "ብርሃን መጻሕፍት" · 🔍 search icon
 *  2. HeroCard  — featured book with "ተመልከት" CTA
 *  3. Chips     — horizontal category selector
 *  4. BookGrid  — 2-column grid of books filtered by category
 *
 * In search mode:
 *  1. TopBar    — auto-focused TextField with crimson cursor · ✕ close icon
 *  4. BookGrid  — filtered by title/author, no Hero or Chips
 *  -  Empty state when query matches nothing
 */
@Composable
fun HomeScreen(
    viewModel: MainViewModel,
    onBookClick: (Int) -> Unit,
    modifier: Modifier = Modifier
) {
    var selectedCategory by remember { mutableIntStateOf(0) }
    var searchQuery by remember { mutableStateOf("") }
    var isSearchMode by remember { mutableStateOf(false) }

    val allBooks by viewModel.libraryBooks.collectAsState()

    // ── Filter logic ────────────────────────────────────────────────────────
    val filteredBooks = remember(selectedCategory, searchQuery, allBooks) {
        val baseList = if (selectedCategory == 0) {
            allBooks
        } else {
            val categoryLabel = SampleBooks.categories[selectedCategory]
            allBooks.filter { it.category == categoryLabel }
        }

        if (searchQuery.isEmpty()) {
            baseList
        } else {
            baseList.filter { book ->
                book.title.contains(searchQuery, ignoreCase = true) ||
                book.author.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    Column(modifier = modifier.fillMaxSize()) {

        // ── Top Bar ─────────────────────────────────────────────────────────
        AppTopBar(
            title = stringResource(R.string.title_home),
            isSearchMode = isSearchMode,
            searchQuery = searchQuery,
            onSearchQueryChange = { searchQuery = it },
            onSearchModeChange = {
                isSearchMode = it
                if (!it) searchQuery = ""   // clear text when exiting search
            },
        )

        // ── Empty State ──────────────────────────────────────────────────────
        if (isSearchMode && searchQuery.isNotEmpty() && filteredBooks.isEmpty()) {
            EmptySearchState(modifier = Modifier.fillMaxSize())
            return@Column
        }

        // ── Scrollable Content ───────────────────────────────────────────────
        LazyVerticalGrid(
            columns = GridCells.Fixed(2),
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(
                start = 16.dp,
                end = 16.dp,
                top = 8.dp,
                bottom = 24.dp,
            ),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp),
        ) {
            // Hide Hero + Chips while typing so results are the clear focus
            if (!isSearchMode) {
                // ── 1. Hero Card (full-width) ──────────────────────────────
                item(span = { GridItemSpan(maxLineSpan) }) {
                    // Resolve the hero book by title; fall back to
                    // SampleBooks.featured (guaranteed non-null) so the card
                    // always renders even if the catalogue ever changes.
                    val heroBook = remember(allBooks) {
                        allBooks.find { it.title == "ፍቅር እስከ መቃብር" }
                            ?: allBooks.firstOrNull()
                            ?: SampleBooks.featured
                    }

                    // Observe the live DB bookmark state for this book.
                    // Reacts instantly whenever toggleBookmark() writes to Room.
                    val isHeroBookmarked by viewModel
                        .isBookmarked(heroBook.id)
                        .collectAsState(initial = false)

                    HeroCard(
                        book = heroBook,
                        isBookmarked = isHeroBookmarked,
                        onReadClick = { onBookClick(heroBook.id) },
                        onBookmarkToggle = { viewModel.toggleBookmark(heroBook.id) },
                    )
                }

                // ── 2. Category Chips (full-width) ─────────────────────────
                item(span = { GridItemSpan(maxLineSpan) }) {
                    CategoryChips(
                        categories = SampleBooks.categories,
                        selectedIndex = selectedCategory,
                        onSelect = { selectedCategory = it },
                    )
                }
            }

            // ── 3. Book Grid Items ─────────────────────────────────────────
            items(
                items = filteredBooks,
                key = { it.id },
            ) { book ->
                BookGridItem(
                    book = book,
                    onClick = { onBookClick(book.id) },
                )
            }
        }
    }
}

/**
 * Centered empty-state shown when the search query returns zero results.
 * Displays a muted icon and the Amharic label "ምንም መጽሐፍ አልተገኘም".
 */
@Composable
private fun EmptySearchState(modifier: Modifier = Modifier) {
    Box(
        modifier = modifier.padding(32.dp),
        contentAlignment = Alignment.Center,
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
        ) {
            Icon(
                imageVector = Icons.Outlined.SearchOff,
                contentDescription = null,
                modifier = Modifier.size(72.dp),
                tint = Crimson.copy(alpha = 0.35f),
            )

            Spacer(Modifier.height(16.dp))

            Text(
                text = stringResource(R.string.no_books_found),  // "ምንም መጽሐፍ አልተገኘም"
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold,
                color = MaterialTheme.colorScheme.onBackground.copy(alpha = 0.55f),
                textAlign = TextAlign.Center,
                fontFamily = AbyssinicaSIL,
            )
        }
    }
}

