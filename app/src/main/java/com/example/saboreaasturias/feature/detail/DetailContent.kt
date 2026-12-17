package com.example.saboreaasturias.feature.detail

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.saboreaasturias.core.ui.components.ErrorMessage
import com.example.saboreaasturias.core.ui.components.LoadingIndicator
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme
import com.example.saboreaasturias.domain.model.RecipeDetail
import com.example.saboreaasturias.feature.detail.components.DetailHeader
import com.example.saboreaasturias.feature.detail.components.DetailTopBar
import com.example.saboreaasturias.feature.detail.components.IngredientsCard
import com.example.saboreaasturias.feature.detail.components.InstructionsCard
import com.example.saboreaasturias.feature.detail.components.RecipeInfoCard

@Composable
fun DetailContent(
    uiState: DetailUiState,
    onEvent: (DetailEvent) -> Unit,
    modifier: Modifier = Modifier
) {
    Scaffold(
        modifier = modifier,
        topBar = {
            val recipe = (uiState as? DetailUiState.Success)?.recipe
            DetailTopBar(
                title = recipe?.name.orEmpty(),
                isFavorite = recipe?.isFavorite,
                onBackClick = { onEvent(DetailEvent.BackClicked) },
                onFavoriteClick = { onEvent(DetailEvent.FavoriteClicked) }
            )
        }
    ) { innerPadding ->
        val contentPadding = Modifier.padding(innerPadding)

        when (uiState) {
            DetailUiState.Loading -> LoadingIndicator(
                message = "Cargando receta…",
                modifier = contentPadding
            )

            is DetailUiState.Success -> RecipeDetailBody(
                recipe = uiState.recipe,
                onYoutubeClick = { url -> onEvent(DetailEvent.YoutubeClicked(url)) },
                modifier = contentPadding
            )

            is DetailUiState.Error -> ErrorMessage(
                message = uiState.message,
                onRetryClick = { onEvent(DetailEvent.RetryClicked) },
                modifier = contentPadding
            )
        }

    }


}

// 🚧 Aspecto provisional: el diseño definitivo llega en la versión 11
@Composable
private fun RecipeDetailBody(
    recipe: RecipeDetail,
    onYoutubeClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(bottom = 24.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            DetailHeader(
                name = recipe.name,
                imageUrl = recipe.imageUrl,
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(16f / 9f)
            )
        }

        item {
            RecipeInfoCard(
                category = recipe.category,
                area = recipe.area,
                youtubeUrl = recipe.youtubeUrl,
                onYoutubeClick = onYoutubeClick,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }

        item {
            IngredientsCard(
                ingredients = recipe.ingredients,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
        item {
            InstructionsCard(
                instructions = recipe.instructions,
                modifier = Modifier.padding(horizontal = 16.dp)
            )
        }
    }
}

@Preview(showBackground = true, name = "Cargando")
@Composable
fun DetailContentLoadingPreview() {
    SaboreaAsturiasTheme {
        DetailContent(uiState = DetailUiState.Loading, onEvent = {})
    }
}

@Preview(showBackground = true, name = "Con receta")
@Composable
fun DetailContentSuccessPreview() {
    SaboreaAsturiasTheme {
        DetailContent(
            uiState = DetailUiState.Success(mockRecipeDetail),
            onEvent = {}
        )
    }
}

@Preview(showBackground = true, name = "Error")
@Composable
fun DetailContentErrorPreview() {
    SaboreaAsturiasTheme {
        DetailContent(
            uiState = DetailUiState.Error("No se pudo cargar la receta"),
            onEvent = {}
        )
    }
}