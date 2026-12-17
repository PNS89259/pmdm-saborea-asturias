package com.example.saboreaasturias.core.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import coil3.request.ImageRequest
import coil3.request.crossfade
import com.example.saboreaasturias.R
import com.example.saboreaasturias.domain.model.Recipe
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme

@Composable
fun RecipeCard(
    recipe: Recipe,
    isFavorite: Boolean,
    onFavoriteClick: () -> Unit,
    onClick:() -> Unit,
    modifier: Modifier = Modifier
){
    Card(
        onClick = onClick,
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp),
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp)
    ) {
        Box{
            var aspectRatio by remember(recipe.imageUrl) { mutableFloatStateOf(1f) }

            AsyncImage(
                model = ImageRequest.Builder(LocalContext.current)
                    .data(recipe.imageUrl)
                    .crossfade(true)
                    .build(),
                contentDescription = recipe.name,
                placeholder = painterResource(R.drawable.ic_placeholder),
                error = painterResource(R.drawable.ic_placeholder),
                contentScale = ContentScale.Crop,
                onSuccess = { success ->
                    val image = success.result.image
                    aspectRatio = image.width.toFloat()/ image.height
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .wrapContentHeight()
            )

            IconButton(
                onClick = onFavoriteClick,
                modifier =  Modifier
                    .align(Alignment.TopEnd)
                    .padding(8.dp)
                    .background(Color.Black.copy(alpha = 0.35f), CircleShape)
            ) {
                Icon(
                    imageVector = if (isFavorite) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                    contentDescription = if (isFavorite) "Quitar de favoritos" else "Añadir a favoritos",
                    tint = if (isFavorite) Color(0xFFE53935) else Color.White
                )
            }
        }

        Text(
            text = recipe.name,
            style = MaterialTheme.typography.titleMedium,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier
                .padding(12.dp)
        )
    }
}

// 🎨 Receta de ejemplo SOLO para las Previews de la tarjeta
private val previewRecipe = Recipe(
    id = 0,
    name = "Merluza a la Asturiana",
    imageUrl = "https://www.themealdb.com/images/media/meals/4yjart1763248459.jpg"
)

@Preview(showBackground = true)
@Composable
fun RecipeCardPreview() {
    SaboreaAsturiasTheme {
        RecipeCard(recipe = previewRecipe, isFavorite = false, onClick = {}, onFavoriteClick = {})
    }
}

@Preview(showBackground = true)
@Composable
fun RecipeCardFavoritePreview() {
    SaboreaAsturiasTheme {
        RecipeCard(recipe = previewRecipe, isFavorite = true, onClick = {}, onFavoriteClick = {})
    }
}
