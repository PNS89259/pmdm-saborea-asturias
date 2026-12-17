package com.example.saboreaasturias.feature.favorites

import com.example.saboreaasturias.domain.model.Recipe

sealed interface FavoritesUiState {
    data object Loading : FavoritesUiState
    data object Empty : FavoritesUiState
    data class Success(val recipes: List<Recipe>) : FavoritesUiState
}
