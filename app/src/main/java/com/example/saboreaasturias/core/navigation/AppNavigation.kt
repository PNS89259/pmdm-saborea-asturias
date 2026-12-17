package com.example.saboreaasturias.core.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.example.saboreaasturias.feature.detail.DetailScreen
import com.example.saboreaasturias.feature.favorites.FavoritesScreen
import com.example.saboreaasturias.feature.home.HomeScreen

@Composable
fun AppNavigation(
    navController: NavHostController,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = AppDestination.Home,
        modifier = modifier
    ) {
        composable<AppDestination.Home> {
            HomeScreen(
                onRecipeClick = { recipeId ->
                    navController.navigate(AppDestination.Detail(recipeId = recipeId))
                }
            )
        }

        composable<AppDestination.Detail> {
            DetailScreen(
                onBackClick = { navController.navigateUp() }
            )
        }

        composable<AppDestination.Favorites> {
            FavoritesScreen(
                onRecipeClick = { recipeId ->
                    navController.navigate(AppDestination.Detail(recipeId = recipeId))
                }
            )
        }
    }
}