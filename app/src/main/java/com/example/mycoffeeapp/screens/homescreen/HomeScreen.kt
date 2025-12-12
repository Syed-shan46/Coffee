package com.example.mycoffeeapp.screens.homescreen

import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.example.mycoffeeapp.ui_components.MyBottomNavbar

@Preview
@Composable
 fun HomeScreen () {
    Scaffold(
        bottomBar = { MyBottomNavbar() }
    ) {  }
}