package com.example.manajementokobunga.apiservice

import com.example.manajementokobunga.modeldata.LaporanStok
import com.example.manajementokobunga.modeldata.Bunga
import com.example.manajementokobunga.modeldata.LoginRequest
import com.example.manajementokobunga.modeldata.LoginResponse
import com.example.manajementokobunga.modeldata.StokLog
import retrofit2.Response
import retrofit2.http.Body
import retrofit2.http.DELETE
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.PUT
import retrofit2.http.Query

interface ServiceApiFlorist {

    /* ===================== AUTH ===================== */
    @POST("auth/login.php")
    suspend fun loginAdmin(
        @Body body: LoginRequest
    ): LoginResponse


    /* ===================== BUNGA ===================== */
    @GET("bunga/getBunga.php")
    suspend fun getBunga(): List<Bunga>

    @GET("bunga/getBungaById.php")
    suspend fun getBungaById(
        @Query("id_bunga") idBunga: Int
    ): Bunga

    @POST("bunga/addBunga.php")
    suspend fun addBunga(
        @Body bunga: Bunga
    ): Response<Unit>

    @PUT("bunga/updateBunga.php")
    suspend fun updateBunga(
        @Query("id_bunga") idBunga: Int,
        @Body bunga: Bunga
    ): Response<Unit>

    @DELETE("bunga/deleteBunga.php")
    suspend fun deleteBunga(
        @Query("id_bunga") idBunga: Int
    ): Response<Unit>


    /* ===================== STOK ===================== */
    @POST("stok/tambahStok.php")
    suspend fun tambahStok(
        @Body body: Map<String, Int>
    ): Response<Unit>

    @POST("stok/kurangiStok.php")
    suspend fun kurangiStok(
        @Body body: Map<String, Int>
    ): Response<Unit>


    /* ===================== LAPORAN ===================== */
    /* ===================== LAPORAN ===================== */
    @GET("laporan/laporanBulanan.php")
    suspend fun getLaporanBulanan(): LaporanStok

    @GET("laporan/riwayatStok.php")
    suspend fun getRiwayatStok(): List<StokLog>
}
