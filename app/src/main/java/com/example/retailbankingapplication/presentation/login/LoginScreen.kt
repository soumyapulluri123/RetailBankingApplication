package com.example.retailbankingapplication.presentation.login

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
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
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavController
import com.example.retailbankingapplication.R

@Composable
fun LoginScreen(loginViewModel: LoginViewModel = hiltViewModel(), navController: NavController) {
    val uiState by loginViewModel.loginUiState.collectAsStateWithLifecycle()
    var userName by rememberSaveable { mutableStateOf("") }
    var password by rememberSaveable { mutableStateOf("") }

    val focusManager = LocalFocusManager.current

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .imePadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        item {
            Image(
                painter = painterResource(id = R.drawable.ic_splash_logo),
                contentDescription = "Retail Bank Logo",
                modifier = Modifier
                    .size(width = 240.dp, height = 120.dp) // Proportional sizing for text-only logo
                    .padding(bottom = 16.dp)
            )
        }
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
                        label = { Text("Username") },
                        singleLine = true,
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                focusManager.moveFocus(FocusDirection.Down)
                            }
                        )
                    )
                    Spacer(
                        Modifier.height(16.dp)
                    )

                    OutlinedTextField(
                        password,
                        { password = it },
                        label = { Text("Password") },
                        singleLine = true,
                        maxLines = 1,
                        keyboardOptions = KeyboardOptions(
                            keyboardType = KeyboardType.Email,
                            imeAction = ImeAction.Next
                        ),
                        keyboardActions = KeyboardActions(
                            onNext = {
                                focusManager.moveFocus(FocusDirection.Down)
                            }
                        )
                    )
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

                    }
                }
            }
        }
    }
}

