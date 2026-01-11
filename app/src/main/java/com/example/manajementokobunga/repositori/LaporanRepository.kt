package com.example.manajementokobunga.repositori

import com.example.manajementokobunga.apiservice.ServiceApiFlorist
import com.example.manajementokobunga.modeldata.LaporanStok
import com.example.manajementokobunga.modeldata.StokLog

class LaporanRepository(
    private val api: ServiceApiFlorist
) {

    suspend fun getLaporanBulanan(): LaporanStok {
        return api.getLaporanBulanan()
    }

    suspend fun getRiwayatStok(): List<StokLog> {
        return api.getRiwayatStok()
    }
}
