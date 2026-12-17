package com.example.saboreaasturias.feature.detail

sealed interface DetailEvent {
    data object BackClicked : DetailEvent
    data object RetryClicked : DetailEvent
    data class YoutubeClicked(val url: String) : DetailEvent
    data object FavoriteClicked : DetailEvent
}