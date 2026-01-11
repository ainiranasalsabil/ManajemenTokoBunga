package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.Bunga
import com.example.manajementokobunga.repositori.BungaRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class HomeViewModel(
    private val bungaRepository: BungaRepository
) : ViewModel() {

    /* ===================== STATE ===================== */

    private val _listBunga = MutableStateFlow<List<Bunga>>(emptyList())
    val listBunga: StateFlow<List<Bunga>> = _listBunga

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _isLoading = MutableStateFlow(false)
    val isLoading: StateFlow<Boolean> = _isLoading

    private val _errorMessage = MutableStateFlow<String?>(null)
    val errorMessage: StateFlow<String?> = _errorMessage


    /* ===================== LOAD DATA ===================== */

    fun loadBunga() {
        viewModelScope.launch {
            _isLoading.value = true
            _errorMessage.value = null

            try {
                _listBunga.value = bungaRepository.getBunga()
            } catch (e: Exception) {
                _errorMessage.value = "Gagal memuat data bunga"
            } finally {
                _isLoading.value = false
            }
        }
    }


    /* ===================== SEARCH ===================== */

    fun onSearch(query: String) {
        _searchQuery.value = query
    }

    /**
     * Search by:
     * - nama_bunga
     * - kategori
     */
    val filteredBunga: StateFlow<List<Bunga>> =
        combine(listBunga, searchQuery) { list, query ->
            if (query.isBlank()) {
                list
            } else {
                list.filter {
                    it.nama_bunga.contains(query, ignoreCase = true) ||
                            it.kategori.contains(query, ignoreCase = true)
                }
            }
        }.stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5_000),
            initialValue = emptyList()
        )


    /* ===================== DELETE ===================== */

    fun deleteBunga(idBunga: Int) {
        viewModelScope.launch {
            try {
                bungaRepository.deleteBunga(idBunga)
                loadBunga()
            } catch (e: Exception) {
                _errorMessage.value = "Gagal menghapus data"
            }
        }
    }


    /* ===================== UTIL ===================== */

    fun clearError() {
        _errorMessage.value = null
    }
}
