package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class RiwayatAdmin(
    val id_riwayat: Int,
    val id_admin: Int,
    val aktivitas: String,
    val waktu: String
)
