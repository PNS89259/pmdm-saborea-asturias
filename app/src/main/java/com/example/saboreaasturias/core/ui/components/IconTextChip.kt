package com.example.saboreaasturias.core.ui.components

import android.R
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme

@Composable
fun IconTextChip(
    modifier: Modifier = Modifier,
    icon: Painter,
    text: String,
    onClick: (() -> Unit)? = null,
    containerColor: Color = MaterialTheme.colorScheme.surfaceVariant,
    iconColor: Color = MaterialTheme.colorScheme.primary,
    textColor: Color = MaterialTheme.colorScheme.onSurfaceVariant
) {
    val shape = RoundedCornerShape(50)

    if (onClick != null) {
        // Clicables
        Surface(
            onClick = onClick,
            shape = shape,
            color = containerColor,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary.copy(alpha = 0.35f)),
            modifier = modifier
        ) {
            ChipContent(
                icon = icon,
                iconColor = iconColor,
                text = text,
                textColor = textColor
            )
        }

    } else {
        // NO clicables
        Surface(
            shape = shape,
            color = containerColor,
            modifier = modifier
        ) {
            ChipContent(
                icon = icon,
                iconColor = iconColor,
                text = text,
                textColor = textColor
            )
        }
    }
}

@Composable
private fun ChipContent(
    text: String,
    textColor: Color,
    icon: Painter,
    iconColor: Color
) {
    Row(
        modifier = Modifier
            .padding(horizontal = 14.dp, vertical = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Icon(
            painter = icon,
            contentDescription = null,
            tint = iconColor,
            modifier = Modifier.size(18.dp)
        )
        Text(
            text = text,
            color = textColor,
            style = MaterialTheme.typography.labelLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun ChipContentPreview(){
    ChipContent(
        text = "pruebaChipContent",
        textColor = Color.Blue,
        icon = painterResource(R.drawable.ic_media_play),
        iconColor = Color.Black
    )
}

@Preview(showBackground = true, name = "Chip clicable")
@Composable
private fun IconTextChipClickablePreview() {
    SaboreaAsturiasTheme {
        IconTextChip(
            icon = painterResource(com.example.saboreaasturias.R.drawable.ic_restaurant),
            text = "Ta rico",
            onClick = {}
        )
    }
}

@Preview(showBackground = true, name = "Chip NO clicable")
@Composable
private fun IconTextChipNOClickablePreview() {
    SaboreaAsturiasTheme {
        IconTextChip(
            icon = painterResource(com.example.saboreaasturias.R.drawable.ic_public),
            text = "Público"
        )
    }
}