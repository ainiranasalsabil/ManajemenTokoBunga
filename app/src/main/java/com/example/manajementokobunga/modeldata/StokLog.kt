package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class StokLog(
    val id_log: Int,
    val id_bunga: Int,
    val jumlah: Int,
    val tipe: String   // "Masuk" / "Keluar"
)
