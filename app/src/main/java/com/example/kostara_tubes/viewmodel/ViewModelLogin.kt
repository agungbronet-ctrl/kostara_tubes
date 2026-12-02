package com.example.kostara_tubes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kostara_tubes.data.RetrofitClient
import kotlinx.coroutines.launch

class ViewModelLogin : ViewModel() {
    var uname by mutableStateOf("")
    var pword by mutableStateOf("")

    var errorMessage by mutableStateOf<String?>(null)
        private set
    var isLoading by mutableStateOf(false)
        private set


    fun loginAps(onSuccess: () -> Unit) {
        if (uname.isBlank() || pword.isBlank()) {
            errorMessage = "Username dan Password tidak boleh kosong"
            return
        }

        viewModelScope.launch {
            isLoading = true
            errorMessage = null

            try {
                val response = RetrofitClient.instance.loginUser(uname, pword)
                if (response.success) {
                    onSuccess()
                } else {
                    errorMessage = response.message
                }
            }catch (e : Exception){
                errorMessage = "Gagal terhubung ke server : ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }
}