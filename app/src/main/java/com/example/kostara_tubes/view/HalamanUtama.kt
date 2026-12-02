package com.example.kostara_tubes.view

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController

@Composable
fun ComHalamanUtama(
    username: String,
    navController: NavController
) {
    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F4ED))
            .padding(24.dp),
        contentAlignment = Alignment.Center
    ) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Text(
                text = "KOSTARA",
                fontSize = 32.sp,
                color = Color(0xFF24364B)
            )

            Text(
                text = "Selamat Datang, $username!",
                fontSize = 22.sp,
                color = Color(0xFF24364B)
            )

            Text(
                text = "Kelola kos menjadi lebih mudah dan teratur bersama KOSTARA.",
                fontSize = 14.sp,
                color = Color.DarkGray
            )

            Button(onClick = {
                    navController.navigate("HalamanMenu")
                },
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFF24364B)
                )
            ) {
                Text(text = "Next",
                    color = Color(0xFFD5AD69)
                )
            }
        }
    }
}
