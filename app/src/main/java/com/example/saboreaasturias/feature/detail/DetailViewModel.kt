package com.example.saboreaasturias.feature.detail

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.toRoute
import com.example.saboreaasturias.core.navigation.AppDestination
import com.example.saboreaasturias.domain.model.toRecipe
import com.example.saboreaasturias.domain.usecase.GetRecipeDetailUseCase
import com.example.saboreaasturias.domain.usecase.ToggleFavoriteUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class DetailViewModel @Inject constructor(
    savedStateHandle: SavedStateHandle,
    private val getRecipeDetailUseCase: GetRecipeDetailUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val recipeId: Int = savedStateHandle.toRoute<AppDestination.Detail>().recipeId

    private val _uiState = MutableStateFlow<DetailUiState>(DetailUiState.Loading)
    val uiState: StateFlow<DetailUiState> = _uiState.asStateFlow()

    init {
        loadRecipe()
    }

    fun onEvent(event: DetailEvent) {
        when (event) {
            DetailEvent.RetryClicked -> loadRecipe()
            DetailEvent.FavoriteClicked -> toggleFavorite()
            DetailEvent.BackClicked,
            is DetailEvent.YoutubeClicked -> Unit   // 🖼️ los gestiona DetailScreen
        }
    }

    private fun loadRecipe() {
        viewModelScope.launch {
            _uiState.value = DetailUiState.Loading
            getRecipeDetailUseCase(recipeId)
                .catch { e ->
                    _uiState.value = DetailUiState.Error(e.message ?: "Ha ocurrido un error al cargar la receta")
                }
                .collect { recipe ->
                    _uiState.value = if (recipe != null) {
                        DetailUiState.Success(recipe)
                    } else {
                        DetailUiState.Error("No se ha encontrado la receta")
                    }
                }
        }
    }

    private fun toggleFavorite() {
        val state = _uiState.value as? DetailUiState.Success ?: return
        viewModelScope.launch {
            toggleFavoriteUseCase(state.recipe.toRecipe())
        }
    }
}
