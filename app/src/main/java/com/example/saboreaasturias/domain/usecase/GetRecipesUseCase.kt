package com.example.saboreaasturias.domain.usecase

import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetRecipesUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    operator fun invoke(): Flow<List<Recipe>> =
        flow { emit(repository.getRecipes()) }
            .combine(repository.observeFavorites()) { recipes, favorites ->
                val favoriteIds = favorites.map { it.id }.toSet()
                recipes.map { recipe ->
                    recipe.copy(isFavorite = recipe.id in favoriteIds)
                }
            }
}
