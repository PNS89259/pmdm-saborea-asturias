package com.example.saboreaasturias.feature.detail

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalUriHandler
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun DetailScreen(
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier,
    viewModel: DetailViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val uriHandler = LocalUriHandler.current

    DetailContent(
        uiState = uiState,
        onEvent = { event ->
            when (event) {
                DetailEvent.BackClicked -> onBackClick()                        // 🧭 navegación
                is DetailEvent.YoutubeClicked -> uriHandler.openUri(event.url)  // 🔗 abrir el enlace
                else -> viewModel.onEvent(event)                                // 🧠 estado
            }
        },
        modifier = modifier
    )
}