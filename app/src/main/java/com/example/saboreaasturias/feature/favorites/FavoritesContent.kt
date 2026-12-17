package com.example.saboreaasturias.feature.favorites

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.saboreaasturias.core.ui.components.LoadingIndicator
import com.example.saboreaasturias.core.ui.components.RecipeGrid
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme

@Composable
fun FavoritesContent(
    uiState: FavoritesUiState,
    onEvent: (FavoritesEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    when (uiState) {
        FavoritesUiState.Loading -> LoadingIndicator(
            message = "Cargando favoritos…",
            modifier = modifier
        )

        FavoritesUiState.Empty -> FavoritesEmpty(modifier = modifier)

        is FavoritesUiState.Success -> RecipeGrid(
            recipes = uiState.recipes,
            onRecipeClick = { recipeId -> onEvent(FavoritesEvent.RecipeClicked(recipeId)) },
            onFavoriteClick = { recipeId -> onEvent(FavoritesEvent.FavoriteClicked(recipeId)) },
            modifier = modifier
        )
    }
}

// 💔 Lo que se ve cuando todavía no hay favoritos
@Composable
private fun FavoritesEmpty(modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(32.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp, Alignment.CenterVertically),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Icon(
            imageVector = Icons.Default.FavoriteBorder,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(64.dp)
        )
        Text(
            text = "Todavía no tienes favoritos",
            style = MaterialTheme.typography.titleMedium,
            textAlign = TextAlign.Center
        )
        Text(
            text = "Pulsa el corazón de una receta para guardarla aquí",
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            textAlign = TextAlign.Center
        )
    }
}

@Preview(showBackground = true, name = "Cargando")
@Composable
fun FavoritesContentLoadingPreview() {
    SaboreaAsturiasTheme {
        FavoritesContent(uiState = FavoritesUiState.Loading, onEvent = {})
    }
}

@Preview(showBackground = true, name = "Sin favoritos")
@Composable
fun FavoritesContentEmptyPreview() {
    SaboreaAsturiasTheme {
        FavoritesContent(uiState = FavoritesUiState.Empty, onEvent = {})
    }
}

@Preview(showBackground = true, name = "Con favoritos")
@Composable
fun FavoritesContentSuccessPreview() {
    SaboreaAsturiasTheme {
        FavoritesContent(uiState = FavoritesUiState.Success(mockFavoriteRecipes), onEvent = {})
    }
}
