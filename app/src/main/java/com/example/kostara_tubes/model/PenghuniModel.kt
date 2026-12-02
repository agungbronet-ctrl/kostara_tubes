package com.example.kostara_tubes.model

data class PenghuniModel(
    val id_penghuni: String? = "",
    val id_kamar: String? = "",
    val nomor_kamar: String? = "",
    val nama_penghuni: String? = "",
    val no_hp: String? = "",
    val email: String? = "",
    val alamat_asal: String? = "",
    val tanggal_masuk: String? = "",
    val status_penghuni: String? = ""
)

data class PenghuniResponse(
    val success: Boolean,
    val message: String,
    val data: List<PenghuniModel>? = null
)