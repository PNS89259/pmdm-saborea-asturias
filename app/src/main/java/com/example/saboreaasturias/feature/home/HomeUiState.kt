package com.example.saboreaasturias.feature.home

import com.example.saboreaasturias.domain.model.Recipe

sealed interface HomeUiState {
    data object Loading : HomeUiState
    data class Success(val recipes: List<Recipe>) : HomeUiState
    data class Error(val message: String) : HomeUiState
}