package com.birhane.medihaft.ui.navigation

import com.birhane.medihaft.model.Book
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.birhane.medihaft.ui.MainViewModel
import com.birhane.medihaft.ui.screens.BookDetailScreen
import com.birhane.medihaft.ui.screens.HistoryScreen
import com.birhane.medihaft.ui.screens.HomeScreen
import com.birhane.medihaft.ui.screens.LibraryScreen
import com.birhane.medihaft.ui.screens.MoreScreen
import com.birhane.medihaft.ui.screens.ReadingScreen

/**
 * Central navigation graph — wires each [BottomNavItem.route] to its screen composable.
 *
 * Navigation flow:
 *   Home / History / Library  →  BookDetailScreen  →  ReadingScreen
 */
@Composable
fun AppNavGraph(
    navController: NavHostController,
    viewModel: MainViewModel,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = BottomNavItem.Home.route,
        modifier = modifier,
        enterTransition = {
            fadeIn(animationSpec = tween(300))
        },
        exitTransition = {
            fadeOut(animationSpec = tween(300))
        },
        popEnterTransition = {
            fadeIn(animationSpec = tween(300))
        },
        popExitTransition = {
            fadeOut(animationSpec = tween(300))
        },
    ) {
        // ── Bottom-nav destinations ─────────────────────────────────────
        composable(route = BottomNavItem.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onBookClick = { bookId ->
                    // "Check It" → show detail screen first
                    navController.navigate(Screen.Detail.createRoute(bookId))
                }
            )
        }

        composable(route = BottomNavItem.History.route) {
            val history by viewModel.history.collectAsState()
            val allBooks by viewModel.libraryBooks.collectAsState()
            HistoryScreen(
                history = history,
                allBooks = allBooks,
                onClearHistory = { viewModel.clearHistory() },
                onDeleteEntry = { bookId -> viewModel.deleteHistoryEntry(bookId) },
                onBookClick = { bookId ->
                    navController.navigate(Screen.Detail.createRoute(bookId))
                }
            )
        }

        composable(route = BottomNavItem.Library.route) {
            val bookmarks by viewModel.bookmarks.collectAsState()
            val notes by viewModel.notes.collectAsState()
            val allBooks by viewModel.libraryBooks.collectAsState()
            LibraryScreen(
                bookmarks = bookmarks,
                notes = notes,
                allBooks = allBooks,
                onBookClick = { bookId ->
                    navController.navigate(Screen.Detail.createRoute(bookId))
                },
                onDownloadClick = { book ->
                    viewModel.downloadBook(book)
                }
            )
        }

        composable(route = BottomNavItem.More.route) {
            val localeIndex by viewModel.selectedLocaleIndex.collectAsState()
            MoreScreen(
                selectedLocaleIndex = localeIndex,
                onLocaleChange = { viewModel.setLocale(it) },
                onDownloadsClick = { navController.navigate(Screen.Downloads.route) },
                viewModel = viewModel
            )
        }

        // ── Detail Screen ───────────────────────────────────────────────
        composable(
            route = Screen.Detail.route + "/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.IntType }),
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 0
            val isBookmarked by viewModel.isBookmarked(bookId).collectAsState(initial = false)
            val allBooks by viewModel.libraryBooks.collectAsState()

            BookDetailScreen(
                bookId = bookId,
                isBookmarked = isBookmarked,
                allBooks = allBooks,
                onBackClick = { navController.navigateUp() },
                onBookmarkToggle = { viewModel.toggleBookmark(bookId) },
                onDownloadClick = { book -> viewModel.downloadBook(book) },
                onReadClick = { id ->
                    navController.navigate(Screen.Reading.createRoute(id))
                },
                onFirstOpen = { viewModel.addHistory(bookId) }
            )
        }

        // ── Reading Screen ──────────────────────────────────────────────
        composable(
            route = Screen.Reading.route + "/{bookId}",
            arguments = listOf(navArgument("bookId") { type = NavType.IntType })
        ) { backStackEntry ->
            val bookId = backStackEntry.arguments?.getInt("bookId") ?: 0
            ReadingScreen(
                bookId = bookId,
                viewModel = viewModel,
                onBackClick = { navController.navigateUp() }
            )
        }

        composable(route = Screen.Downloads.route) {
            val bookmarks by viewModel.bookmarks.collectAsState()
            val notes by viewModel.notes.collectAsState()
            val allBooks by viewModel.libraryBooks.collectAsState()
            LibraryScreen(
                bookmarks = bookmarks,
                notes = notes,
                allBooks = allBooks,
                isDownloadsOnly = true,
                onBookClick = { bookId ->
                    navController.navigate(Screen.Detail.createRoute(bookId))
                },
                onDownloadClick = { book ->
                    viewModel.downloadBook(book)
                }
            )
        }
    }
}
