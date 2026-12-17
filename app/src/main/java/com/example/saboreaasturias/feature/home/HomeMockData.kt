package com.example.saboreaasturias.feature.home

import com.example.saboreaasturias.domain.model.Recipe

val mockRecipes = listOf(
    Recipe(
        id = 0,
        name = "Merluza a la Asturiana",
//        imageUrl = "https://www.themealdb.com/images/media/meals/4yjart1763248459.jpg",
        imageUrl = "https://picsum.photos/seed/merluza/400/600",
        isFavorite = false
    ),
    Recipe(
        id = 1,
        name = "Ensalada de Verdinas con Verduras",
//        imageUrl = "https://www.themealdb.com/images/media/meals/6cskio1763338156.jpg",
        imageUrl = "https://picsum.photos/seed/verdinas/400/300",
        isFavorite = false
    ),
    Recipe(
        id = 2,
        name = "Sopa de Pescado Asturiana",
        imageUrl = "https://www.themealdb.com/images/media/meals/kggfo91763288633.jpg",
        isFavorite = false
    ),
    Recipe(
        id = 3,
        name = "Truchas del Nalón al Vapor",
        imageUrl = "https://www.themealdb.com/images/media/meals/yhi46r1763330279.jpg",
        isFavorite = false
    )
)
 