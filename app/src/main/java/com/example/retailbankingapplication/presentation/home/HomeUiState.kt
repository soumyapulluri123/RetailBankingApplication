package com.example.retailbankingapplication.presentation.home

import com.example.retailbankingapplication.domain.model.User

sealed interface HomeUiState {
    data class Success(val data:List< User>) : HomeUiState
    data class Error(val exception: Throwable) : HomeUiState
    data object Loading : HomeUiState
}