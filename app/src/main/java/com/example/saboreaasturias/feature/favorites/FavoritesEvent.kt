package com.example.saboreaasturias.feature.favorites

sealed interface FavoritesEvent {
    data class RecipeClicked(val recipeId: Int) : FavoritesEvent     // 👆 abrir el detalle
    data class FavoriteClicked(val recipeId: Int) : FavoritesEvent   // 💔 quitar de favoritos
}
