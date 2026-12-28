package com.birhane.medihaft.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.foundation.Image
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.birhane.medihaft.R
import com.birhane.medihaft.data.SampleBooks
import com.birhane.medihaft.model.Book
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

// ── Brand colour re-used locally ──────────────────────────────────────────────
private val Crimson = Color(0xFFC6154F)
private val CrimsonLight = Color(0xFFFDE8EF)

/**
 * Full-screen Book Detail page.
 *
 * Flow:  Home → (Check It) → BookDetailScreen → (አሁኑኑ አንብብ) → ReadingScreen
 *
 * @param bookId        ID of the book to display
 * @param onBackClick   Navigate back to the Home / previous screen
 * @param onReadClick   Navigate forward to the Reading view
 */
@Composable
fun BookDetailScreen(
    bookId: Int,
    isBookmarked: Boolean,
    allBooks: List<Book>,
    onBackClick: () -> Unit,
    onBookmarkToggle: () -> Unit,
    onDownloadClick: (Book) -> Unit,
    onReadClick: (Int) -> Unit,
    onFirstOpen: () -> Unit,
    modifier: Modifier = Modifier,
) {
    // Look the book up; fall back to the featured book if not found.
    val book = remember(bookId, allBooks) {
        allBooks.firstOrNull { it.id == bookId }
            ?: SampleBooks.featured
    }

    // Record this view in History
    androidx.compose.runtime.LaunchedEffect(bookId) {
        onFirstOpen()
    }

    // Warm parchment-like background so the screen blends with the app palette.
    val bgColor = MaterialTheme.colorScheme.background

    Box(
        modifier = modifier
            .fillMaxSize()
            .background(bgColor),
    ) {
        LazyColumn(modifier = Modifier.fillMaxSize()) {

            // ── 1. Cover Hero ───────────────────────────────────────────
            item { CoverHero(book = book) }

            // ── 2. Title / Author block ─────────────────────────────────
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .padding(top = 24.dp),
                    horizontalAlignment = Alignment.CenterHorizontally,
                ) {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.ExtraBold,
                        color = MaterialTheme.colorScheme.onBackground,
                        textAlign = TextAlign.Center,
                        fontFamily = AbyssinicaSIL,
                    )
                    Spacer(Modifier.height(6.dp))
                    Text(
                        text = book.author,
                        style = MaterialTheme.typography.bodyMedium,
                        color = Crimson,
                        fontWeight = FontWeight.Medium,
                        fontFamily = AbyssinicaSIL,
                    )
                }
            }

            // ── 3. Info Row (category · pages · year) ──────────────────
            item {
                InfoRow(
                    book = book,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                )
            }

            // ── 4. Primary CTA: አሁኑኑ አንብብ ────────────────────────────
            item {
                Button(
                    onClick = { onReadClick(book.id) },
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = Crimson,
                        contentColor = Color.White,
                    ),
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp)
                        .height(52.dp),
                ) {
                    Text(
                        text = stringResource(R.string.read_now),   // "አሁኑኑ አንብብ"
                        style = MaterialTheme.typography.bodyLarge,
                        fontWeight = FontWeight.Bold,
                        fontFamily = AbyssinicaSIL,
                    )
                }
            }

            // ── 5. Secondary CTAs: Download · Share ────────────────────
            item {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 12.dp),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    // Download
                    OutlinedButton(
                        onClick = { if (!book.isDownloaded) onDownloadClick(book) },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = if (book.isDownloaded) Crimson else MaterialTheme.colorScheme.onBackground,
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, if (book.isDownloaded) Crimson else MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Download,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = if (book.isDownloaded) Crimson else MaterialTheme.colorScheme.onBackground,
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = if (book.isDownloaded) stringResource(R.string.label_downloads) else stringResource(R.string.detail_download),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = AbyssinicaSIL,
                        )
                    }

                    // Share
                    OutlinedButton(
                        onClick = { /* TODO: share intent */ },
                        shape = RoundedCornerShape(8.dp),
                        colors = ButtonDefaults.outlinedButtonColors(
                            contentColor = MaterialTheme.colorScheme.onBackground,
                        ),
                        border = androidx.compose.foundation.BorderStroke(
                            1.dp, MaterialTheme.colorScheme.outline
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(44.dp),
                    ) {
                        Icon(
                            imageVector = Icons.Default.Share,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp),
                            tint = MaterialTheme.colorScheme.onBackground,
                        )
                        Spacer(Modifier.width(6.dp))
                        Text(
                            text = stringResource(R.string.detail_share),
                            style = MaterialTheme.typography.bodySmall,
                            fontFamily = AbyssinicaSIL,
                        )
                    }
                }
            }

            // ── Divider ─────────────────────────────────────────────────
            item {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                )
            }

            // ── 6. About the Author ─────────────────────────────────────
            item {
                AboutAuthorSection(
                    book = book,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                )
            }

            // ── Divider ─────────────────────────────────────────────────
            item {
                HorizontalDivider(
                    modifier = Modifier.padding(horizontal = 24.dp),
                    color = MaterialTheme.colorScheme.outline.copy(alpha = 0.4f),
                )
            }

            // ── 7. Summary ──────────────────────────────────────────────
            item {
                SummarySection(
                    book = book,
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 24.dp, vertical = 20.dp),
                )
            }

            // Bottom spacing so content clears the navigation bar.
            item { Spacer(Modifier.height(32.dp)) }
        }

        // ── Floating Header (back + bookmark) — drawn on top ───────────
        FloatingHeader(
            isBookmarked = isBookmarked,
            onBackClick = onBackClick,
            onBookmarkClick = onBookmarkToggle,
        )
    }
}

