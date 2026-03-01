package com.chernikov.movietracker.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.chernikov.movietracker.data.repository.MovieRepository
import com.chernikov.movietracker.ui.screens.details.DetailsScreen
import com.chernikov.movietracker.ui.screens.home.HomeScreen
import com.chernikov.movietracker.ui.screens.mylist.MyListScreen
import com.chernikov.movietracker.ui.screens.search.SearchScreen

sealed class Screen(val route: String) {
    object Home : Screen("home")
    object Search : Screen("search")
    object MyList : Screen("mylist")
    object Details : Screen("details/{movieId}/{mediaType}") {
        fun createRoute(movieId: Int, mediaType: String) = "details/$movieId/$mediaType"
    }
}

@Composable
fun AppNavigation(
    navController: NavHostController,
    repository: MovieRepository,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Screen.Home.route,
        modifier = modifier
    ) {
        composable(Screen.Home.route) {
            HomeScreen(navController = navController, repository = repository)
        }
        composable(Screen.Search.route) {
            SearchScreen(navController = navController, repository = repository)
        }
        composable(Screen.MyList.route) {
            MyListScreen(navController = navController, repository = repository)
        }
        composable(Screen.Details.route) { backStackEntry ->
            val movieId = backStackEntry.arguments?.getString("movieId")?.toIntOrNull() ?: return@composable
            val mediaType = backStackEntry.arguments?.getString("mediaType") ?: "movie"
            DetailsScreen(
                movieId = movieId,
                mediaType = mediaType,
                navController = navController,
                repository = repository
            )
        }
    }
}