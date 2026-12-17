package com.example.saboreaasturias.domain.usecase

import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.repository.RecipeRepository
import javax.inject.Inject

class ToggleFavoriteUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    suspend operator fun invoke(recipe: Recipe) {
        if (recipe.isFavorite) {
            repository.removeFavorite(recipe)
        } else {
            repository.addFavorite(recipe)
        }
    }
}
