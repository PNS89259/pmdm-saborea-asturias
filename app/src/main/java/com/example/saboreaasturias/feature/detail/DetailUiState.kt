package com.example.saboreaasturias.feature.detail

import com.example.saboreaasturias.domain.model.RecipeDetail

sealed interface DetailUiState {
    data object Loading : DetailUiState
    data class Success(val recipe: RecipeDetail) : DetailUiState
    data class Error(val message: String) : DetailUiState
}