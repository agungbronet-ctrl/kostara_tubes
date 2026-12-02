package com.example.kostara_tubes.model

data class KamarModel(
    val id_kamar: String? = "",
    val nomor_kamar: String? = "",
    val tipe_kamar: String? = "",
    val harga_per_bulan: String? = "",
    val fasilitas: String? = "",
    val status_kamar: String? = ""
)

data class KamarResponse(
    val success: Boolean,
    val message: String,
    val data: List<KamarModel>? = null
)