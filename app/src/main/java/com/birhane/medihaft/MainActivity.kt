package com.birhane.medihaft

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import com.birhane.medihaft.ui.MainViewModel
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.SnackbarResult
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.birhane.medihaft.ui.navigation.AppBottomNavBar
import com.birhane.medihaft.ui.navigation.AppNavGraph
import com.birhane.medihaft.ui.navigation.Screen
import com.birhane.medihaft.ui.theme.BirhanemedihaftTheme

import androidx.compose.foundation.isSystemInDarkTheme

class MainActivity : AppCompatActivity() {
    
    private val viewModel: MainViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()

        setContent {
            val isDarkModeOverride by viewModel.isDarkMode.collectAsState()
            val textSizeMultiplier by viewModel.textSizeMultiplier.collectAsState()
            
            val darkTheme = isDarkModeOverride ?: isSystemInDarkTheme()

            BirhanemedihaftTheme(
                darkTheme = darkTheme,
                fontSizeMultiplier = textSizeMultiplier
            ) {
                val navController = rememberNavController()

                // Observe the current back-stack entry to know which screen is active.
                val currentBackStackEntry by navController.currentBackStackEntryAsState()
                val currentRoute = currentBackStackEntry?.destination?.route
                val isReadingScreen = currentRoute?.startsWith(Screen.Reading.route) == true

                val selectedLocaleIndex by viewModel.selectedLocaleIndex.collectAsState()
                val downloadError by viewModel.downloadError.collectAsState()
                val catalogError by viewModel.catalogError.collectAsState()
                val snackbarHostState = remember { SnackbarHostState() }

                LaunchedEffect(downloadError) {
                    val message = downloadError ?: return@LaunchedEffect
                    snackbarHostState.showSnackbar(message)
                    if (viewModel.downloadError.value == message) {
                        viewModel.clearDownloadError()
                    }
                }

                LaunchedEffect(catalogError) {
                    val message = catalogError ?: return@LaunchedEffect
                    val result = snackbarHostState.showSnackbar(
                        message = message,
                        actionLabel = "Retry",
                    )
                    if (viewModel.catalogError.value == message) {
                        viewModel.clearCatalogError()
                    }
                    if (result == SnackbarResult.ActionPerformed) {
                        viewModel.retryCloudSync()
                    }
                }

                androidx.compose.animation.Crossfade(
                    targetState = selectedLocaleIndex,
                    label = "LanguageCrossfade"
                ) { _ ->
                    Scaffold(
                        modifier = Modifier.fillMaxSize(),
                        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
                        bottomBar = {
                            if (!isReadingScreen) {
                                AppBottomNavBar(navController = navController)
                            }
                        },
                    ) { innerPadding ->
                        AppNavGraph(
                            navController = navController,
                            viewModel = viewModel,
                            modifier = if (isReadingScreen) Modifier.fillMaxSize()
                            else Modifier.padding(innerPadding),
                        )
                    }
                }
            }
        }
    }
}
