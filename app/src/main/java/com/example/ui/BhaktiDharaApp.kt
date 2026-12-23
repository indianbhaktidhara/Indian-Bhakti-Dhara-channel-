package com.example.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.border
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.DarkMode
import androidx.compose.material.icons.filled.LightMode
import androidx.compose.material.icons.filled.PlayCircle
import androidx.compose.material.icons.filled.SelfImprovement
import androidx.compose.material.icons.filled.TrendingUp
import androidx.compose.material.icons.outlined.BookmarkBorder
import androidx.compose.material.icons.outlined.PlayCircle
import androidx.compose.material.icons.outlined.SelfImprovement
import androidx.compose.material.icons.outlined.TrendingUp
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.R
import com.example.ui.screens.ChannelScreen
import com.example.ui.screens.CreatorHubScreen
import com.example.ui.screens.DevotionScreen
import com.example.ui.screens.SavedScreen
import com.example.ui.screens.VideoPlayerScreen
import com.example.ui.theme.BhaktiDharaTheme

object BhaktiRoutes {
    const val CHANNEL = "channel"
    const val DEVOTION = "devotion"
    const val SAVED = "saved"
    const val CREATOR = "creator"
    const val PLAYER = "player/{videoId}"

    fun playerRoute(videoId: String): String = "player/$videoId"
}

private data class TopLevelTab(
    val route: String,
    val labelRes: Int,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector,
    val testTag: String
)

