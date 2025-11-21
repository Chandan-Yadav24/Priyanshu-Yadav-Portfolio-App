package com.chan.priyanshuyadav.ui.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.chan.priyanshuyadav.ui.screens.*

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Experience : Screen("experience")
    object Education : Screen("education")
    object Highlights : Screen("highlights")
    object Hobbies : Screen("hobbies")
}

@Composable
fun NavGraph(navController: NavHostController, startDestination: String = Screen.Home.route) {
    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController)
        }
        composable(Screen.Experience.route) {
            ExperienceScreen(navController)
        }
        composable(Screen.Education.route) {
            EducationScreen(navController)
        }
        composable(Screen.Highlights.route) {
            HighlightsScreen(navController)
        }
        composable(Screen.Hobbies.route) {
            HobbiesScreen(navController)
        }
    }
}