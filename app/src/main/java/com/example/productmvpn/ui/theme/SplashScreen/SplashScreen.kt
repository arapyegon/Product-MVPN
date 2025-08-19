package com.example.productmvpn.ui.theme.SplashScreen

import com.example.productmvpn.data.AuthRepository

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import androidx.navigation.NavHostController
import kotlinx.coroutines.delay
import androidx.compose.ui.platform.LocalContext

@Composable
fun SplashScreen(navController: NavHostController) {
    val context = LocalContext.current
    val authRepository = AuthRepository(navController, context)

    LaunchedEffect(true) {
        delay(1500)
        authRepository.checkSession()
    }

    Box(
        modifier = Modifier.fillMaxSize().background(Color.White),
        contentAlignment = Alignment.Center
    ) {
        Text("My App", fontSize = 28.sp, color = Color.Blue)
    }
}
