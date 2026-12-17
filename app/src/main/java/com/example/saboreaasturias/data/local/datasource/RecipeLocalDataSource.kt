package com.example.saboreaasturias.data.local.datasource

import com.example.saboreaasturias.data.local.dao.FavoriteRecipeDao
import com.example.saboreaasturias.data.local.entity.FavoriteRecipeEntity
import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class RecipeLocalDataSource @Inject constructor(
    private val favoriteRecipeDao: FavoriteRecipeDao
) {
    fun observeFavorites(): Flow<List<FavoriteRecipeEntity>> =
        favoriteRecipeDao.observeFavorites()

    suspend fun addFavorite(recipe: FavoriteRecipeEntity) =
        favoriteRecipeDao.insert(recipe)

    suspend fun removeFavorite(recipe: FavoriteRecipeEntity) =
        favoriteRecipeDao.delete(recipe)
}
