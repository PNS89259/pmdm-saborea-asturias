package com.example.saboreaasturias.domain.usecase

import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.flow
import javax.inject.Inject

class GetRecipeDetailUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    operator fun invoke(id: Int): Flow<RecipeDetail?> =
        flow { emit(repository.getRecipeById(id)) }
            .combine(repository.observeFavorites()) { recipe, favorites ->
                recipe?.copy(isFavorite = favorites.any { it.id == recipe.id })
            }
}
