package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

@Serializable
data class LoginResponse(
    val status: Boolean,
    val id_admin: Int? = null,
    val nama_lengkap: String? = null
)
