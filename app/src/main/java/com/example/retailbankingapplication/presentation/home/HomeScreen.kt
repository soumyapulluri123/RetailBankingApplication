package com.example.retailbankingapplication.presentation.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.retailbankingapplication.domain.model.User
import com.example.retailbankingapplication.presentation.cards.CardsScreen
import com.example.retailbankingapplication.presentation.payments.PaymentsScreen
import com.example.retailbankingapplication.presentation.profile.ProfileScreen

@Composable
fun HomeScreen() {
    val tabNavController = rememberNavController()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomNavigationBar(navController = tabNavController)
        }
    ) { innerPadding ->

        NavHost(
            navController = tabNavController,
            startDestination = "home",
            modifier = Modifier.padding(innerPadding)
        ) {
            composable(route = "home") {
                HomeContent()
            }

            composable(route = "cards") {
                CardsScreen()
            }

            composable(route = "payments") {
                PaymentsScreen()
            }
            composable(route = "profile") {
                ProfileScreen()
            }
        }

    }

}

@Composable
fun HomeContent(viewModel: HomeViewModel = hiltViewModel()) {
    var user: User?

    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top

    ) {
        val homeUiState by viewModel.homeUiState.collectAsStateWithLifecycle()
        Text(text = "Home Screen", modifier = Modifier.clearAndSetSemantics {
            contentDescription = "Home Screen"

        })
        when (homeUiState) {
            HomeUiState.Loading -> {
                CircularProgressIndicator()
            }

            is HomeUiState.Success -> {
                if ((homeUiState as HomeUiState.Success).data.size > 1) {
                    user = (homeUiState as HomeUiState.Success).data[0]
                    Text(text = "Name : ${user.name}")
                    Text(text = "User Name : ${user.username}")
                    Text(text = "Email : ${user.email}")
                    Text(text = "Phone : ${user.phone}")

                }

            }

            is HomeUiState.Error -> {
                Text(text = "Error: ${(homeUiState as HomeUiState.Error).exception.message}")
            }
        }


    }

}