package com.example.saboreaasturias.data.remote.datasource

import com.example.saboreaasturias.data.remote.api.TheMealDbApi
import com.example.saboreaasturias.data.remote.dto.RecipeDetailDto
import com.example.saboreaasturias.data.remote.dto.RecipeDto
import javax.inject.Inject

class RecipeRemoteDataSource @Inject constructor(
    private val api: TheMealDbApi
) {
    suspend fun getRecipes(): List<RecipeDto> = api
        .getRecipesByArea()
        .meals.orEmpty()

    suspend fun getRecipeById(id:Int): RecipeDetailDto? = api
        .getRecipesById(id)
        .meals?.firstOrNull()
}