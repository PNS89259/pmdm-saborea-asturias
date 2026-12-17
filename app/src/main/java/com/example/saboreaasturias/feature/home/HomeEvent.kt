package com.example.saboreaasturias.feature.home

sealed interface HomeEvent {
    data class RecipeClicked(val recipeId: Int): HomeEvent
    data class FavoriteClicked(val recipeId: Int): HomeEvent
    data object RetryClicked: HomeEvent

}