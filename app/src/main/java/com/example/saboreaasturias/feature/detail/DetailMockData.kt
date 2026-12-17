package com.example.saboreaasturias.feature.detail

import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.domain.model.RecipeIngredient

// 🎨 Receta de ejemplo SOLO para las Previews del detalle
val mockRecipeDetail = RecipeDetail(
    id = 0,
    name = "Merluza a la Asturiana",
    imageUrl = "https://www.themealdb.com/images/media/meals/4yjart1763248459.jpg",
    category = "Seafood",
    area = "Spanish",
    instructions = "Salpimentar la merluza y pasarla por harina. En una cazuela, " +
            "sofreír el ajo y añadir la sidra. Incorporar el pescado y las almejas " +
            "y cocinar a fuego lento hasta que se abran.",
    youtubeUrl = "https://www.youtube.com/",
    ingredients = listOf(
        RecipeIngredient(name = "Merluza", measure = "4 rodajas"),
        RecipeIngredient(name = "Almejas", measure = "200 g"),
        RecipeIngredient(name = "Sidra", measure = "1 vaso"),
        RecipeIngredient(name = "Ajo", measure = "2 dientes")
    )
)