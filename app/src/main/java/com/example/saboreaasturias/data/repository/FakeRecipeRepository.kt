package com.example.saboreaasturias.data.repository

import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.domain.model.RecipeIngredient
import com.example.saboreaasturias.domain.repository.RecipeRepository
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.update
import javax.inject.Inject

class FakeRecipeRepository @Inject constructor() : RecipeRepository {

    // 🧪 Los favoritos de prueba, en memoria (se observan igual que los de Room)
    private val favorites = MutableStateFlow<List<Recipe>>(emptyList())

    override suspend fun getRecipes(): List<Recipe> {
        delay(2000L)   // ⏳ simula lo que tardaría una petición a Internet
        return fakeRecipes
    }

    override suspend fun getRecipeById(id: Int): RecipeDetail? {
        delay(1000L)
        val recipe = fakeRecipes.find { it.id == id } ?: return null
        return RecipeDetail(
            id = recipe.id,
            name = recipe.name,
            imageUrl = recipe.imageUrl,
            category = "Receta de prueba",
            area = "Asturias",
            instructions = "Estas son las instrucciones de una receta de prueba.",
            youtubeUrl = null,
            ingredients = listOf(
                RecipeIngredient(name = "Ingrediente de prueba", measure = "1 unidad"),
                RecipeIngredient(name = "Sal", measure = "al gusto")
            )
        )
    }

    override fun observeFavorites(): Flow<List<Recipe>> = favorites

    override suspend fun addFavorite(recipe: Recipe) {
        favorites.update { list -> list + recipe.copy(isFavorite = true) }
    }

    override suspend fun removeFavorite(recipe: Recipe) {
        favorites.update { list -> list.filterNot { it.id == recipe.id } }
    }
}

// 🧪 Recetas de prueba de la capa de datos
private val fakeRecipes = listOf(
    Recipe(
        id = 0,
        name = "Merluza a la Asturiana",
        imageUrl = "https://www.themealdb.com/images/media/meals/4yjart1763248459.jpg"
    ),
    Recipe(
        id = 1,
        name = "Ensalada de Verdinas con Verduras",
        imageUrl = "https://www.themealdb.com/images/media/meals/6cskio1763338156.jpg"
    ),
    Recipe(
        id = 2,
        name = "Sopa de Pescado Asturiana",
        imageUrl = "https://www.themealdb.com/images/media/meals/kggfo91763288633.jpg"
    ),
    Recipe(
        id = 3,
        name = "Truchas del Nalón al Vapor",
        imageUrl = "https://www.themealdb.com/images/media/meals/yhi46r1763330279.jpg"
    )
)
