package com.example.retailbankingapplication.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.retailbankingapplication.presentation.home.HomeScreen
import com.example.retailbankingapplication.presentation.login.LoginScreen


@Composable
fun AppNavGraph(
    navController: NavHostController = rememberNavController(),
) {

    NavHost(navController = navController, startDestination = "login") {
        composable(route = "login") {
            LoginScreen(
                loginViewModel = hiltViewModel(),
                navController = navController
            )

        }
        composable(route = "home") {
            HomeScreen()
        }

    }

}

