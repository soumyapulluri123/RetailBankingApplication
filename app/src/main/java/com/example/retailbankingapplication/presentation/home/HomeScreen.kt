package com.example.retailbankingapplication.presentation.home

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.retailbankingapplication.presentation.cards.CardsScreen
import com.example.retailbankingapplication.presentation.home.bottomtabs.BottomNavigationBar
import com.example.retailbankingapplication.presentation.payments.PaymentsScreen
import com.example.retailbankingapplication.presentation.profile.ProfileScreen

@Composable
fun HomeScreen() {
    val tabNavController = rememberNavController()
    val navBackStackEntry by tabNavController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val title by remember(currentRoute) {
        derivedStateOf {
            when (currentRoute) {
                "home" -> "Home"
                "cards" -> "Cards"
                "payments" -> "Payments"
                "profile" -> "Profile"
                else -> "Home"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = title,
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = androidx.compose.ui.graphics.Color.White
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    scrolledContainerColor = MaterialTheme.colorScheme.primary,
                    navigationIconContentColor = MaterialTheme.colorScheme.primary,
                    titleContentColor =  MaterialTheme.colorScheme.primary,
                    actionIconContentColor =  MaterialTheme.colorScheme.primary
                )
            )
        },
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
