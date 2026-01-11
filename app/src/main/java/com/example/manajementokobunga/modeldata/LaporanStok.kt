package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class LaporanStok(
    val total_masuk: Int,
    val total_keluar: Int
)
