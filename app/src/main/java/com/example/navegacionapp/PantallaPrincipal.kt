package com.example.navegacionapp.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController

@Composable
fun PantallaPrincipal(navController: NavHostController) {
    Column(
        modifier = Modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(text = "PANTALLA PRINCIPAL", Modifier.padding(16.dp))
        Spacer(modifier = Modifier.height(20.dp))
        Button(
            onClick = {
                navController.navigate("detail")
            }
        ) {
            Text("IR A DETALLES")
        }
    }
}