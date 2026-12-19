package com.example.retailbankingapplication.presentation.home.bottomtabs

import androidx.annotation.DrawableRes
import com.example.retailbankingapplication.R

sealed class BottomTabNavigationItem(
    val route: String,
    val label: String,
    @DrawableRes val selectedIcon: Int,
    @DrawableRes val unselectedIcon: Int
) {
    object Home : BottomTabNavigationItem(
        route = "home",
        label = "Home",
        selectedIcon = R.drawable.home_filled,
        unselectedIcon = R.drawable.home_outlined)
    object Cards : BottomTabNavigationItem(
        route = "cards",
       label =  "Cards",
        selectedIcon = R.drawable.card_filled,
      unselectedIcon =  R.drawable.card_outlined,
    )

    object Payments : BottomTabNavigationItem(
        route = "payments",
        label = "Payments",
        selectedIcon = R.drawable.payments_filled,
        unselectedIcon = R.drawable.payments_outlined,
    )

    object Profile :
        BottomTabNavigationItem(
            route = "profile",
            label = "Profile",
            selectedIcon = R.drawable.person_filled,
           unselectedIcon = R.drawable.person_outlined,)

    companion object {
        val bottomNavigationItems = listOf(
            Home,
            Cards,
            Payments,
            Profile
        )
    }
}