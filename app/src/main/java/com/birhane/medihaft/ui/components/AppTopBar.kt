package com.birhane.medihaft.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.outlined.Star
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TextFieldDefaults
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.birhane.medihaft.R
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

// Brand colour used for cursor and active states
private val Crimson = Color(0xFFC6154F)

/**
 * Refined Top Bar with Birhane Logo and functional search.
 *
 * Behaviour:
 *  - Clicking 🔍 switches to search mode: title is replaced by an auto-focused TextField.
 *  - Typing filters the grid in real time via [onSearchQueryChange].
 *  - Pressing ✕ (or keyboard back) clears the query and exits search mode.
 *
 * @param title               Default centered title text
 * @param isSearchMode        Whether the search bar should be visible
 * @param searchQuery         Current text in the search bar
 * @param onSearchQueryChange Callback when search text changes
 * @param onSearchModeChange  Callback to toggle search mode
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppTopBar(
    title: String,
    isSearchMode: Boolean = false,
    searchQuery: String = "",
    onSearchQueryChange: (String) -> Unit = {},
    onSearchModeChange: (Boolean) -> Unit = {},
    showSearchIcon: Boolean = true,
    modifier: Modifier = Modifier,
) {
    val focusManager = LocalFocusManager.current

    TopAppBar(
        modifier = modifier.fillMaxWidth(),
        title = {
            if (isSearchMode) {
                SearchField(
                    query = searchQuery,
                    onQueryChange = onSearchQueryChange,
                    onClose = {
                        onSearchModeChange(false)
                        focusManager.clearFocus()
                    }
                )
            } else {
                Text(
                    text = title,
                    style = MaterialTheme.typography.headlineSmall.copy(
                        fontFamily = AbyssinicaSIL,
                        fontWeight = FontWeight.Bold,
                        fontSize = 22.sp
                    ),
                    color = Crimson,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.fillMaxWidth(),
                )
            }
        },
        navigationIcon = {
            if (!isSearchMode) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    modifier = Modifier.padding(start = 12.dp)
                ) {
                    BirhaneLogo()
                }
            }
        },
        actions = {
            if (!isSearchMode && showSearchIcon) {
                IconButton(onClick = { onSearchModeChange(true) }) {
                    Icon(
                        imageVector = Icons.Outlined.Search,
                        contentDescription = stringResource(R.string.action_search),
                        tint = MaterialTheme.colorScheme.onBackground,
                    )
                }
            } else {
                // Keep the right-side width balanced while the X is inside the field
                Spacer(Modifier.width(8.dp))
            }
        },
        colors = TopAppBarDefaults.topAppBarColors(
            containerColor = MaterialTheme.colorScheme.background,
            scrolledContainerColor = MaterialTheme.colorScheme.background,
        ),
    )
}

/**
 * Custom 32dp Birhane Logo (crimson square + star/diamond).
 */
@Composable
private fun BirhaneLogo() {
    Box(
        modifier = Modifier
            .size(32.dp)
            .clip(RoundedCornerShape(4.dp))
            .background(Crimson),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = Icons.Outlined.Star,
            contentDescription = null,
            tint = Color.White,
            modifier = Modifier.size(20.dp)
        )
    }
}

/**
 * Minimalist search TextField that auto-focuses when first composed.
 *
 * Features:
 *  - Crimson (#C6154F) cursor and selection handles
 *  - Amharic placeholder: 'መጽሐፍ ይፈልጉ...'
 *  - ✕ icon to clear text and exit search mode
 *  - Auto-focuses keyboard as soon as search mode activates
 */
@Composable
private fun SearchField(
    query: String,
    onQueryChange: (String) -> Unit,
    onClose: () -> Unit,
) {
    val focusRequester = remember { FocusRequester() }

    // Request keyboard focus the moment this composable enters composition
    LaunchedEffect(Unit) {
        focusRequester.requestFocus()
    }

    TextField(
        value = query,
        onValueChange = onQueryChange,
        placeholder = {
            Text(
                text = "መጽሐፍ ይፈልጉ...",
                style = MaterialTheme.typography.bodyLarge,
                fontFamily = AbyssinicaSIL,
                color = Color.Gray.copy(alpha = 0.7f),
            )
        },
        modifier = Modifier
            .fillMaxWidth()
            .focusRequester(focusRequester),
        singleLine = true,
        textStyle = MaterialTheme.typography.bodyLarge.copy(
            fontSize = 18.sp,
            fontFamily = AbyssinicaSIL,
        ),
        // ── Crimson cursor ────────────────────────────────────────────
        colors = TextFieldDefaults.colors(
            focusedContainerColor   = Color.Transparent,
            unfocusedContainerColor = Color.Transparent,
            disabledContainerColor  = Color.Transparent,
            focusedIndicatorColor   = Color.Transparent,
            unfocusedIndicatorColor = Color.Transparent,
            cursorColor             = Crimson,          // ← crimson text cursor
            selectionColors         = androidx.compose.foundation.text.selection.LocalTextSelectionColors.current,
            focusedTextColor        = MaterialTheme.colorScheme.onBackground,
            unfocusedTextColor      = MaterialTheme.colorScheme.onBackground,
        ),
        keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
        keyboardActions = KeyboardActions(onSearch = { onClose() }),
        trailingIcon = {
            IconButton(onClick = onClose) {
                Icon(
                    imageVector = Icons.Default.Close,
                    contentDescription = "Close search",
                    tint = Crimson,
                )
            }
        },
    )
}

