package com.example.saboreaasturias.data.remote.dto

import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RecipesResponseDto(
    @SerialName("meals") val meals: List<RecipeDto>?
)