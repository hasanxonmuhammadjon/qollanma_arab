package com.example.qollanma.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.qollanma.ui.MainShell
import com.example.qollanma.ui.components.HeaderMenuItem
import com.example.qollanma.ui.rememberAppState
import com.example.qollanma.ui.screens.ExerciseRunnerScreen
import com.example.qollanma.ui.screens.ProfileScreen
import com.example.qollanma.ui.screens.RatingScreen
import com.example.qollanma.ui.screens.ReferencesScreen
import com.example.qollanma.ui.screens.TopicDetailScreen

object Routes {
    const val HOME = "home"
    const val TOPIC = "topic/{topicFile}"
    const val EXERCISE = "exercise/{categoryId}"
    const val REFERENCES = "references"
    const val RATING = "rating"
    const val PROFILE = "profile"

    fun topic(file: String) = "topic/$file"
    fun exercise(id: String) = "exercise/$id"
}

@Composable
fun AppNavGraph(navController: NavHostController = rememberNavController()) {
    val appState = rememberAppState()

    NavHost(navController = navController, startDestination = Routes.HOME) {
        composable(Routes.HOME) {
            MainShell(
                appState = appState,
                onTopicClick = { file -> navController.navigate(Routes.topic(file)) },
                onExerciseCategoryClick = { id -> navController.navigate(Routes.exercise(id)) },
                onMenuItem = { item ->
                    when (item) {
                        HeaderMenuItem.References -> navController.navigate(Routes.REFERENCES)
                        HeaderMenuItem.Rating     -> navController.navigate(Routes.RATING)
                        HeaderMenuItem.Profile    -> navController.navigate(Routes.PROFILE)
                    }
                }
            )
        }
        composable(
            Routes.TOPIC,
            arguments = listOf(navArgument("topicFile") { type = NavType.StringType })
        ) { backStack ->
            val file = backStack.arguments?.getString("topicFile").orEmpty()
            TopicDetailScreen(topicFile = file, onBack = { navController.popBackStack() })
        }
        composable(
            Routes.EXERCISE,
            arguments = listOf(navArgument("categoryId") { type = NavType.StringType })
        ) { backStack ->
            val id = backStack.arguments?.getString("categoryId").orEmpty()
            ExerciseRunnerScreen(categoryId = id, onBack = { navController.popBackStack() })
        }
        composable(Routes.REFERENCES) { ReferencesScreen { navController.popBackStack() } }
        composable(Routes.RATING)     { RatingScreen     { navController.popBackStack() } }
        composable(Routes.PROFILE)    { ProfileScreen(appState) { navController.popBackStack() } }
    }
}
