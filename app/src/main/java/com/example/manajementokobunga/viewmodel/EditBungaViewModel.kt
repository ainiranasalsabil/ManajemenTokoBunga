package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.DetailBunga
import com.example.manajementokobunga.modeldata.UiStateBunga
import com.example.manajementokobunga.modeldata.toBunga
import com.example.manajementokobunga.modeldata.toUiStateBunga
import com.example.manajementokobunga.repositori.BungaRepository
import com.example.manajementokobunga.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class EditBungaViewModel(
    savedStateHandle: SavedStateHandle,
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

    /* ===================== ID BUNGA ===================== */

    private val idBunga: Int =
        checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    /* ===================== LOAD DATA ===================== */

    init {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _uiStateBunga.value = bungaRepository
                    .getBungaById(idBunga)
                    .toUiStateBunga(isEntryValid = true)
            } catch (e: Exception) {
                _errorMessage.value = "Gagal memuat data bunga"
            } finally {
                _isLoading.value = false
            }
        }
    }

    /* ===================== UPDATE FORM ===================== */

    fun updateUiState(detail: DetailBunga) {
        _uiStateBunga.value = UiStateBunga(
            detailBunga = detail,
            isEntryValid = validasi(detail)
        )
    }

    private fun validasi(detail: DetailBunga): Boolean {
        return detail.nama_bunga.isNotBlank() &&
                detail.kategori.isNotBlank() &&
                detail.harga.isNotBlank() &&
                detail.stok.isNotBlank()
    }

    /* ===================== UPDATE DATA ===================== */

    fun updateBunga() {
        val currentState = _uiStateBunga.value

        if (!currentState.isEntryValid) {
            _errorMessage.value = "Data belum lengkap"
            return
        }

        viewModelScope.launch {
            try {
                _isLoading.value = true
                bungaRepository.updateBunga(
                    idBunga = idBunga,
                    bunga = currentState.detailBunga.toBunga()
                )
                _isSuccess.value = true
            } catch (e: Exception) {
                _errorMessage.value = "Gagal memperbarui data bunga"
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
