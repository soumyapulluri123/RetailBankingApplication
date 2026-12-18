package com.example.retailbankingapplication.presentation.login


sealed interface LoginUiState {
    data class Success(val data: String
    ) : LoginUiState
    data class Error(val exception: Throwable) : LoginUiState
    data object Loading : LoginUiState
    data object ScreenLoaded : LoginUiState
}