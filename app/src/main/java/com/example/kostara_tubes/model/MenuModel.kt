package com.example.kostara_tubes.model

data class MenuKostara(
    val gambar: Int,
    val judul: String,
    val onClick: () -> Unit
)