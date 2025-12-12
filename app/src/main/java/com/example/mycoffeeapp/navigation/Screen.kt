package com.example.mycoffeeapp.navigation


sealed class Screen(val route: String){
    object WelcomeScreen: Screen("welcome")
    object LoginScreen: Screen("home")
}