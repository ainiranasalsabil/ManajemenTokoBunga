package com.example.manajementokobunga.repositori

import com.example.manajementokobunga.apiservice.ServiceApiFlorist
import com.example.manajementokobunga.modeldata.Bunga
import retrofit2.Response

class BungaRepository(
    private val api: ServiceApiFlorist
) {

    suspend fun getBunga(): List<Bunga> =
        api.getBunga()

    suspend fun getBungaById(idBunga: Int): Bunga =
        api.getBungaById(idBunga)

    suspend fun addBunga(bunga: Bunga): Response<Unit> =
        api.addBunga(bunga)

    suspend fun updateBunga(
        idBunga: Int,
        bunga: Bunga
    ): Response<Unit> =
        api.updateBunga(idBunga, bunga)

    suspend fun deleteBunga(idBunga: Int): Response<Unit> =
        api.deleteBunga(idBunga)
}
