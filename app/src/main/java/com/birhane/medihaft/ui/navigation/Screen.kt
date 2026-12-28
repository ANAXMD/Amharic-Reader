package com.birhane.medihaft.ui.navigation

/**
 * Represents all screen destinations in the app.
 */
sealed class Screen(val route: String) {
    data object Detail : Screen("detail") {
        fun createRoute(bookId: Int) = "detail/$bookId"
    }
    data object Reading : Screen("reading") {
        fun createRoute(bookId: Int) = "reading/$bookId"
    }
    data object Downloads : Screen("downloads")
}
