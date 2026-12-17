package com.example.saboreaasturias.domain.usecase

import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class GetFavoriteRecipesUseCase @Inject constructor(
    private val repository: RecipeRepository
) {
    operator fun invoke(): Flow<List<Recipe>> = repository.observeFavorites()
}
