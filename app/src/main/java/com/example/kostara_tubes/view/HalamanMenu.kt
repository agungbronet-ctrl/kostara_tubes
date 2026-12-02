package com.example.kostara_tubes.view

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.navigation.NavController
import com.example.kostara_tubes.R
import com.example.kostara_tubes.model.MenuKostara

@Composable
fun ComHalamanMenu(navController: NavController) {
    val daftarMenu = listOf(
        MenuKostara(
            gambar = R.drawable.kamar,
            judul = "Data Kamar",
            onClick = { navController.navigate("data_kamar") }
        ),
        MenuKostara(
            gambar = R.drawable.penghuni,
            judul = "Data Penghuni",
            onClick = { navController.navigate("data_penghuni") }
        ),
        MenuKostara(
            gambar = R.drawable.pembayaran,
            judul = "Data Pembayaran",
            onClick = { navController.navigate("data_pembayaran") }
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF7F4ED))
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "KOSTARA",
            fontSize = 28.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF24364B)
        )

        Text(
            text = "MENU UTAMA",
            fontSize = 14.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFFD5AD69)
        )

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = "Pilih Menu",
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = Color(0xFF24364B)
        )

        Text(
            text = "Silakan pilih fitur yang ingin dikelola",
            fontSize = 13.sp,
            color = Color.DarkGray
        )

        Spacer(modifier = Modifier.height(24.dp))

        Row(
            modifier = Modifier.horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            daftarMenu.forEach { menu ->
                ItemMenuKostara(menu = menu)
            }
        }

        Spacer(modifier = Modifier.weight(1f))

        Button(
            onClick = { navController.popBackStack() },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xFF24364B)
            )
        ) {
            Text(
                text = "Kembali",
                color = Color(0xFFD5AD69)
            )
        }
    }
}

@Composable
fun ItemMenuKostara(menu: MenuKostara) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Card(
            onClick = menu.onClick,
            elevation = CardDefaults.cardElevation(
                defaultElevation = 4.dp
            ),
            shape = RoundedCornerShape(12.dp),
            colors = CardDefaults.cardColors(
                containerColor = Color.White
            )
        ) {
            Image(
                painter = painterResource(id = menu.gambar),
                contentDescription = menu.judul,
                modifier = Modifier
                    .size(90.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }

        Spacer(modifier = Modifier.height(8.dp))

        Text(
            text = menu.judul,
            fontWeight = FontWeight.Medium,
            color = Color(0xFF24364B),
            fontSize = 14.sp
        )
    }
}