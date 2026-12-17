package com.example.saboreaasturias.core.navigation

import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.saboreaasturias.core.ui.theme.SaboreaAsturiasTheme

@Composable
fun AppBottomBar(
    selectedDestination: TopLevelDestination?,
    onDestinationClick: (TopLevelDestination) -> Unit,
    modifier: Modifier = Modifier
) {
    NavigationBar(modifier = modifier) {
        TopLevelDestination.entries.forEach { item ->
            val selected = item == selectedDestination

            NavigationBarItem(
                selected = selected,
                onClick = { onDestinationClick(item) },
                icon = {
                    Icon(
                        imageVector = if (selected) item.selectedIcon else item.unselectedIcon,
                        contentDescription = null
                    )
                },
                label = { Text(item.label) }
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun AppBottomBarPreview() {
    SaboreaAsturiasTheme {
        AppBottomBar(
            selectedDestination = TopLevelDestination.FAVORITES,
            onDestinationClick = {}
        )
    }
}
