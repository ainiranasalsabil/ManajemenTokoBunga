package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class Admin(
    val id_admin: Int,
    val nama_lengkap: String,
    val email: String,
    val password: String
)
