package com.example.manajementokobunga.repositori

import com.example.manajementokobunga.apiservice.ServiceApiFlorist
import com.example.manajementokobunga.modeldata.LoginRequest
import com.example.manajementokobunga.modeldata.LoginResponse

class AuthRepository(
    private val api: ServiceApiFlorist
) {

    suspend fun login(
        email: String,
        password: String
    ): LoginResponse {
        return api.loginAdmin(
            LoginRequest(
                email = email,
                password = password
            )
        )
    }
}