private val TopLevelTabs = listOf(
    TopLevelTab(
        route = BhaktiRoutes.CHANNEL,
        labelRes = R.string.nav_channel,
        selectedIcon = Icons.Filled.PlayCircle,
        unselectedIcon = Icons.Outlined.PlayCircle,
        testTag = "nav_tab_channel"
    ),
    TopLevelTab(
        route = BhaktiRoutes.DEVOTION,
        labelRes = R.string.nav_devotion,
        selectedIcon = Icons.Filled.SelfImprovement,
        unselectedIcon = Icons.Outlined.SelfImprovement,
        testTag = "nav_tab_devotion"
    ),
    TopLevelTab(
        route = BhaktiRoutes.SAVED,
        labelRes = R.string.nav_saved,
        selectedIcon = Icons.Filled.Bookmark,
        unselectedIcon = Icons.Outlined.BookmarkBorder,
        testTag = "nav_tab_saved"
    ),
    TopLevelTab(
        route = BhaktiRoutes.CREATOR,
        labelRes = R.string.nav_creator,
        selectedIcon = Icons.Filled.TrendingUp,
        unselectedIcon = Icons.Outlined.TrendingUp,
        testTag = "nav_tab_creator"
    )
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BhaktiDharaApp(
    viewModel: MainViewModel = viewModel()
) {
    val channelState by viewModel.channelUiState.collectAsStateWithLifecycle()
    val preferences by viewModel.userPreferences.collectAsStateWithLifecycle()
    val bookmarkedVideos by viewModel.bookmarkedVideos.collectAsStateWithLifecycle()
    val recentlyWatched by viewModel.recentlyWatched.collectAsStateWithLifecycle()
    val titleDraft by viewModel.titleDraft.collectAsStateWithLifecycle()
    val titleAnalysis by viewModel.titleAnalysis.collectAsStateWithLifecycle()

    val systemDark = isSystemInDarkTheme()
    val useDarkTheme = when (preferences.themeMode) {
        "dark" -> true
        "light" -> false
        else -> systemDark
    }

    BhaktiDharaTheme(darkTheme = useDarkTheme) {
        val navController = rememberNavController()
        val backStackEntry by navController.currentBackStackEntryAsState()
        val currentRoute = backStackEntry?.destination?.route
        val isPlayerScreen = currentRoute == BhaktiRoutes.PLAYER

        val navigateToTab: (String) -> Unit = { route ->
            navController.navigate(route) {
                popUpTo(navController.graph.findStartDestination().id) {
                    saveState = true
                }
                launchSingleTop = true
                restoreState = true
            }
        }

        BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
            val useRail = maxWidth >= 600.dp

            Scaffold(
                modifier = Modifier.fillMaxSize(),
                contentWindowInsets = WindowInsets.safeDrawing,
                topBar = {
                    if (!isPlayerScreen) {
                        TopAppBar(
                            title = {
                                Row(
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                                ) {
                                    Image(
                                        painter = painterResource(id = R.drawable.img_bhakti_emblem),
                                        contentDescription = "Indian Bhakti Dhara profile picture",
                                        modifier = Modifier
                                            .size(34.dp)
                                            .clip(CircleShape)
                                            .border(1.5.dp, Color(0xFFF4C56A), CircleShape),
                                        contentScale = ContentScale.Crop
                                    )
                                    Text(
                                        text = stringResource(R.string.channel_full_name),
                                        style = MaterialTheme.typography.headlineSmall
                                    )
                                }
                            },
                            actions = {
                                IconButton(
                                    onClick = {
                                        val nextMode = if (useDarkTheme) "light" else "dark"
                                        viewModel.setThemeMode(nextMode)
                                    },
                                    modifier = Modifier.testTag("toggle_theme_button")
                                ) {
                                    Icon(
                                        imageVector = if (useDarkTheme) {
                                            Icons.Filled.LightMode
                                        } else {
                                            Icons.Filled.DarkMode
                                        },
                                        contentDescription = "Toggle light or dark theme"
                                    )
                                }
                            },
                            colors = TopAppBarDefaults.topAppBarColors(
                                containerColor = MaterialTheme.colorScheme.background
                            )
                        )
                    }
                },
                bottomBar = {
                    if (!useRail && !isPlayerScreen) {
                        NavigationBar {
                            TopLevelTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationBarItem(
                                    selected = selected,
                                    onClick = { navigateToTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = { Text(stringResource(tab.labelRes)) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }
                }
            ) { innerPadding ->
                Row(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    if (useRail && !isPlayerScreen) {
                        NavigationRail {
                            TopLevelTabs.forEach { tab ->
                                val selected = currentRoute == tab.route
                                NavigationRailItem(
                                    selected = selected,
                                    onClick = { navigateToTab(tab.route) },
                                    icon = {
                                        Icon(
                                            imageVector = if (selected) tab.selectedIcon else tab.unselectedIcon,
                                            contentDescription = stringResource(tab.labelRes)
                                        )
                                    },
                                    label = { Text(stringResource(tab.labelRes)) },
                                    modifier = Modifier.testTag(tab.testTag)
                                )
                            }
                        }
                    }

                    NavHost(
                        navController = navController,
                        startDestination = BhaktiRoutes.CHANNEL,
                        modifier = Modifier.weight(1f)
                    ) {
                        composable(BhaktiRoutes.CHANNEL) {
                            ChannelScreen(
                                uiState = channelState,
                                onSelectCategory = viewModel::selectCategory,
                                onSearchQueryChange = viewModel::updateSearchQuery,
                                onRefresh = viewModel::refreshChannelFeed,
                                onVideoClick = { video ->
                                    navController.navigate(BhaktiRoutes.playerRoute(video.videoId))
                                },
                                onToggleBookmark = viewModel::toggleBookmark
                            )
                        }

                        composable(BhaktiRoutes.DEVOTION) {
                            DevotionScreen(
                                preferences = preferences,
                                onIncrementJapa = viewModel::incrementJapa,
                                onResetMala = viewModel::resetCurrentMala,
                                onSelectMantra = viewModel::selectMantra,
                                onSearchChannelTopic = { keyword ->
                                    viewModel.selectCategory("All")
                                    viewModel.updateSearchQuery(keyword)
                                    navigateToTab(BhaktiRoutes.CHANNEL)
                                }
                            )
                        }

                        composable(BhaktiRoutes.SAVED) {
                            SavedScreen(
                                bookmarkedVideos = bookmarkedVideos,
                                recentlyWatched = recentlyWatched,
                                onVideoClick = { video ->
                                    navController.navigate(BhaktiRoutes.playerRoute(video.videoId))
                                },
                                onToggleBookmark = viewModel::toggleBookmark,
                                onBrowseChannel = { navigateToTab(BhaktiRoutes.CHANNEL) }
                            )
                        }

                        composable(BhaktiRoutes.CREATOR) {
                            CreatorHubScreen(
                                plannedTopicIds = preferences.plannedTopicIds,
                                titleDraft = titleDraft,
                                titleAnalysis = titleAnalysis,
                                channelVideos = channelState.videos,
                                onTogglePlannedTopic = viewModel::togglePlannedTopic,
                                onTitleDraftChange = viewModel::updateTitleDraft
                            )
                        }

                        composable(
                            route = BhaktiRoutes.PLAYER,
                            arguments = listOf(navArgument("videoId") { type = NavType.StringType })
                        ) { entry ->
                            val videoId = entry.arguments?.getString("videoId").orEmpty()
                            val video by viewModel.observeVideo(videoId)
                                .collectAsStateWithLifecycle(initialValue = null)
                            VideoPlayerScreen(
                                video = video,
                                videoId = videoId,
                                onBack = { navController.popBackStack() },
                                onMarkWatched = viewModel::markVideoWatched,
                                onToggleBookmark = viewModel::toggleBookmark,
                                onOptimizeTitle = { title ->
                                    viewModel.updateTitleDraft(title)
                                    navController.popBackStack()
                                    navigateToTab(BhaktiRoutes.CREATOR)
                                }
                            )
                        }
                    }
                }
            }
        }
    }
}
