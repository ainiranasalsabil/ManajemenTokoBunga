package com.example.manajementokobunga.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.manajementokobunga.modeldata.LaporanStok
import com.example.manajementokobunga.modeldata.StokLog
import com.example.manajementokobunga.repositori.LaporanRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class LaporanViewModel(
    private val laporanRepository: LaporanRepository
) : ViewModel() {

    // ================= REKAP STOK =================
    private val _laporan = MutableStateFlow(
        LaporanStok(
            total_masuk = 0,
            total_keluar = 0
        )
    )
    val laporan: StateFlow<LaporanStok> = _laporan

    // ================= RIWAYAT STOK =================
    private val _riwayatStok = MutableStateFlow<List<StokLog>>(emptyList())
    val riwayatStok: StateFlow<List<StokLog>> = _riwayatStok

    // ================= LOAD REKAP =================
    fun loadLaporan() {
        viewModelScope.launch {
            try {
                _laporan.value = laporanRepository.getLaporanBulanan()
            } catch (e: Exception) {
                _laporan.value = LaporanStok(0, 0)
            }
        }
    }

    // ================= LOAD RIWAYAT =================
    fun loadRiwayatStok() {
        viewModelScope.launch {
            try {
                _riwayatStok.value = laporanRepository.getRiwayatStok()
            } catch (e: Exception) {
                _riwayatStok.value = emptyList()
            }
        }
    }
}
