package com.birhane.medihaft.ui.screens

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.VerticalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.WindowInsetsControllerCompat
import com.birhane.medihaft.R
import com.birhane.medihaft.model.Book
import com.birhane.medihaft.data.SampleBooks
import com.birhane.medihaft.ui.MainViewModel
import com.birhane.medihaft.ui.theme.AbyssinicaSIL

/**
 * Reading theme configuration.
 */
enum class ReadingTheme(
    val backgroundColor: Color,
    val textColor: Color,
    @StringRes val labelId: Int
) {
    Light(Color(0xFFF9F7F5), Color(0xFF1A1208), R.string.theme_light),
    Sepia(Color(0xFFF4ECD8), Color(0xFF5B4636), R.string.theme_sepia),
    Dark(Color(0xFF1A1208), Color(0xFFE0E0E0), R.string.theme_dark)
}

/**
 * Reading mode configuration.
 */
enum class ReadingMode(@StringRes val labelId: Int) {
    HorizontalPager(R.string.mode_horizontal),
    VerticalPager(R.string.mode_vertical),
    Continuous(R.string.mode_continuous)
}

/**
 * Reading View screen — provides a high-fidelity reading experience with 
 * customizable themes and font sizes.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ReadingScreen(
    bookId: Int,
    viewModel: MainViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    // ── State ──────────────────────────────────────────────────────────
    var fontSize by remember { mutableFloatStateOf(18f) }
    var currentTheme by remember { mutableStateOf(ReadingTheme.Light) }
    var currentMode by remember { mutableStateOf(ReadingMode.HorizontalPager) }
    var showSettings by remember { mutableStateOf(false) }
    var showNoteDialog by remember { mutableStateOf(false) }
    val sheetState = rememberModalBottomSheetState()
    
    var initialPage by remember { mutableIntStateOf(0) }
    var loaded by remember { mutableStateOf(false) }

    val noteEntity by viewModel.getNoteFlow(bookId).collectAsState(initial = null)

    val allBooks by viewModel.libraryBooks.collectAsState()

    LaunchedEffect(bookId) {
        initialPage = viewModel.getReadingProgress(bookId)
        loaded = true
    }

    if (!loaded) return

    val book = remember(bookId, allBooks) {
        allBooks.find { it.id == bookId } ?: SampleBooks.featured
    }

    // Split content into dynamic pages.
    val pages = remember(book.content) {
        val content = book.content.ifEmpty { "ምንም ይዘት አልተገኘም።" }
        val pageCount = maxOf(1, kotlin.math.ceil(content.length / 800.0).toInt())
        val chunkSize = (content.length / pageCount).coerceAtLeast(1)
        content.chunked(chunkSize).take(pageCount)
    }

    val pagerState = rememberPagerState(initialPage = initialPage, pageCount = { pages.size })

    LaunchedEffect(pagerState.currentPage) {
        viewModel.saveReadingProgress(bookId, pagerState.currentPage)
    }

    // ── Immersive Mode ──────────────────────────────────────────────────
    val view = LocalView.current
    DisposableEffect(Unit) {
        val window = (view.context as? android.app.Activity)?.window
        val controller = window?.let { WindowInsetsControllerCompat(it, view) }
        controller?.let {
            it.systemBarsBehavior =
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE
            it.hide(WindowInsetsCompat.Type.systemBars())
        }
        onDispose {
            controller?.show(WindowInsetsCompat.Type.systemBars())
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = book.title,
                        style = MaterialTheme.typography.headlineSmall,
                        maxLines = 1,
                        fontFamily = AbyssinicaSIL
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBackClick) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = stringResource(R.string.action_back)
                        )
                    }
                },
                actions = {
                    IconButton(onClick = { showNoteDialog = true }) {
                        Icon(
                            imageVector = Icons.Default.Edit,
                            contentDescription = "Add Note"
                        )
                    }
                    IconButton(onClick = { showSettings = true }) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = stringResource(R.string.reading_settings)
                        )
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = currentTheme.backgroundColor,
                    titleContentColor = currentTheme.textColor,
                    navigationIconContentColor = currentTheme.textColor,
                    actionIconContentColor = currentTheme.textColor
                )
            )
        },
        containerColor = currentTheme.backgroundColor,
        bottomBar = {
            // Page Indicator
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(16.dp),
                contentAlignment = Alignment.Center
            ) {
                if (currentMode != ReadingMode.Continuous) {
                    Text(
                        text = "${pagerState.currentPage + 1} / ${pages.size}",
                        style = MaterialTheme.typography.labelMedium,
                        color = currentTheme.textColor.copy(alpha = 0.6f),
                        fontFamily = AbyssinicaSIL
                    )
                }
            }
        }
    ) { innerPadding ->

        when (currentMode) {
            ReadingMode.HorizontalPager -> {
                HorizontalPager(
                    state = pagerState,
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(currentTheme.backgroundColor)
                ) { pageIndex ->
                    val pageText = pages[pageIndex]
                    
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = pageText,
                            color = currentTheme.textColor,
                            fontSize = fontSize.sp,
                            fontFamily = AbyssinicaSIL,
                            lineHeight = (fontSize * 1.8).sp,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
            ReadingMode.VerticalPager -> {
                VerticalPager(
                    state = pagerState,
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(currentTheme.backgroundColor)
                ) { pageIndex ->
                    val pageText = pages[pageIndex]
                    
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(horizontal = 20.dp)
                            .verticalScroll(rememberScrollState())
                    ) {
                        Spacer(Modifier.height(16.dp))
                        Text(
                            text = pageText,
                            color = currentTheme.textColor,
                            fontSize = fontSize.sp,
                            fontFamily = AbyssinicaSIL,
                            lineHeight = (fontSize * 1.8).sp,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
            ReadingMode.Continuous -> {
                LazyColumn(
                    modifier = modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                        .background(currentTheme.backgroundColor)
                        .padding(horizontal = 20.dp)
                ) {
                    item {
                        Spacer(Modifier.height(16.dp))
                    }
                    items(pages) { pageText ->
                        Text(
                            text = pageText,
                            color = currentTheme.textColor,
                            fontSize = fontSize.sp,
                            fontFamily = AbyssinicaSIL,
                            lineHeight = (fontSize * 1.8).sp,
                            textAlign = TextAlign.Justify,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    item {
                        Spacer(Modifier.height(32.dp))
                    }
                }
            }
        }

        // ── Settings Bottom Sheet ───────────────────────────────────────
        if (showSettings) {
            ModalBottomSheet(
                onDismissRequest = { showSettings = false },
                sheetState = sheetState,
                containerColor = MaterialTheme.colorScheme.surface,
                shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp)
            ) {
                SettingsSheetContent(
                    fontSize = fontSize,
                    onFontSizeChange = { fontSize = it },
                    currentTheme = currentTheme,
                    onThemeChange = { currentTheme = it },
                    currentMode = currentMode,
                    onModeChange = { currentMode = it }
                )
            }
        }

        if (showNoteDialog) {
            NoteDialog(
                initialText = noteEntity?.noteText ?: "",
                onSave = {
                    viewModel.saveNote(bookId, it)
                    showNoteDialog = false
                },
                onDismiss = { showNoteDialog = false }
            )
        }
    }
}

@Composable
fun NoteDialog(
    initialText: String,
    onSave: (String) -> Unit,
    onDismiss: () -> Unit
) {
    var text by remember { mutableStateOf(initialText) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(stringResource(R.string.dialog_add_note), fontFamily = AbyssinicaSIL) },
        text = {
            OutlinedTextField(
                value = text,
                onValueChange = { text = it },
                placeholder = { Text(stringResource(R.string.label_your_note), fontFamily = AbyssinicaSIL) },
                modifier = Modifier.fillMaxWidth().height(150.dp),
                textStyle = MaterialTheme.typography.bodyMedium.copy(fontFamily = AbyssinicaSIL)
            )
        },
        confirmButton = {
            TextButton(onClick = { onSave(text) }) {
                Text(stringResource(R.string.action_save), color = Color(0xFFC6154F), fontWeight = FontWeight.Bold)
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(stringResource(R.string.action_cancel))
            }
        },
        containerColor = MaterialTheme.colorScheme.surface,
        shape = RoundedCornerShape(8.dp)
    )
}

@Composable
private fun SettingsSheetContent(
    fontSize: Float,
    onFontSizeChange: (Float) -> Unit,
    currentTheme: ReadingTheme,
    onThemeChange: (ReadingTheme) -> Unit,
    currentMode: ReadingMode,
    onModeChange: (ReadingMode) -> Unit
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(24.dp)
    ) {
        Text(
            text = stringResource(R.string.reading_settings),
            style = MaterialTheme.typography.headlineSmall,
            fontWeight = FontWeight.Bold,
            fontFamily = AbyssinicaSIL
        )

        Spacer(Modifier.height(24.dp))

        // ── Font Size Slider ───────────────────────────────────────────
        Text(
            text = stringResource(R.string.label_text_size),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = AbyssinicaSIL
        )
        
        Row(verticalAlignment = Alignment.CenterVertically) {
            Text("A", fontSize = 14.sp)
            Slider(
                value = fontSize,
                onValueChange = onFontSizeChange,
                valueRange = 12f..32f,
                modifier = Modifier.weight(1f).padding(horizontal = 12.dp),
                colors = SliderDefaults.colors(
                    thumbColor = Color(0xFFC6154F), // Crimson
                    activeTrackColor = Color(0xFFC6154F)
                )
            )
            Text("A", fontSize = 24.sp, fontWeight = FontWeight.Bold)
        }

        Spacer(Modifier.height(32.dp))

        // ── Theme Selector ─────────────────────────────────────────────
        Text(
            text = stringResource(R.string.label_theme),
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = AbyssinicaSIL
        )
        Spacer(Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            ReadingTheme.entries.forEach { theme ->
                ThemeCircle(
                    theme = theme,
                    isSelected = theme == currentTheme,
                    onClick = { onThemeChange(theme) }
                )
            }
        }

        Spacer(Modifier.height(32.dp))

        // ── Reading Mode Selector ──────────────────────────────────────
        Text(
            text = "Reading Mode",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = AbyssinicaSIL
        )
        Spacer(Modifier.height(12.dp))
        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            modifier = Modifier.fillMaxWidth()
        ) {
            ReadingMode.entries.forEach { mode ->
                ModeChip(
                    mode = mode,
                    isSelected = mode == currentMode,
                    onClick = { onModeChange(mode) }
                )
            }
        }

        Spacer(Modifier.height(48.dp))
    }
}

@Composable
private fun ModeChip(
    mode: ReadingMode,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clickable(onClick = onClick)
            .border(
                width = if (isSelected) 2.dp else 1.dp,
                color = if (isSelected) Color(0xFFC6154F) else Color.LightGray,
                shape = RoundedCornerShape(16.dp)
            )
            .background(
                color = if (isSelected) Color(0xFFFDE8EF) else Color.Transparent,
                shape = RoundedCornerShape(16.dp)
            )
            .padding(horizontal = 16.dp, vertical = 8.dp),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = stringResource(mode.labelId),
            style = MaterialTheme.typography.bodySmall,
            color = if (isSelected) Color(0xFFC6154F) else MaterialTheme.colorScheme.onSurfaceVariant,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal,
            fontFamily = AbyssinicaSIL
        )
    }
}

@Composable
private fun ThemeCircle(
    theme: ReadingTheme,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.clickable(onClick = onClick)
    ) {
        Box(
            modifier = Modifier
                .size(56.dp)
                .background(theme.backgroundColor, CircleShape)
                .border(
                    width = if (isSelected) 3.dp else 1.dp,
                    color = if (isSelected) Color(0xFFC6154F) else Color.LightGray,
                    shape = CircleShape
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = "ሀ",
                color = theme.textColor,
                fontSize = 20.sp,
                fontFamily = AbyssinicaSIL
            )
        }
        Spacer(Modifier.height(4.dp))
        Text(
            text = stringResource(theme.labelId),
            style = MaterialTheme.typography.labelSmall,
            color = if (isSelected) Color(0xFFC6154F) else MaterialTheme.colorScheme.onSurfaceVariant,
            fontFamily = AbyssinicaSIL
        )
    }
}
