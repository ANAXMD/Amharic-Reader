package com.birhane.medihaft.ui.components

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.ui.res.stringResource
import com.birhane.medihaft.R
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.birhane.medihaft.model.Book
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

/**
 * Large featured-book hero card shown at the top of the Home screen.
 *
 * @param book              The featured book to display
 * @param isBookmarked      Whether the book is currently in the DB bookmark list
 * @param onReadClick       Callback when "አሁን አንብብ" is tapped
 * @param onBookmarkToggle  Callback to toggle the bookmark state in the DB
 */
@Composable
fun HeroCard(
    book: Book,
    isBookmarked: Boolean = false,
    onReadClick: () -> Unit = {},
    onBookmarkToggle: () -> Unit = {},
    modifier: Modifier = Modifier,
) {
    Card(
        modifier = modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp),
        shape = RoundedCornerShape(4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface,
        ),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
    ) {
        Column {
            // ── Cover image area ─────────────────────────────────────────
            // No contentAlignment here so the decorative letter and the
            // bookmark overlay button can each use their own Alignment.
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(200.dp)
                    .clip(RoundedCornerShape(topStart = 4.dp, topEnd = 4.dp))
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(
                                Color(book.coverColor),
                                Color(book.coverColor).copy(alpha = 0.7f),
                            )
                        )
                    ),
            ) {
                // Book initial — large decorative character, centered
                Text(
                    text = book.title.first().toString(),
                    style = MaterialTheme.typography.headlineLarge.copy(
                        fontSize = MaterialTheme.typography.headlineLarge.fontSize * 2.5,
                        fontWeight = FontWeight.Bold,
                        fontFamily = AbyssinicaSIL,
                    ),
                    color = Color.White.copy(alpha = 0.25f),
                    modifier = Modifier.align(Alignment.Center),
                )

                // ── Bookmark overlay button ────────────────────────────
                // Floats in the top-right corner of the cover.
                // Tapping it calls onBookmarkToggle which hits the DB via
                // MainViewModel.toggleBookmark — no local state needed here.
                IconButton(
                    onClick = onBookmarkToggle,
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(4.dp)
                        .size(40.dp)
                ) {
                    Icon(
                        imageVector = if (isBookmarked)
                            Icons.Filled.Bookmark
                        else
                            Icons.Outlined.BookmarkBorder,
                        contentDescription = if (isBookmarked)
                            "Remove bookmark"
                        else
                            "Add bookmark",
                        tint = Color.White,
                        modifier = Modifier.size(24.dp),
                    )
                }
            }

            // ── Text content ─────────────────────────────────────────────
            Column(
                modifier = Modifier.padding(16.dp),
            ) {
                Text(
                    text = stringResource(R.string.featured_label),
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Medium,
                    fontFamily = AbyssinicaSIL,
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    text = book.title,
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                    fontWeight = FontWeight.Bold,
                    fontFamily = AbyssinicaSIL,
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    text = book.author,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                    fontFamily = AbyssinicaSIL,
                )

                Spacer(Modifier.height(16.dp))

                Button(
                    onClick = onReadClick,
                    shape = RoundedCornerShape(8.dp),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = MaterialTheme.colorScheme.primary,
                        contentColor = MaterialTheme.colorScheme.onPrimary,
                    ),
                    modifier = Modifier.height(48.dp),
                ) {
                    Text(
                        text = stringResource(R.string.read_now),
                        style = MaterialTheme.typography.bodyMedium,
                        fontWeight = FontWeight.SemiBold,
                        fontFamily = AbyssinicaSIL,
                    )
                }
            }
        }
    }
}
