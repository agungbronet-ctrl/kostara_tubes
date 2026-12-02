
package com.example.kostara_tubes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kostara_tubes.data.RetrofitClient
import kotlinx.coroutines.launch

class ViewModelRegister : ViewModel() {

    var nama by mutableStateOf("")
    var username by mutableStateOf("")
    var email by mutableStateOf("")
    var password by mutableStateOf("")
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var successMessage by mutableStateOf<String?>(null)
        private set

    var isLoading by mutableStateOf(false)
        private set

    fun registerAps(onSuccess: () -> Unit) {
        if (
            nama.isBlank() ||
            username.isBlank() ||
            email.isBlank() ||
            password.isBlank()
        ) {
            errorMessage = "Semua kolom wajib diisi"
            successMessage = null
            return
        }

        if (!android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            errorMessage = "Format email tidak valid"
            successMessage = null
            return
        }
        if (password.length < 8) {
            errorMessage = "Password minimal 8 karakter"
            successMessage = null
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            successMessage = null

            try {
                val response = RetrofitClient.instance.registerUser(nama, username, email, password
                )

                if (response.success) {
                    successMessage = response.message
                    onSuccess()
                } else {
                    errorMessage = response.message
                }

            } catch (e: Exception) {
                errorMessage = "Gagal terhubung ke server: ${e.localizedMessage}"
                e.printStackTrace()
            } finally {
                isLoading = false
            }
        }
    }
}