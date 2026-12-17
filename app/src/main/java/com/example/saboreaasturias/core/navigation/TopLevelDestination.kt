package com.example.saboreaasturias.core.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.outlined.Home
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavDestination
import androidx.navigation.NavDestination.Companion.hasRoute

enum class TopLevelDestination(
    val destination: AppDestination,
    val label: String,
    val selectedIcon: ImageVector,
    val unselectedIcon: ImageVector
) {
    HOME(
        destination = AppDestination.Home,
        label = "Inicio",
        selectedIcon = Icons.Filled.Home,
        unselectedIcon = Icons.Outlined.Home
    ),
    FAVORITES(
        destination = AppDestination.Favorites,
        label = "Favoritos",
        selectedIcon = Icons.Filled.Favorite,
        unselectedIcon = Icons.Outlined.FavoriteBorder
    )
}

// 🧭 Esta función responde a la pregunta: "¿esta pantalla es una pestaña? Y si lo es, ¿cuál?"
// Lo que hace es: recorre las pestañas y devuelve la primera cuya ruta coincide con la de la pantalla
// que se está viendo; si no coincide ninguna, null (como en el caso del detalle que es una ruta, pero NO una pestaña).
fun NavDestination?.toTopLevelDestination(): TopLevelDestination? =
    TopLevelDestination.entries.find { item ->
        this?.hasRoute(item.destination::class) == true
    }
