package com.example.saboreaasturias.data.remote.api

import com.example.saboreaasturias.data.remote.dto.RecipeDetailResponseDto
import com.example.saboreaasturias.data.remote.dto.RecipesResponseDto
import retrofit2.http.GET
import retrofit2.http.Query

interface TheMealDbApi {
    @GET("filter.php")
    suspend fun getRecipesByArea(@Query("a") area:String = "Spanish"): RecipesResponseDto

    @GET("search.php")
    suspend fun searchRecipesByName(@Query("s") name: String): RecipesResponseDto

    @GET("lookup.php")
    suspend fun getRecipesById(@Query("i") id: Int): RecipeDetailResponseDto

}