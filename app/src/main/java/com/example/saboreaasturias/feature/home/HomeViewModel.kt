package com.example.saboreaasturias.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.saboreaasturias.domain.usecase.GetRecipesUseCase
import com.example.saboreaasturias.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getRecipesUseCase: GetRecipesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    // 🔒 PRIVADA y mutable: solo el ViewModel puede cambiar el estado
    private val _uiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)

    // 🔓 PÚBLICA y de solo lectura: la UI la observa, pero no puede cambiarla
    val uiState: StateFlow<HomeUiState> = _uiState.asStateFlow()

    init {
        loadRecipes()
    }

    private fun loadRecipes() {
        viewModelScope.launch {
            _uiState.value = HomeUiState.Loading
            getRecipesUseCase()
                .catch { e ->
                    _uiState.value = HomeUiState.Error(e.message ?: "Error al cargar las recetas")
                }
                .collect { recipes ->
                    _uiState.value = HomeUiState.Success(recipes)


                }


        }
    }

    fun onEvent(event: HomeEvent) {
        when (event) {
            is HomeEvent.FavoriteClicked -> toggleFavorite(event.recipeId)
            is HomeEvent.RecipeClicked -> Unit
            HomeEvent.RetryClicked -> loadRecipes()
        }
    }

    private fun toggleFavorite(recipeId: Int) {
        val state = _uiState.value as? HomeUiState.Success ?: return
        val recipe = state.recipes.find { it.id == recipeId } ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(recipe)
        }
    }
}