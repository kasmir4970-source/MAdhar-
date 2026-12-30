package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Public
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.Description
import androidx.compose.material.icons.outlined.Public
import androidx.compose.material3.Badge
import androidx.compose.material3.BadgedBox
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SnackbarHost
import androidx.compose.material3.SnackbarHostState
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.data.AppLanguage
import com.example.data.AppThemeMode
import com.example.ui.AppTab
import com.example.ui.MainUiState
import com.example.ui.MainViewModel
import com.example.ui.screens.DocumentDetailScreen
import com.example.ui.screens.HomeScreen
import com.example.ui.screens.InfoScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.theme.NothiSahayataTheme
import kotlinx.coroutines.launch

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: MainViewModel = viewModel()
            val uiState by viewModel.uiState.collectAsStateWithLifecycle()
            val darkTheme = when (uiState.themeMode) {
                AppThemeMode.SYSTEM -> isSystemInDarkTheme()
                AppThemeMode.LIGHT -> false
                AppThemeMode.DARK -> true
            }
            NothiSahayataTheme(darkTheme = darkTheme) {
                NothiSahayataApp(uiState = uiState, viewModel = viewModel)
            }
        }
    }
}

@Composable
private fun NothiSahayataApp(
    uiState: MainUiState,
    viewModel: MainViewModel
) {
    val snackbarHostState = remember { SnackbarHostState() }
    val scope = rememberCoroutineScope()

    val showMessage: (String) -> Unit = { msg ->
        scope.launch {
            snackbarHostState.currentSnackbarData?.dismiss()
            snackbarHostState.showSnackbar(msg)
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val isExpanded = maxWidth >= 700.dp

        Scaffold(
            contentWindowInsets = WindowInsets.safeDrawing,
            containerColor = MaterialTheme.colorScheme.background,
            snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
            bottomBar = {
                if (!isExpanded && uiState.activeGuide == null) {
                    AppBottomNavBar(
                        uiState = uiState,
                        onSelectTab = viewModel::selectTab
                    )
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (isExpanded) {
                    AppNavRail(
                        uiState = uiState,
                        onSelectTab = viewModel::selectTab,
                        modifier = Modifier.windowInsetsPadding(WindowInsets(0, 0, 0, 0))
                    )
                }

                Box(
                    modifier = Modifier.weight(1f),
                    contentAlignment = Alignment.TopCenter
                ) {
                    AnimatedContent(
                        targetState = uiState.activeGuide to uiState.selectedTab,
                        transitionSpec = {
                            val enteringDetail = targetState.first != null && initialState.first == null
                            val exitingDetail = targetState.first == null && initialState.first != null
                            when {
                                enteringDetail -> {
                                    (slideInHorizontally { it / 3 } + fadeIn()) togetherWith
                                        (slideOutHorizontally { -it / 5 } + fadeOut())
                                }
                                exitingDetail -> {
                                    (slideInHorizontally { -it / 5 } + fadeIn()) togetherWith
                                        (slideOutHorizontally { it / 3 } + fadeOut())
                                }
                                else -> fadeIn() togetherWith fadeOut()
                            }
                        },
                        label = "screen_transition"
                    ) { (detailGuide, tab) ->
                        if (detailGuide != null) {
                            DocumentDetailScreen(
                                guide = detailGuide,
                                language = uiState.language,
                                isBookmarked = detailGuide.id in uiState.bookmarkedIds,
                                checkedDocItems = uiState.checkedDocItems,
                                onBack = viewModel::closeGuide,
                                onToggleBookmark = { viewModel.toggleBookmark(detailGuide.id) },
                                onToggleChecklistItem = { idx ->
                                    viewModel.toggleChecklistItem(detailGuide.id, idx)
                                },
                                onClearChecklist = {
                                    viewModel.clearChecklistForGuide(detailGuide.id)
                                },
                                onShowMessage = showMessage
                            )
                        } else {
                            when (tab) {
                                AppTab.HOME -> HomeScreen(
                                    uiState = uiState,
                                    onSelectCategory = viewModel::selectCategory,
                                    onToggleSearch = viewModel::setSearchActive,
                                    onUpdateQuery = viewModel::updateSearchQuery,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onOpenGuide = { viewModel.openGuide(it.id) },
                                    onToggleBookmark = viewModel::toggleBookmark,
                                    onOpenInfoTab = { viewModel.selectTab(AppTab.INFO) },
                                    onShowMessage = showMessage
                                )

                                AppTab.SAVED -> SavedScreen(
                                    uiState = uiState,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onOpenGuide = { viewModel.openGuide(it.id) },
                                    onToggleBookmark = viewModel::toggleBookmark,
                                    onExploreHome = { viewModel.selectTab(AppTab.HOME) },
                                    onShowMessage = showMessage
                                )

                                AppTab.INFO -> InfoScreen(
                                    language = uiState.language,
                                    themeMode = uiState.themeMode,
                                    onToggleLanguage = viewModel::toggleLanguage,
                                    onSelectThemeMode = viewModel::setThemeMode,
                                    onShowMessage = showMessage
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun AppBottomNavBar(
    uiState: MainUiState,
    onSelectTab: (AppTab) -> Unit
) {
    val lang = uiState.language
    NavigationBar(
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest,
        tonalElevation = 2.dp
    ) {
        NavigationBarItem(
            selected = uiState.selectedTab == AppTab.HOME,
            onClick = { onSelectTab(AppTab.HOME) },
            icon = {
                Icon(
                    imageVector = if (uiState.selectedTab == AppTab.HOME) {
                        Icons.Filled.Description
                    } else {
                        Icons.Outlined.Description
                    },
                    contentDescription = null
                )
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "গাইড" else "Guides") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.testTag("nav_tab_home")
        )

        NavigationBarItem(
            selected = uiState.selectedTab == AppTab.SAVED,
            onClick = { onSelectTab(AppTab.SAVED) },
            icon = {
                BadgedBox(
                    badge = {
                        if (uiState.bookmarkedIds.isNotEmpty()) {
                            Badge(
                                containerColor = MaterialTheme.colorScheme.secondary,
                                contentColor = MaterialTheme.colorScheme.onSecondary
                            ) {
                                Text("${uiState.bookmarkedIds.size}")
                            }
                        }
                    }
                ) {
                    Icon(
                        imageVector = if (uiState.selectedTab == AppTab.SAVED) {
                            Icons.Filled.Bookmark
                        } else {
                            Icons.Outlined.BookmarkBorder
                        },
                        contentDescription = null
                    )
                }
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "সংরক্ষিত" else "Saved") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.testTag("nav_tab_saved")
        )

        NavigationBarItem(
            selected = uiState.selectedTab == AppTab.INFO,
            onClick = { onSelectTab(AppTab.INFO) },
            icon = {
                Icon(
                    imageVector = if (uiState.selectedTab == AppTab.INFO) {
                        Icons.Filled.Public
                    } else {
                        Icons.Outlined.Public
                    },
                    contentDescription = null
                )
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "পোর্টাল ও তথ্য" else "Portals") },
            colors = NavigationBarItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer,
                selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
                selectedTextColor = MaterialTheme.colorScheme.primary
            ),
            modifier = Modifier.testTag("nav_tab_info")
        )
    }
}

@Composable
private fun AppNavRail(
    uiState: MainUiState,
    onSelectTab: (AppTab) -> Unit,
    modifier: Modifier = Modifier
) {
    val lang = uiState.language
    NavigationRail(
        modifier = modifier,
        containerColor = MaterialTheme.colorScheme.surfaceContainerLowest
    ) {
        Spacer(modifier = Modifier.padding(top = 12.dp))
        NavigationRailItem(
            selected = uiState.selectedTab == AppTab.HOME,
            onClick = { onSelectTab(AppTab.HOME) },
            icon = {
                Icon(
                    imageVector = if (uiState.selectedTab == AppTab.HOME) {
                        Icons.Filled.Description
                    } else {
                        Icons.Outlined.Description
                    },
                    contentDescription = null
                )
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "গাইড" else "Guides") },
            colors = NavigationRailItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        NavigationRailItem(
            selected = uiState.selectedTab == AppTab.SAVED,
            onClick = { onSelectTab(AppTab.SAVED) },
            icon = {
                Icon(
                    imageVector = if (uiState.selectedTab == AppTab.SAVED) {
                        Icons.Filled.Bookmark
                    } else {
                        Icons.Outlined.BookmarkBorder
                    },
                    contentDescription = null
                )
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "সংরক্ষিত" else "Saved") },
            colors = NavigationRailItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
        NavigationRailItem(
            selected = uiState.selectedTab == AppTab.INFO,
            onClick = { onSelectTab(AppTab.INFO) },
            icon = {
                Icon(
                    imageVector = if (uiState.selectedTab == AppTab.INFO) {
                        Icons.Filled.Public
                    } else {
                        Icons.Outlined.Public
                    },
                    contentDescription = null
                )
            },
            label = { Text(if (lang == AppLanguage.BENGALI) "পোর্টাল" else "Portals") },
            colors = NavigationRailItemDefaults.colors(
                indicatorColor = MaterialTheme.colorScheme.primaryContainer
            )
        )
    }
}
