package dev.carlos.mobile.bakery.view.nav

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LocalOffer
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.RestaurantMenu

object NavConstants {

    val bottomNavItems = listOf(

        BottomNavItem(
            label = "Início",
            icon = Icons.Filled.Home,
            route = Screen.Home.route
        ),

        BottomNavItem(
            label = "Produtos",
            icon = Icons.Filled.RestaurantMenu,
            route = Screen.Products.route
        ),

        BottomNavItem(
            label = "Sobre",
            icon = Icons.Filled.Person,
            route = Screen.About.route
        )
    )
}