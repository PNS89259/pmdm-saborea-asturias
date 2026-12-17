package com.example.saboreaasturias.core.navigation

import kotlinx.serialization.Serializable

sealed interface AppDestination{
    @Serializable
    data object Home : AppDestination

    @Serializable
    data class Detail(val recipeId:Int): AppDestination

    @Serializable
    data object Favorites : AppDestination
}