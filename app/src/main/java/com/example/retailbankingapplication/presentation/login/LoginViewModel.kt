package com.example.retailbankingapplication.presentation.login

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retailbankingapplication.domain.usecase.LoginUseCase
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class LoginViewModel @Inject constructor(
    private val loginUseCase: LoginUseCase
) : ViewModel() {
    private val _loginUiState = MutableStateFlow<LoginUiState>(LoginUiState.ScreenLoaded)
    val loginUiState: StateFlow<LoginUiState> = _loginUiState.asStateFlow()

    fun login(username: String, password: String) {
        viewModelScope.launch {
            _loginUiState.update { LoginUiState.Loading }
            loginUseCase(username, password)
                .onSuccess { user -> _loginUiState.update { LoginUiState.Success(user) } }
                .onFailure { error ->
                    _loginUiState.update { LoginUiState.Error(error) }
                }
        }
    }
}