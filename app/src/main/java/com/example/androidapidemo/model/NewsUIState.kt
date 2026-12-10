package com.example.androidapidemo.model

sealed interface NewsUiState {

    data object Idle : NewsUiState

    data object Loading : NewsUiState

    data class Success(
        val articles: List<Article>
    ) : NewsUiState

    data class Error(
        val message: String
    ) : NewsUiState
}