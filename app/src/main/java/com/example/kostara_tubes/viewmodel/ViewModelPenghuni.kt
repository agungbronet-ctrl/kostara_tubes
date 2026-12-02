package com.example.kostara_tubes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kostara_tubes.data.RetrofitClient
import com.example.kostara_tubes.model.PenghuniModel
import com.example.kostara_tubes.model.PenghuniResponse
import kotlinx.coroutines.launch

class ViewModelPenghuni : ViewModel() {
    var listPenghuni by mutableStateOf<List<PenghuniModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    // Form State untuk Tambah / Edit
    var id_penghuni by mutableStateOf("")
    var id_kamar by mutableStateOf("")
    var nomor_kamar by mutableStateOf("")
    var nama_penghuni by mutableStateOf("")
    var no_hp by mutableStateOf("")
    var email by mutableStateOf("")
    var alamat_asal by mutableStateOf("")
    var tanggal_masuk by mutableStateOf("")
    var status_penghuni by mutableStateOf("")

    fun ambilPenghuni() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response: PenghuniResponse = RetrofitClient.instance.tampilPenghuni()
                if (response.success) {
                    listPenghuni = response.data ?: emptyList()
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
        if (
            nama_penghuni.isBlank() ||
            no_hp.isBlank() ||
            tanggal_masuk.isBlank() ||
            status_penghuni.isBlank()
        ) {
            errorMessage = "Semua field harus diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanPenghuni(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response: PenghuniResponse = if (id_penghuni.isEmpty()) {
                        RetrofitClient.instance.tambahPenghuni(
                            id_kamar,
                            nama_penghuni,
                            no_hp,
                            email,
                            alamat_asal,
                            tanggal_masuk,
                            status_penghuni
                        )
                    } else {
                        RetrofitClient.instance.ubahPenghuni(
                            id_penghuni,
                            id_kamar,
                            nama_penghuni,
                            no_hp,
                            email,
                            alamat_asal,
                            tanggal_masuk,
                            status_penghuni
                        )
                    }

                    if (response.success) {
                        clearForm()
                        ambilPenghuni()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Memproses Data Penghuni"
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

    fun editPenghuni(pm: PenghuniModel) {
        id_penghuni = pm.id_penghuni ?: ""
        id_kamar = pm.id_kamar ?: ""
        nomor_kamar = pm.nomor_kamar ?: ""
        nama_penghuni = pm.nama_penghuni ?: ""
        no_hp = pm.no_hp ?: ""
        email = pm.email ?: ""
        alamat_asal = pm.alamat_asal ?: ""
        tanggal_masuk = pm.tanggal_masuk ?: ""
        status_penghuni = pm.status_penghuni ?: ""
        errorMessage = null
    }

    fun bersihPenghuni(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response: PenghuniResponse = RetrofitClient.instance.hapusPenghuni(id)
                if (response.success) {
                    ambilPenghuni()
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
        id_penghuni = ""
        id_kamar = ""
        nomor_kamar = ""
        nama_penghuni = ""
        no_hp = ""
        email = ""
        alamat_asal = ""
        tanggal_masuk = ""
        status_penghuni = ""
        errorMessage = null
    }
}