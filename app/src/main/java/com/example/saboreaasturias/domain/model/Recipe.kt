package com.example.saboreaasturias.domain.model

data class Recipe(
    val id: Int,
    val name: String,
    val imageUrl: String,
    val isFavorite: Boolean = false
)
