package com.example.saboreaasturias.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.saboreaasturias.core.ui.components.ErrorMessage
import com.example.saboreaasturias.core.ui.components.LoadingIndicator
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme
import com.example.saboreaasturias.core.ui.components.RecipeGrid

@Composable
fun HomeContent(
    uiState: HomeUiState,
    onEvent: (HomeEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        HomeUiState.Loading -> LoadingIndicator(
            message = "Cargando recetas…",
            modifier = modifier
        )

        is HomeUiState.Success -> RecipeGrid(
            recipes = uiState.recipes,
            onRecipeClick = { recipeId -> onEvent(HomeEvent.RecipeClicked(recipeId)) },
            onFavoriteClick = { recipeId -> onEvent(HomeEvent.FavoriteClicked(recipeId)) },
            modifier = modifier
        )

        is HomeUiState.Error -> ErrorMessage(
            message = uiState.message,
            onRetryClick = { onEvent(HomeEvent.RetryClicked) },
            modifier = modifier
        )
    }
}

@Preview(showBackground = true, name = "Cargando")
@Composable
fun HomeContentLoadingPreview() {
    SaboreaAsturiasTheme {
        HomeContent(uiState = HomeUiState.Loading, onEvent = {})
    }
}

@Preview(showBackground = true, name = "Con recetas")
@Composable
fun HomeContentSuccessPreview() {
    SaboreaAsturiasTheme {
        HomeContent(uiState = HomeUiState.Loading, onEvent = {})
    }
}

@Preview(showBackground = true, name = "Error")
@Composable
fun HomeContentErrorPreview() {
    SaboreaAsturiasTheme {
        HomeContent(uiState = HomeUiState.Loading, onEvent = {})
    }
}