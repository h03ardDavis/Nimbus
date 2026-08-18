package com.roxok.nimbus.navigation

import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeContentPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventDispatcherOwner
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner
import com.kyant.backdrop.backdrops.layerBackdrop
import com.kyant.backdrop.backdrops.rememberLayerBackdrop
import android.app.Application
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import com.roxok.nimbus.R
import com.roxok.nimbus.ui.screen.playerScreen.presentation.ControlCenter
import com.roxok.nimbus.ui.component.CreateButton
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.ui.component.MediaControl
import com.roxok.nimbus.ui.component.MediaControlState
import com.roxok.nimbus.ui.component.TitleTopAppBar
import com.roxok.nimbus.ui.screen.libraryScreen.LibraryScreen
import com.roxok.nimbus.ui.screen.playerScreen.presentation.ControlCenterState
import com.roxok.nimbus.ui.screen.settingScreen.presentation.SettingPage
import com.roxok.nimbus.ui.screen.trackScreen.data.MainTrackViewModel
import com.roxok.nimbus.ui.screen.trackScreen.presentation.TrackScreen
import com.roxok.nimbus.ui.theme.NimbusTheme


//TODO optimize navigation feel slow
@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier,
) {
    val context = LocalContext.current
    val mainTrackViewModel = viewModel<MainTrackViewModel>(
        factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return MainTrackViewModel(context.applicationContext as Application) as T
            }
        }
    )

    NimbusTheme {
        val background = MaterialTheme.colorScheme.surface
        val backdrop = rememberLayerBackdrop {
            drawRect(background)
            drawContent()
        }
        val navigationState = rememberNavigationState(
            startRoute = Route.Track,
            topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
        )
        val navigator = remember {
            Navigator(navigationState)
        }
        val currentOwner = LocalNavigationEventDispatcherOwner.current
        val dispatcherOwner = if (currentOwner != null) {
            currentOwner
        } else {
            val dispatcher = remember { NavigationEventDispatcher() }
            DisposableEffect(dispatcher) {
                onDispose { dispatcher.dispose() }
            }
            remember(dispatcher) {
                object : NavigationEventDispatcherOwner {
                    override val navigationEventDispatcher = dispatcher
                }
            }
        }

        CompositionLocalProvider(LocalNavigationEventDispatcherOwner provides dispatcherOwner) {
            Scaffold(//TODO delete scaffold and use box with insets
                contentWindowInsets = WindowInsets(0.dp),
                modifier = modifier,
                topBar = {
                    TitleTopAppBar(
                        title = navigationState.title,
                        iconButton = {
                            if (navigationState.currentRoute !in TOP_LEVEL_DESTINATIONS) {
                                IconButtonComponent(
                                    onClick = navigator::goBack,
                                    painter = painterResource(R.drawable.back),
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier
                                        .size(40.dp)
                                        .offset((-13).dp)
                                        .height(30.dp)
                                )
                            }
                        },
                        actionButton = {
                            if (navigationState.currentRoute in TOP_LEVEL_DESTINATIONS) {
                                IconButtonComponent(
                                    onClick = { navigator.navigate(Route.Settings) },
                                    painter = painterResource(R.drawable.more_vert),
                                    contentDescription = "Setting",
                                    tint = MaterialTheme.colorScheme.onSurface,
                                    modifier = Modifier
                                        .size(40.dp)
                                )
                            }
                        }
                    )
                },
                bottomBar = {
                }
            ) { innerPadding ->
                SharedTransitionLayout(){
                    Box(modifier = modifier.fillMaxSize()) {
                        NavDisplay(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(innerPadding)
                                .layerBackdrop(backdrop)
                                .consumeWindowInsets(innerPadding),
                            onBack = navigator::goBack,
                            entries = navigationState.toEntries(
                                entryProvider {
                                    entry<Route.Track> {
                                        TrackScreen(
                                            viewModel = mainTrackViewModel
                                        )
                                    }
                                    entry<Route.Folder> {
                                        Box(
                                            modifier = Modifier
                                                .fillMaxSize(),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Text("Settings")
                                        }
                                    }
                                    entry<Route.Library> {
                                        LibraryScreen()
                                        /*TodoListScreen(
                                            onTodoClick = {
                                                navigator.navigate(Route.TodoDetail(it))
                                            }
                                        )*/
                                    }
                                    entry<Route.Settings> {
                                        SettingPage(
                                            //onBackClick = navigator::goBack
                                        )
                                    }
                                    entry<Route.ControlCenter> {
                                        ControlCenterState(
                                            scrollState = null,
                                            viewModel = mainTrackViewModel
                                        )
                                    }
                                    /*This would be the album detail
                                    entry<Route.TodoDetail> {
                                        TodoDetailScreen(
                                            todo = it.todo
                                        )
                                    }*/

                                }
                            )
                        )
                        if (navigationState.currentRoute in TOP_LEVEL_DESTINATIONS) {
                            Box(
                                modifier = Modifier
                                    .align(Alignment.BottomCenter)
                                    .safeContentPadding()
                                    .padding(5.dp)
                                    .fillMaxWidth()
                            ) {
                                Column() {
                                    MediaControlState(
                                        backdrop,
                                        onClick = {
                                            navigator.navigate(Route.ControlCenter)
                                        },
                                        viewModel = mainTrackViewModel
                                    )
                                    Row(Modifier.padding(top = 5.dp)) {
                                        NimbusNavigationBar(
                                            selectedKey = navigationState.topLevelRoute,
                                            onSelectedKey = {
                                                navigator.navigate(it)
                                            },
                                            backdrop = backdrop,
                                            modifier = Modifier.weight(1f)
                                        )
                                        Spacer(modifier = Modifier.width(5.dp))
                                        CreateButton(
                                            onClick = {},
                                            backdrop
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}