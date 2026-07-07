package com.roxok.nimbus.navigation

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import androidx.navigationevent.NavigationEventDispatcher
import androidx.navigationevent.NavigationEventDispatcherOwner
import androidx.navigationevent.compose.LocalNavigationEventDispatcherOwner
import com.roxok.nimbus.ui.component.IconButtonComponent
import com.roxok.nimbus.ui.component.TitleTopAppBar
import com.roxok.nimbus.ui.screen.libraryScreen.LibraryScreen
import com.roxok.nimbus.ui.screen.settingScreen.presentation.SettingPage
import com.roxok.nimbus.ui.screen.trackScreen.presentation.TrackScreen
import com.roxok.nimbus.ui.theme.NimbusTheme
import com.roxok.nimbus.R


//TODO optimize navigation feel slow
@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val navigationState = rememberNavigationState(
        startRoute = Route.Track,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember {
        Navigator(navigationState)
    }

    // Provide a NavigationEventDispatcher if one is not already provided by the host (e.g. in Previews)
    // This is required by NavDisplay for back handling.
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
        NimbusTheme(darkTheme = true){
            Scaffold(
                modifier = modifier,
                topBar = {
                    //if (navigationState.currentRoute != Route.Settings) {
                        TitleTopAppBar(
                            index = 0,
                            title = if (navigationState.currentRoute != Route.Settings) navigationState.title else "Settings",
                            onSettingClick = { navigator.navigate(Route.Settings) },
                            iconButton = {
                                if (navigationState.currentRoute == Route.Settings){
                                    IconButtonComponent(
                                        onClick = navigator::goBack,
                                        painter = painterResource(R.drawable.back),
                                        contentDescription = null,
                                        tint = MaterialTheme.colorScheme.onSurface
                                    )
                                }
                            }
                        )
                   // }
                },
                bottomBar = {
                    if (navigationState.currentRoute != Route.Settings) {
                        NimbusNavigationBar(
                            selectedKey = navigationState.topLevelRoute,
                            onSelectedKey = {
                                navigator.navigate(it)
                            },
                            modifier = Modifier
                        )
                    }
                }
            ) { innerPadding ->
                NavDisplay(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding),
                    onBack = navigator::goBack,
                    entries = navigationState.toEntries(
                        entryProvider {
                            entry<Route.Track> {
                                TrackScreen(
                                    /* TODO onTodoClick = {
                                        navigator.navigate(Route.TodoDetail(it)) convert to open album
                                    }*/
                                )
                            }
                            entry<Route.Create> {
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
                            entry<Route.Settings>{
                                SettingPage(
                                    //onBackClick = navigator::goBack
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
            }
        }
    }
}