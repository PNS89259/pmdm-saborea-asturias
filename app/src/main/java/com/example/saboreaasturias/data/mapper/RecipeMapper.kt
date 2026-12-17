package com.example.saboreaasturias.data.mapper

import com.example.saboreaasturias.data.local.entity.FavoriteRecipeEntity
import com.example.saboreaasturias.data.remote.dto.RecipeDetailDto
import com.example.saboreaasturias.data.remote.dto.RecipeDto
import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.domain.model.RecipeIngredient

fun RecipeDto.toDomain(): Recipe = Recipe(
    id = id.toInt(),
    name = name,
    imageUrl = imageUrl
)

fun RecipeDetailDto.toDomain(): RecipeDetail = RecipeDetail(
    id = id.toInt(),
    name = name,
    imageUrl = imageUrl,
    category = category.orEmpty(),
    area = area.orEmpty(),
    instructions = instructions.orEmpty(),
    youtubeUrl = youtubeUrl?.takeIf { it.isNotBlank() },
    ingredients = toIngredients()
)

private fun RecipeDetailDto.toIngredients(): List<RecipeIngredient> = listOf(
    ingredient1 to measure1,
    ingredient2 to measure2,
    ingredient3 to measure3,
    ingredient4 to measure4,
    ingredient5 to measure5,
    ingredient6 to measure6,
    ingredient7 to measure7,
    ingredient8 to measure8,
    ingredient9 to measure9,
    ingredient10 to measure10,
    ingredient11 to measure11,
    ingredient12 to measure12,
    ingredient13 to measure13,
    ingredient14 to measure14,
    ingredient15 to measure15,
    ingredient16 to measure16,
    ingredient17 to measure17,
    ingredient18 to measure18,
    ingredient19 to measure19,
    ingredient20 to measure20,
).mapNotNull { (name, measure) ->
    if (name.isNullOrBlank()) {
        null
    } else {
        RecipeIngredient(
            name = name.trim(),
            measure = measure?.trim().orEmpty()
        )
    }
}

// MAPPERS PARA TRABAJAR CON BBDD
fun FavoriteRecipeEntity.toDomain(): Recipe = Recipe(
    id=id,
    name=name,
    imageUrl=imageUrl,
    isFavorite= true
)

fun Recipe.toEntity(): FavoriteRecipeEntity = FavoriteRecipeEntity(
    id=id,
    name=name,
    imageUrl=imageUrl,
)