package com.example.productmvpn.ui.theme.home

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.productmvpn.data.AuthRepository
import com.example.productmvpn.navigation.ROUTE_LOGIN

@Composable
fun HomeScreen(navController: NavController) {
    val context = LocalContext.current
    val authRepository = remember { AuthRepository(context) }
    val currentUser = authRepository.getCurrentUser()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(text = "Welcome, ${currentUser?.email ?: "User"}", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            authRepository.logout()
            navController.navigate(ROUTE_LOGIN) {
                popUpTo(ROUTE_LOGIN) { inclusive = true }
            }
        }) {
            Text("Logout")
        }
    }
}
