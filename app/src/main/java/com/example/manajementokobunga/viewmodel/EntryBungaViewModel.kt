package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.DetailBunga
import com.example.manajementokobunga.modeldata.UiStateBunga
import com.example.manajementokobunga.modeldata.toBunga
import com.example.manajementokobunga.repositori.BungaRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EntryBungaViewModel(
    private val bungaRepository: BungaRepository
) : ViewModel() {

    /* ===================== STATE ===================== */

    private val _uiStateBunga = MutableStateFlow(UiStateBunga())
    val uiStateBunga: StateFlow<UiStateBunga> = _uiStateBunga

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    private val _isSuccess = MutableStateFlow(false)
    val isSuccess: StateFlow<Boolean> = _isSuccess

    /* ===================== UPDATE FORM ===================== */

    fun updateUiState(detailBunga: DetailBunga) {
        _uiStateBunga.value = UiStateBunga(
            detailBunga = detailBunga,
            isEntryValid = validasi(detailBunga)
        )
    }

    private fun validasi(detail: DetailBunga): Boolean {
        return detail.nama_bunga.isNotBlank() &&
                detail.kategori.isNotBlank() &&
                detail.harga.isNotBlank() &&
                detail.stok.isNotBlank()
    }

    /* ===================== SIMPAN DATA ===================== */

    fun simpanBunga() {
        val currentState = _uiStateBunga.value

        if (!currentState.isEntryValid) {
            _errorMessage.value = "Data belum lengkap"
            return
        }

        viewModelScope.launch {
            try {
                _isLoading.value = true
                _errorMessage.value = null

                // ⚠️ ID TIDAK DIISI (AUTO INCREMENT)
                bungaRepository.addBunga(
                    currentState.detailBunga.toBunga()
                )

                _isSuccess.value = true

            } catch (e: Exception) {
                _errorMessage.value = e.message ?: "Gagal menambahkan bunga"
            } finally {
                _isLoading.value = false
            }
        }
    }

    fun resetStatus() {
        _isSuccess.value = false
        _errorMessage.value = null
    }
}
