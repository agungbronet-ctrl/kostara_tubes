package com.example.kostara_tubes.model

data class PembayaranModel(
    val id_pembayaran: String? = "",
    val id_penghuni: String? = "",
    val nama_penghuni: String? = "",
    val tanggal_bayar: String? = "",
    val bulan_bayar: String? = "",
    val jumlah_bayar: String? = "",
    val metode_pembayaran: String? = "",
    val status_pembayaran: String? = ""
)

data class PembayaranResponse(
    val success: Boolean,
    val message: String,
    val data: List<PembayaranModel>? = null
)