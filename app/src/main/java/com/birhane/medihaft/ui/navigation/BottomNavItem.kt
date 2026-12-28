package com.birhane.medihaft.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.LocalLibrary
import androidx.compose.material.icons.filled.MoreHoriz
import androidx.compose.material.icons.outlined.Home
import androidx.compose.material.icons.outlined.History
import androidx.compose.material.icons.outlined.LocalLibrary
import androidx.compose.material.icons.outlined.MoreHoriz
import androidx.compose.ui.graphics.vector.ImageVector

import androidx.annotation.StringRes
import com.birhane.medihaft.R

/**
 * Represents each tab in the bottom navigation bar.
 *
 * @param route      NavHost route key
 * @param labelId    String resource ID for the label
 * @param selectedIcon   Filled icon when active
 * @param unselectedIcon Outlined icon when inactive
 */
sealed class BottomNavItem(
    val route: String,
    @StringRes val labelId: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
) {
    data object Home : BottomNavItem(
        route          = "home",
        labelId        = R.string.menu_home,
        selectedIcon   = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home,
    )

    data object History : BottomNavItem(
        route          = "history",
        labelId        = R.string.menu_history,
        selectedIcon   = Icons.Filled.History,
        unselectedIcon = Icons.Outlined.History,
    )

    data object Library : BottomNavItem(
        route          = "library",
        labelId        = R.string.menu_library,
        selectedIcon   = Icons.Filled.LocalLibrary,
        unselectedIcon = Icons.Outlined.LocalLibrary,
    )

    data object More : BottomNavItem(
        route          = "more",
        labelId        = R.string.menu_more,
        selectedIcon   = Icons.Filled.MoreHoriz,
        unselectedIcon = Icons.Outlined.MoreHoriz,
    )

    companion object {
        val items = listOf(Home, History, Library, More)
    }
}
