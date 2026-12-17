package com.example.saboreaasturias.feature.favorites

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saboreaasturias.domain.usecase.GetFavoriteRecipesUseCase
import com.example.saboreaasturias.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class FavoritesViewModel @Inject constructor(
    private val getFavoriteRecipesUseCase: GetFavoriteRecipesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow<FavoritesUiState>(FavoritesUiState.Loading)
    val uiState: StateFlow<FavoritesUiState> = _uiState.asStateFlow()

    init {
        observeFavorites()
    }

    fun onEvent(event: FavoritesEvent) {
        when (event) {
            is FavoritesEvent.FavoriteClicked -> toggleFavorite(event.recipeId)
            is FavoritesEvent.RecipeClicked -> Unit   // 🧭 la navegación la gestiona FavoritesScreen
        }
    }

    private fun observeFavorites() {
        viewModelScope.launch {
            getFavoriteRecipesUseCase().collect { favorites ->
                _uiState.value =
                    if (favorites.isEmpty()) FavoritesUiState.Empty
                    else FavoritesUiState.Success(favorites)
            }
        }
    }

    private fun toggleFavorite(recipeId: Int) {
        val state = _uiState.value as? FavoritesUiState.Success ?: return
        val recipe = state.recipes.find { it.id == recipeId } ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(recipe)
        }
    }
}
