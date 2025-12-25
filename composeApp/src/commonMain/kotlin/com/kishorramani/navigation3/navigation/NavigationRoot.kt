package com.kishorramani.navigation3.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideIn
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import com.kishorramani.navigation3.screens.ChangeSettingScreen
import com.kishorramani.navigation3.scenes.ListDetailScene
import com.kishorramani.navigation3.scenes.rememberListDetailStrategy
import com.kishorramani.navigation3.screens.SettingScreen
import com.kishorramani.navigation3.screens.TodoDetailsScreen
import com.kishorramani.navigation3.screens.TodoListScreen

@Composable
fun NavigationRoot(
    modifier: Modifier = Modifier
) {
    val navigationState = rememberNavigationState(
        startRoute = Route.TodoList,
        topLevelRoutes = TOP_LEVEL_DESTINATIONS.keys
    )
    val navigator = remember {
        Navigator(navigationState)
    }
    val resultStore = rememberResultStore()
    Scaffold(
        modifier = modifier,
        bottomBar = {
            TodoNavigationBar(
                selectedKey = navigationState.topLevelRoute,
                onSelectKey = {
                    navigator.navigate(it)
                }
            )
        }
    ) { innerPadding ->
        NavDisplay(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding),
            onBack = navigator::goBack,
            transitionSpec = {
                slideInHorizontally(animationSpec = tween(durationMillis = 1000)) { it } + fadeIn(animationSpec = tween(durationMillis = 1000))togetherWith
                        slideOutHorizontally(animationSpec = tween(durationMillis = 1000)) { -it } + fadeOut(animationSpec = tween(durationMillis = 1000))
            },
            popTransitionSpec = {
                slideInHorizontally { -it } + fadeIn() togetherWith slideOutHorizontally { it } + fadeOut()
            },
            predictivePopTransitionSpec = {
                slideInHorizontally { -it } + fadeIn() togetherWith slideOutHorizontally { it } + fadeOut()
            },
            sceneStrategy = rememberListDetailStrategy(),
            entries = navigationState.toEntries(
                entryProvider {
                    entry<Route.TodoList>(
                        metadata = ListDetailScene.listPane()
                    ) {
                        TodoListScreen(
                            onTodoClick = {
                                navigator.navigate(Route.TodoDetail(it))
                            }
                        )
                    }
                    entry<Route.TodoFavourite>(
                        metadata = ListDetailScene.listPane()
                    ) {
                        TodoListScreen(
                            onTodoClick = {
                                navigator.navigate(Route.TodoDetail(it))
                            }
                        )
                    }
                    entry<Route.TodoDetail>(
                        metadata = ListDetailScene.detailPane()
                    ) {
                        TodoDetailsScreen(
                            todo = it.todo
                        )
                    }
                    entry<Route.Settings> {
                        SettingScreen(
                            resultStore = resultStore,
                            onChangeSettingClick = {
                                navigator.navigate(Route.ChangeSetting)
                            }
                        )
                    }

                    entry<Route.ChangeSetting> {
                        ChangeSettingScreen(
                            resultStore = resultStore,
                            onSave = {
                                navigator.goBack()
                            }
                        )
                    }
                },
            ),
        )
    }
}
