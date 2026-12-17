package com.example.saboreaasturias.feature.favorites

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun FavoritesScreen(
    onRecipeClick: (Int) -> Unit,
    modifier: Modifier = Modifier,
    viewModel: FavoritesViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    FavoritesContent(
        uiState = uiState,
        onEvent = { event ->
            when (event) {
                is FavoritesEvent.RecipeClicked -> onRecipeClick(event.recipeId)   // 🧭 navegación: sube
                else -> viewModel.onEvent(event)                                   // 🧠 estado: al ViewModel
            }
        },
        modifier = modifier
    )
}
