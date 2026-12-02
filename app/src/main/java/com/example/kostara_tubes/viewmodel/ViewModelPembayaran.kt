package com.example.kostara_tubes.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.kostara_tubes.data.RetrofitClient
import com.example.kostara_tubes.model.PembayaranModel
import com.example.kostara_tubes.model.PembayaranResponse
import kotlinx.coroutines.launch

class ViewModelPembayaran : ViewModel() {
    var listPembayaran by mutableStateOf<List<PembayaranModel>>(emptyList())
    var isLoading by mutableStateOf(false)
        private set
    var errorMessage by mutableStateOf<String?>(null)
        private set

    // Form State untuk Tambah / Edit
    var id_pembayaran by mutableStateOf("")
    var id_penghuni by mutableStateOf("")
    var nama_penghuni by mutableStateOf("")
    var tanggal_bayar by mutableStateOf("")
    var bulan_bayar by mutableStateOf("")
    var jumlah_bayar by mutableStateOf("")
    var metode_pembayaran by mutableStateOf("")
    var status_pembayaran by mutableStateOf("")

    fun ambilPembayaran() {
        viewModelScope.launch {
            isLoading = true
            try {
                val response: PembayaranResponse = RetrofitClient.instance.tampilPembayaran()
                if (response.success) {
                    listPembayaran = response.data ?: emptyList()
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
            id_penghuni.isBlank() ||
            bulan_bayar.isBlank() ||
            jumlah_bayar.isBlank() ||
            status_pembayaran.isBlank()
        ) {
            errorMessage = "Semua field harus diisi"
        } else {
            errorMessage = null
            onSuccess()
        }
    }

    fun simpanPembayaran(onSuccess: () -> Unit) {
        cekValidasiForm {
            viewModelScope.launch {
                isLoading = true
                errorMessage = null
                try {
                    val response: PembayaranResponse = if (id_pembayaran.isEmpty()) {
                        RetrofitClient.instance.tambahPembayaran(
                            id_penghuni,
                            tanggal_bayar,
                            bulan_bayar,
                            jumlah_bayar,
                            metode_pembayaran,
                            status_pembayaran
                        )
                    } else {
                        RetrofitClient.instance.ubahPembayaran(
                            id_pembayaran,
                            id_penghuni,
                            tanggal_bayar,
                            bulan_bayar,
                            jumlah_bayar,
                            metode_pembayaran,
                            status_pembayaran
                        )
                    }

                    if (response.success) {
                        clearForm()
                        ambilPembayaran()
                        onSuccess()
                    } else {
                        errorMessage = response.message ?: "Gagal Memproses Data Pembayaran"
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

    fun editPembayaran(pm: PembayaranModel) {
        id_pembayaran = pm.id_pembayaran ?: ""
        id_penghuni = pm.id_penghuni ?: ""
        nama_penghuni = pm.nama_penghuni ?: ""
        tanggal_bayar = pm.tanggal_bayar ?: ""
        bulan_bayar = pm.bulan_bayar ?: ""
        jumlah_bayar = pm.jumlah_bayar ?: ""
        metode_pembayaran = pm.metode_pembayaran ?: ""
        status_pembayaran = pm.status_pembayaran ?: ""
        errorMessage = null
    }

    fun bersihPembayaran(id: String) {
        viewModelScope.launch {
            isLoading = true
            try {
                val response: PembayaranResponse = RetrofitClient.instance.hapusPembayaran(id)
                if (response.success) {
                    ambilPembayaran()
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
        id_pembayaran = ""
        id_penghuni = ""
        nama_penghuni = ""
        tanggal_bayar = ""
        bulan_bayar = ""
        jumlah_bayar = ""
        metode_pembayaran = ""
        status_pembayaran = ""
        errorMessage = null
    }
}