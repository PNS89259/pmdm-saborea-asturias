package com.example.saboreaasturias.domain.model

data class RecipeDetail(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val category: String,
    val area: String,
    val instructions: String,
    val youtubeUrl: String?,
    val ingredients: List<RecipeIngredient>,
    val isFavorite: Boolean = false
)

// Convierte de un modelo de datos de la app a otro modelo de datos
fun RecipeDetail.toRecipe() = Recipe(
    id = id,
    name = name,
    imageUrl = imageUrl,
    isFavorite = isFavorite
)