// ─────────────────────────────────────────────────────────────────────────────
// Sub-composables
// ─────────────────────────────────────────────────────────────────────────────

/**
 * Large gradient cover that fills the top of the screen.
 */
@Composable
private fun CoverHero(book: Book, modifier: Modifier = Modifier) {
    Box(
        modifier = modifier
            .fillMaxWidth()
            .height(300.dp)
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        Color(book.coverColor),
                        Color(book.coverColor).copy(alpha = 0.55f),
                    )
                )
            ),
        contentAlignment = Alignment.Center,
    ) {
        // Subtle ghost‐letter watermark
        Text(
            text = book.title.first().toString(),
            color = Color.White.copy(alpha = 0.08f),
            fontSize = 200.sp,
            fontWeight = FontWeight.Black,
            fontFamily = AbyssinicaSIL,
        )

        // Centred book cover or "spine" card
        Card(
            modifier = Modifier
                .width(140.dp)
                .height(200.dp)
                .shadow(elevation = 12.dp, shape = RoundedCornerShape(8.dp)),
            shape = RoundedCornerShape(8.dp),
        ) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                val coverRes = book.coverResId
                if (coverRes != null) {
                    Image(
                        painter = painterResource(id = coverRes),
                        contentDescription = book.title,
                        contentScale = ContentScale.Crop,
                        modifier = Modifier.fillMaxSize()
                    )
                } else {
                    Box(
                        modifier = Modifier
                            .fillMaxSize()
                            .background(
                                Brush.verticalGradient(
                                    colors = listOf(
                                        Color(book.coverColor).copy(alpha = 0.9f),
                                        Color(book.coverColor),
                                    )
                                )
                            ),
                        contentAlignment = Alignment.Center,
                    ) {
                        Text(
                            text = book.title.take(6),
                            color = Color.White.copy(alpha = 0.55f),
                            style = MaterialTheme.typography.headlineSmall,
                            fontWeight = FontWeight.Bold,
                            fontFamily = AbyssinicaSIL,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.padding(8.dp),
                        )
                    }
                }
            }
        }
    }
}

/**
 * Transparent row at the very top with back ← and bookmark icons.
 */
@Composable
private fun FloatingHeader(
    isBookmarked: Boolean,
    onBackClick: () -> Unit,
    onBookmarkClick: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val bookmarkTint by animateColorAsState(
        targetValue = if (isBookmarked) Crimson else Color.White,
        animationSpec = tween(300),
        label = "bookmark_tint",
    )

    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(top = 8.dp, start = 4.dp, end = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        // Back button
        IconButton(onClick = onBackClick) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = Color.White,
                    modifier = Modifier.size(20.dp),
                )
            }
        }

        // Bookmark toggle
        IconButton(onClick = onBookmarkClick) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(CircleShape)
                    .background(Color.Black.copy(alpha = 0.25f)),
                contentAlignment = Alignment.Center,
            ) {
                Icon(
                    imageVector = if (isBookmarked) Icons.Default.Bookmark
                    else Icons.Default.BookmarkBorder,
                    contentDescription = "Bookmark",
                    tint = bookmarkTint,
                    modifier = Modifier.size(20.dp),
                )
            }
        }
    }
}

