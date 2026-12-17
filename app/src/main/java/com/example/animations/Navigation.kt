package com.example.animations

import androidx.compose.animation.AnimatedContentTransitionScope
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.tween
import androidx.compose.runtime.Composable
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun AppNavigation(
    darkTheme: MutableState<Boolean> = mutableStateOf(false),
    onToggleTheme: () -> Unit = {}
) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "list",
        // TODO 6: Implementirati tranziciju unaprijed i unazad prilikom promjene zaslona.

        enterTransition = { slideIntoContainer(
            towards = AnimatedContentTransitionScope.SlideDirection.Left,
            animationSpec = tween(700)
        )},
        exitTransition = { slideOutOfContainer(
            towards = AnimatedContentTransitionScope.SlideDirection.Left,
            animationSpec = tween(700)
        ) },
        popEnterTransition = { slideIntoContainer(
            towards = AnimatedContentTransitionScope.SlideDirection.Right,
            animationSpec = tween(700)
        ) },
        popExitTransition = { slideOutOfContainer(
            towards = AnimatedContentTransitionScope.SlideDirection.Right,
            animationSpec = tween(700)
        ) }
    ) {
        composable("list") {
            TaskListScreen(
                onTaskClick = { task -> navController.navigate("details/${task.id}") },
                darkTheme = darkTheme,
                onToggleTheme = onToggleTheme
            )
        }
        composable("details/{taskId}") { entry ->
            val id = entry.arguments?.getString("taskId")?.toIntOrNull()
            val task = allTasks.firstOrNull { it.id == id }

            if (task != null) {
                TaskDetailsScreen(task = task, onBack = { navController.popBackStack() })
            }
        }
    }
}