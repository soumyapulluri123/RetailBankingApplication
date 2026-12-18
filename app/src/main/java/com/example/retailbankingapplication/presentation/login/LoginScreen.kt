package com.example.retailbankingapplication.presentation.login

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController

@Composable
fun LoginScreen(loginViewModel: LoginViewModel = hiltViewModel(), navController: NavController) {
    val uiState by loginViewModel.loginUiState.collectAsStateWithLifecycle()
    var userName by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Black),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        when (uiState) {
            LoginUiState.Loading -> {
                item {
                    CircularProgressIndicator()

                }
            }

            LoginUiState.ScreenLoaded -> {
                item {
                    Text(text = "Login Screen", fontSize = 24.sp)
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        userName,
                        { userName = it },
                        label = { Text("Username") })
                    Spacer(Modifier.height(16.dp))

                    OutlinedTextField(
                        password,
                        { password = it },
                        label = { Text("Password") })
                    Spacer(Modifier.height(16.dp))

                    Button(onClick = { loginViewModel.login(userName, password) }) {
                        Text("Login")
                    }
                }

            }

            is LoginUiState.Success -> {
                item {
                    LaunchedEffect(Unit) {

                        navController.navigate("home") {
                            popUpTo("login") { inclusive = true }
                        }
                    }
                }
            }

            is LoginUiState.Error -> {
                item {
                    Text(text = "Error: ${(uiState as LoginUiState.Error).exception.message}")
                    Button(onClick = { loginViewModel.login(userName, password) }) {
                        Text("Retry")
                    }
                }
            }
        }
    }
}

