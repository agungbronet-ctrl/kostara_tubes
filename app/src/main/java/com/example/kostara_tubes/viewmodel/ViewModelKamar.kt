package com.example.kostara_tubes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kostara_tubes.data.RetrofitClient
import com.example.kostara_tubes.model.KamarModel
import kotlinx.coroutines.launch

class ViewModelKamar : ViewModel() {
    var listKamar by mutableStateOf<List<KamarModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    var id_kamar by mutableStateOf("")
    var nomor_kamar by mutableStateOf("")
    var tipe_kamar by mutableStateOf("")
    var harga_per_bulan by mutableStateOf("")
    var fasilitas by mutableStateOf("")
    var status_kamar by mutableStateOf("")

    fun ambilKamar() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.tampilKamar()
                if (response.success) {
                    listKamar = response.data ?: emptyList()
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Error: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun cekValidasiForm(onSuccess: () -> Unit) {
        if (nomor_kamar.isBlank() || tipe_kamar.isBlank() || harga_per_bulan.isBlank() || status_kamar.isBlank()) {
            errorMessage = "Semua field harus diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanKamar(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response = if (id_kamar.isEmpty()) {
                        RetrofitClient.instance.tambahKamar(nomor_kamar, tipe_kamar, harga_per_bulan, fasilitas, status_kamar)
                    } else {
                        RetrofitClient.instance.ubahKamar(id_kamar, nomor_kamar, tipe_kamar, harga_per_bulan, fasilitas, status_kamar)
                    }

                    if (response.success) {
                        clearForm()
                        ambilKamar()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Memproses Data Kamar"
                    }
                } catch (e: Exception) {
                    errorMessage = "Gagal: ${e.localizedMessage}"
                    e.printStackTrace()
                } finally {
                    isLoading = false
                }
            }
        }
    }

    fun editKamar(km: KamarModel) {
        id_kamar = km.id_kamar ?: ""
        nomor_kamar = km.nomor_kamar ?: ""
        tipe_kamar = km.tipe_kamar ?: ""
        harga_per_bulan = km.harga_per_bulan ?: ""
        fasilitas = km.fasilitas ?: ""
        status_kamar = km.status_kamar ?: ""
        errorMessage = null
    }

    fun bersihKamar(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response = RetrofitClient.instance.hapusKamar(id)
                if (response.success) {
                    ambilKamar()
                } else {
                    errorMessage = response.message
                }
            } catch (e: Exception) {
                errorMessage = "Gagal menghapus: ${e.localizedMessage}"
            } finally {
                isLoading = false
            }
        }
    }

    fun clearForm() {
        id_kamar = ""
        nomor_kamar = ""
        tipe_kamar = ""
        harga_per_bulan = ""
        fasilitas = ""
        status_kamar = ""
        errorMessage = null
    }
}