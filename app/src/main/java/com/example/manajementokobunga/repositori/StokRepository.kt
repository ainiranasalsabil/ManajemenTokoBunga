package com.example.manajementokobunga.repositori

import com.example.manajementokobunga.apiservice.ServiceApiFlorist
import retrofit2.Response

class StokRepository(
    private val api: ServiceApiFlorist
) {

    suspend fun tambahStok(
        idBunga: Int,
        jumlah: Int
    ): Response<Unit> {
        return api.tambahStok(
            mapOf(
                "id_bunga" to idBunga,
                "jumlah" to jumlah
            )
        )
    }

    suspend fun kurangiStok(
        idBunga: Int,
        jumlah: Int
    ): Response<Unit> {
        return api.kurangiStok(
            mapOf(
                "id_bunga" to idBunga,
                "jumlah" to jumlah
            )
        )
    }
}
