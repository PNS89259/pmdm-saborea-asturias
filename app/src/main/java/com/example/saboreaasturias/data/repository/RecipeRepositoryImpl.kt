package com.example.saboreaasturias.data.repository

import com.example.saboreaasturias.data.local.datasource.RecipeLocalDataSource
import com.example.saboreaasturias.data.mapper.toDomain
import com.example.saboreaasturias.data.mapper.toEntity
import com.example.saboreaasturias.data.remote.datasource.RecipeRemoteDataSource
import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class RecipeRepositoryImpl @Inject constructor(
    private val remoteDataSource: RecipeRemoteDataSource,
    private val localDataSource: RecipeLocalDataSource       // 🆕 Room
) : RecipeRepository {

    override suspend fun getRecipes(): List<Recipe> =
        remoteDataSource.getRecipes().map { it.toDomain() }

    override suspend fun getRecipeById(id: Int): RecipeDetail? =
        remoteDataSource.getRecipeById(id)?.toDomain()

    override fun observeFavorites(): Flow<List<Recipe>> =
        localDataSource.observeFavorites().map { favorites ->
            favorites.map { it.toDomain() }
        }

    override suspend fun addFavorite(recipe: Recipe) =
        localDataSource.addFavorite(recipe.toEntity())

    override suspend fun removeFavorite(recipe: Recipe) =
        localDataSource.removeFavorite(recipe.toEntity())
}
