package com.example.remedialucp2.view.uicontroler

import androidx.compose.runtime.Composable
import androidx.navigation.NavController

@Composable
fun PetaNavigasi(navController: NavController) {
    fun navigateTo(route: String) {
        navController.navigate(route)
    }
}