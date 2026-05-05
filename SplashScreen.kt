package com.example.studyplanner.ui

import androidx.compose.runtime.*
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import kotlinx.coroutines.delay
import androidx.compose.ui.graphics.Color
import androidx.compose.foundation.background

@Composable
fun SplashScreen(navController: NavController) {

    LaunchedEffect(true) {
        delay(5000)
        navController.navigate("home")
    }

    Box(
        contentAlignment = Alignment.Center,
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
    ) {
        Text(
            text = "Study Planner",
            color = MaterialTheme.colorScheme.onBackground
        )
    }
}