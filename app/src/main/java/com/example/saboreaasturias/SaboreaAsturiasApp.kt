package com.example.saboreaasturias

import androidx.compose.foundation.layout.consumeWindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.saboreaasturias.core.navigation.AppBottomBar
import com.example.saboreaasturias.core.navigation.AppNavigation
import com.example.saboreaasturias.core.navigation.TopLevelDestination
import com.example.saboreaasturias.core.navigation.toTopLevelDestination

@Composable
fun SaboreaAsturiasApp() {
    val navController = rememberNavController()

    // 📍 La pantalla que se está viendo ahora (cambia al navegar)
    val backStackEntry by navController.currentBackStackEntryAsState()

    // 🧭 Su pestaña (null si no es una pestaña, como el detalle)
    val currentTopLevelDestination = backStackEntry?.destination.toTopLevelDestination()

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            // 👀 La barra solo se ve en las pantallas de las pestañas
            if (currentTopLevelDestination != null) {
                AppBottomBar(
                    selectedDestination = currentTopLevelDestination,
                    onDestinationClick = { item -> navController.navigateToTopLevelDestination(item) }
                )
            }
        }
    ) { innerPadding ->
        AppNavigation(
            navController = navController,
            modifier = Modifier
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)
        )
    }
}

// 🧭 Ir a una pestaña sin llenar la pila
private fun NavHostController.navigateToTopLevelDestination(item: TopLevelDestination) {
    navigate(item.destination) {
        popUpTo(graph.findStartDestination().id) {
            saveState = true
        }
        launchSingleTop = true
        restoreState = true
    }
}
