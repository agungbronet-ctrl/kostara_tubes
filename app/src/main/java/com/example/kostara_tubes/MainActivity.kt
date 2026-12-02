package com.example.kostara_tubes

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.kostara_tubes.ui.theme.Kostara_TubesTheme
import com.example.kostara_tubes.view.ComDataKamar
import com.example.kostara_tubes.view.ComDataPembayaran
import com.example.kostara_tubes.view.ComDataPenghuni
import com.example.kostara_tubes.view.ComFormLogin
import com.example.kostara_tubes.view.ComFormRegister
import com.example.kostara_tubes.view.ComHalamanMenu
import com.example.kostara_tubes.view.ComHalamanUtama
import com.example.kostara_tubes.viewmodel.ViewModelKamar
import com.example.kostara_tubes.viewmodel.ViewModelLogin
import com.example.kostara_tubes.viewmodel.ViewModelPembayaran
import com.example.kostara_tubes.viewmodel.ViewModelPenghuni
import com.example.kostara_tubes.viewmodel.ViewModelRegister

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Kostara_TubesTheme {
                KostaraNavController()
            }
        }
    }
}

@Composable
fun KostaraNavController() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = "Login"
    ) {
        composable(route = "Login") {
            val viewModel: ViewModelLogin = viewModel()

            ComFormLogin(
                viewModel = viewModel,
                onLoginSuccess = {
                    val username = viewModel.uname

                    navController.navigate("HalamanUtama/$username") {
                        popUpTo("Login") {
                            inclusive = true
                        }
                    }
                },
                onRegisterClick = {
                    navController.navigate("Register")
                }
            )
        }
        composable(route = "Register") {
            val viewModel: ViewModelRegister = viewModel()

            ComFormRegister(
                viewModel = viewModel,
                onRegisterSuccess = {
                    navController.popBackStack()
                },
                onLoginClick = {
                    navController.popBackStack()
                }
            )
        }

        composable(route = "HalamanUtama/{username}") { backStackEntry ->
            val username =
                backStackEntry.arguments?.getString("username") ?: ""

            ComHalamanUtama(
                username = username,
                navController = navController
            )
        }

        // Halaman Menu
        composable(route = "HalamanMenu") {
            ComHalamanMenu(
                navController = navController
            )
        }

        // Halaman Data Kamar
        composable(route = "data_kamar") {
            val viewModel: ViewModelKamar = viewModel()

            ComDataKamar(
                viewModel = viewModel,
                navController = navController
            )
        }

        // Halaman Data Penghuni
        composable(route = "data_penghuni") {
            val viewModel: ViewModelPenghuni = viewModel()

            ComDataPenghuni(
                viewModel = viewModel,
                navController = navController
            )
        }

        // Halaman Data Pembayaran
        composable(route = "data_pembayaran") {
            val viewModel: ViewModelPembayaran = viewModel()

            ComDataPembayaran(
                viewModel = viewModel,
                navController = navController
            )
        }
    }
}