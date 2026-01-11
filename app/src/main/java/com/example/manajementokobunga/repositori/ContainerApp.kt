package com.example.manajementokobunga.repositori

import android.app.Application
import com.example.manajementokobunga.apiservice.ServiceApiFlorist
import com.jakewharton.retrofit2.converter.kotlinx.serialization.asConverterFactory
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit

/* ===== CONTRACT ===== */

interface ContainerApp {
    val authRepository: AuthRepository
    val bungaRepository: BungaRepository
    val stokRepository: StokRepository
    val laporanRepository: LaporanRepository
}

/* ===== IMPLEMENTATION ===== */

class DefaultContainerApp : ContainerApp {

    private val baseUrl = "http://10.0.2.2/florist_api/"

    private val loggingInterceptor = HttpLoggingInterceptor().apply {
        level = HttpLoggingInterceptor.Level.BODY
    }

    private val httpClient: OkHttpClient = OkHttpClient.Builder()
        .addInterceptor(loggingInterceptor)
        .build()

    private val json = Json {
        ignoreUnknownKeys = true
        isLenient = true
        explicitNulls = false
    }

    private val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl(baseUrl)
        .client(httpClient)
        .addConverterFactory(
            json.asConverterFactory("application/json".toMediaType())
        )
        .build()

    private val serviceApi: ServiceApiFlorist by lazy {
        retrofit.create(ServiceApiFlorist::class.java)
    }

    override val authRepository: AuthRepository by lazy {
        AuthRepository(serviceApi)
    }

    override val bungaRepository: BungaRepository by lazy {
        BungaRepository(serviceApi)
    }

    override val stokRepository: StokRepository by lazy {
        StokRepository(serviceApi)
    }

    override val laporanRepository: LaporanRepository by lazy {
        LaporanRepository(serviceApi)
    }
}

/* ===== APPLICATION ===== */

class AplikasiFlorist : Application() {

    lateinit var container: ContainerApp
        private set

    override fun onCreate() {
        super.onCreate()
        container = DefaultContainerApp()
    }
}
