package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.Bunga
import com.example.manajementokobunga.repositori.BungaRepository
import com.example.manajementokobunga.uicontroller.route.DestinasiDetail
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class DetailBungaViewModel(
    savedStateHandle: SavedStateHandle,
    private val bungaRepository: BungaRepository
) : ViewModel() {

    /* ===================== STATE ===================== */

    private val _bunga = MutableStateFlow<Bunga?>(null)
    val bunga: StateFlow<Bunga?> = _bunga

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage

    /* ===================== ID ===================== */

    private val idBunga: Int =
        checkNotNull(savedStateHandle[DestinasiDetail.itemIdArg])

    /* ===================== LOAD DATA ===================== */

    init {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                _bunga.value = bungaRepository.getBungaById(idBunga)
            } catch (e: Exception) {
                _errorMessage.value = "Gagal memuat detail bunga"
            } finally {
                _isLoading.value = false
            }
        }
    }
}
