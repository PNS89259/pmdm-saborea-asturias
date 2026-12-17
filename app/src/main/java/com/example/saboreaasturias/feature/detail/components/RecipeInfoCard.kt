package com.example.saboreaasturias.feature.detail.components

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.saboreaasturias.R
import com.example.saboreaasturias.core.ui.components.IconTextChip

@Composable
fun RecipeInfoCard(
    category: String,
    area: String,
    youtubeUrl: String?,
    onYoutubeClick: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    OutlinedCard(
        modifier = modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp)
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Información",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )

            FlowRow(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                if (category.isNotBlank()) {
                    IconTextChip(
                        text = category,
                        icon = painterResource(R.drawable.ic_restaurant)
                    )
                }
                if (area.isNotBlank()) {
                    IconTextChip(
                        text = area,
                        icon = painterResource(R.drawable.ic_public)
                    )
                }
                if (youtubeUrl != null) {
                    IconTextChip(
                        text = "Ver en YouTube",
                        icon = painterResource(R.drawable.ic_play_arrow),
                        onClick = { onYoutubeClick(youtubeUrl) }      // 👆 este sí se puede pulsar
                    )
                }
            }
        }
    }
}