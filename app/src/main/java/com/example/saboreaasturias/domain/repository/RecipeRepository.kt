package com.example.saboreaasturias.domain.repository

import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.model.RecipeDetail
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    suspend fun getRecipes(): List<Recipe>
    suspend fun getRecipeById(id: Int): RecipeDetail?
    fun observeFavorites(): Flow<List<Recipe>>
    suspend fun addFavorite(recipe: Recipe)
    suspend fun removeFavorite(recipe: Recipe)
}