/**
 * Horizontal info row: category chip · page count · publication year.
 */
@Composable
private fun InfoRow(book: Book, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .clip(RoundedCornerShape(12.dp))
            .background(MaterialTheme.colorScheme.surfaceVariant)
            .padding(vertical = 14.dp, horizontal = 8.dp),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        InfoCell(
            icon = "📚",
            label = stringResource(R.string.detail_category),
            value = book.category,
        )

        // Vertical divider
        Box(
            modifier = Modifier
                .width(1.dp)
                .height(36.dp)
                .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        )

        InfoCell(
            icon = "📄",
            label = stringResource(R.string.detail_pages),
            value = if (book.pageCount > 0) book.pageCount.toString() else "—",
        )

        Box(
            modifier = Modifier
                .width(1.dp)
                .height(36.dp)
                .background(MaterialTheme.colorScheme.outline.copy(alpha = 0.3f)),
        )

        InfoCell(
            icon = "📅",
            label = stringResource(R.string.detail_year),
            value = if (book.publicationYear > 0) book.publicationYear.toString() else "—",
        )
    }
}

@Composable
private fun InfoCell(icon: String, label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = icon, fontSize = 18.sp)
        Spacer(Modifier.height(4.dp))
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            fontWeight = FontWeight.Bold,
            color = Crimson,
            fontFamily = AbyssinicaSIL,
        )
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = AbyssinicaSIL,
        )
    }
}

/**
 * "ስለ ደራሲው" section with a circular avatar placeholder and bio text.
 */
@Composable
private fun AboutAuthorSection(book: Book, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        // Section label with a left crimson accent bar
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(20.dp)
                    .background(Crimson, RoundedCornerShape(2.dp)),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.detail_about_author),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = AbyssinicaSIL,
            )
        }

        Spacer(Modifier.height(16.dp))

        Row(verticalAlignment = Alignment.Top) {
            // Circular author avatar placeholder
            Box(
                modifier = Modifier
                    .size(56.dp)
                    .clip(CircleShape)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(book.coverColor),
                                Color(book.coverColor).copy(alpha = 0.7f),
                            )
                        )
                    )
                    .border(2.dp, Crimson.copy(alpha = 0.4f), CircleShape),
                contentAlignment = Alignment.Center,
            ) {
                Text(
                    text = book.author.first().toString(),
                    color = Color.White,
                    fontSize = 22.sp,
                    fontWeight = FontWeight.Bold,
                    fontFamily = AbyssinicaSIL,
                )
            }

            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    text = book.author,
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.SemiBold,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontFamily = AbyssinicaSIL,
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = book.authorBio.ifBlank {
                        "ስለ ደራሲው መረጃ አልተገኘም።"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    lineHeight = 20.sp,
                    fontFamily = AbyssinicaSIL,
                )
            }
        }
    }
}

/**
 * "ማጠቃለያ" section with book summary text.
 */
@Composable
private fun SummarySection(book: Book, modifier: Modifier = Modifier) {
    Column(modifier = modifier) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .width(4.dp)
                    .height(20.dp)
                    .background(Crimson, RoundedCornerShape(2.dp)),
            )
            Spacer(Modifier.width(8.dp))
            Text(
                text = stringResource(R.string.detail_summary),
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onBackground,
                fontFamily = AbyssinicaSIL,
            )
        }

        Spacer(Modifier.height(12.dp))

        Text(
            text = book.summary.ifBlank {
                "ይህ መጽሐፍ ስለ ኢትዮጵያ ሥነ ጽሑፍ ዓለም ትልቅ አስተዋጽኦ ያበረከተ ሥራ ነው።"
            },
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            lineHeight = 26.sp,
            fontFamily = AbyssinicaSIL,
        )
    }
}
