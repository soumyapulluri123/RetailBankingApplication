package com.example.retailbankingapplication.presentation.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbankingapplication.domain.usecase.GetAccountsUseCase
import com.example.retailbankingapplication.domain.usecase.GetUsersUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.async
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val getUsersUseCase: GetUsersUseCase,
    private val getAccountsUseCase: GetAccountsUseCase
) : ViewModel() {
    private val _homeUiState = MutableStateFlow<HomeUiState>(HomeUiState.Loading)
    val homeUiState: StateFlow<HomeUiState> = _homeUiState.asStateFlow()

    init {
        loadData()
    }

    fun loadData() {
        viewModelScope.launch {
            _homeUiState.update { HomeUiState.Loading }

            val getUsers = async { getUsersUseCase() }
            val getAccounts = async { getAccountsUseCase() }

            val userResult = getUsers.await()
            val accountsResult = getAccounts.await()

            if (userResult.isSuccess && accountsResult.isNotEmpty()) {
                _homeUiState.update {
                    HomeUiState.Success(userResult.getOrNull() ?: emptyList(), accountsResult)
                }
            } else {
                _homeUiState.update {
                    HomeUiState.Error(
                        userResult.exceptionOrNull() ?: Exception("Failed to load data")
                    )
                }
            }
        }
    }
}