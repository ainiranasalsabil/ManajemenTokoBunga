package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.LoginResponse
import com.example.manajementokobunga.repositori.AuthRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LoginViewModel(
    private val authRepository: AuthRepository
) : ViewModel() {

    /* ===== STATE ===== */

    private val _loginResult = MutableStateFlow<LoginResponse?>(null)
    val loginResult: StateFlow<LoginResponse?> = _loginResult

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage


    /* ===== ACTION ===== */

    fun login(email: String, password: String) {
        if (email.isBlank() || password.isBlank()) {
            _errorMessage.value = "Email dan password tidak boleh kosong"
            return
        }

        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                val response = authRepository.login(email, password)
                _loginResult.value = response

                if (!response.status) {
                    _errorMessage.value = "Email atau password salah"
                }

            } catch (e: Exception) {
                _errorMessage.value = "Gagal terhubung ke server"
                _loginResult.value = LoginResponse(status = false)
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun clearState() {
        _loginResult.value = null
        _errorMessage.value = null
    }
}
