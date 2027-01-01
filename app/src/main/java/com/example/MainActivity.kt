package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.Crossfade
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.ui.components.*
import com.example.ui.screens.*
import com.example.ui.theme.HadithIndTheme
import com.example.viewmodel.MainViewModel
import com.example.viewmodel.ReadingTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val mainViewModel: MainViewModel = viewModel()
            val readingTheme by mainViewModel.readingTheme.collectAsState()
            val isDark = readingTheme == ReadingTheme.DARK

            HadithIndTheme(darkTheme = isDark) {
                HadithIndApp(viewModel = mainViewModel)
            }
        }
    }
}

@Composable
fun HadithIndApp(viewModel: MainViewModel) {
    var currentScreen by remember { mutableStateOf(AppScreen.HOME) }
    val screenStack = remember { mutableStateListOf(AppScreen.HOME) }

    fun navigateTo(screen: AppScreen) {
        if (currentScreen != screen) {
            screenStack.add(screen)
            currentScreen = screen
        }
    }

    fun navigateBack() {
        if (screenStack.size > 1) {
            screenStack.removeAt(screenStack.size - 1)
            currentScreen = screenStack.last()
        } else {
            currentScreen = AppScreen.HOME
        }
    }

    BackHandler(enabled = screenStack.size > 1) {
        navigateBack()
    }

    val playerState by viewModel.audioPlayer.playerState.collectAsState()

    val isPrimaryTab = currentScreen in listOf(
        AppScreen.HOME,
        AppScreen.QURAN,
        AppScreen.HADITH,
        AppScreen.BOOKS,
        AppScreen.MORE
    )

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            if (isPrimaryTab) {
                AppTopBar(
                    title = "হাদিস ইন্দ",
                    subtitle = "Hadith Ind Islamic Library",
                    showBackButton = false,
                    onSearchClick = { navigateTo(AppScreen.SEARCH) },
                    onBookmarkClick = { navigateTo(AppScreen.BOOKMARKS) },
                    onSettingsClick = { navigateTo(AppScreen.SETTINGS) }
                )
            }
        },
        bottomBar = {
            Column {
                AudioMiniPlayer(
                    playerState = playerState,
                    onTogglePlayPause = { viewModel.audioPlayer.togglePlayPause() },
                    onStop = { viewModel.audioPlayer.stop() },
                    onOpenSurah = { navigateTo(AppScreen.SURAH_DETAIL) }
                )
                if (isPrimaryTab) {
                    AppBottomNavBar(
                        currentScreen = currentScreen,
                        onTabSelected = { selectedScreen ->
                            if (currentScreen != selectedScreen) {
                                screenStack.clear()
                                screenStack.add(selectedScreen)
                                currentScreen = selectedScreen
                            }
                        }
                    )
                }
            }
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            Crossfade(targetState = currentScreen, label = "ScreenTransition") { screen ->
                when (screen) {
                    AppScreen.HOME -> HomeScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.QURAN -> QuranScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.SURAH_DETAIL -> SurahDetailScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                    AppScreen.HADITH -> HadithScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.HADITH_COLLECTION_DETAIL, AppScreen.HADITH_DETAIL -> HadithDetailScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                    AppScreen.BOOKS -> BooksScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.BOOK_READER -> BookReaderScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                    AppScreen.DUA_DHIKR -> DuaDhikrScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.MORE -> MoreScreen(
                        onNavigate = { navigateTo(it) }
                    )
                    AppScreen.SEARCH -> GlobalSearchScreen(
                        viewModel = viewModel,
                        onNavigate = { navigateTo(it) },
                        onBack = { navigateBack() }
                    )
                    AppScreen.BOOKMARKS -> BookmarksScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                    AppScreen.PRAYER_TIMES -> PrayerTimesScreen(
                        onBack = { navigateBack() }
                    )
                    AppScreen.NAMES_OF_ALLAH -> NamesOfAllahScreen(
                        onBack = { navigateBack() }
                    )
                    AppScreen.HIFZ_TRACKER -> HifzTrackerScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                    AppScreen.SETTINGS -> SettingsScreen(
                        viewModel = viewModel,
                        onBack = { navigateBack() }
                    )
                }
            }
        }
    }
}
