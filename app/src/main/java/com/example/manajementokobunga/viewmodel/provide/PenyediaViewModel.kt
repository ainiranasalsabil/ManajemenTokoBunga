package com.example.manajementokobunga.viewmodel.provide

import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.createSavedStateHandle
import androidx.lifecycle.viewmodel.CreationExtras
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import com.example.manajementokobunga.repositori.AplikasiFlorist
import com.example.manajementokobunga.viewmodel.*

/* ===================== EXTENSION ===================== */
fun CreationExtras.aplikasiFlorist(): AplikasiFlorist =
    this[ViewModelProvider.AndroidViewModelFactory.APPLICATION_KEY] as AplikasiFlorist


/* ===================== VIEWMODEL PROVIDER ===================== */
object PenyediaViewModel {

    val Factory = viewModelFactory {

        /* ---------- LOGIN ---------- */
        initializer {
            LoginViewModel(
                aplikasiFlorist().container.authRepository
            )
        }

        /* ---------- HOME / DAFTAR BUNGA ---------- */
        initializer {
            HomeViewModel(
                aplikasiFlorist().container.bungaRepository
            )
        }

        /* ---------- ENTRY BUNGA ---------- */
        initializer {
            EntryBungaViewModel(
                aplikasiFlorist().container.bungaRepository
            )
        }

        /* ---------- DETAIL BUNGA ---------- */
        initializer {
            DetailBungaViewModel(
                this.createSavedStateHandle(),
                aplikasiFlorist().container.bungaRepository
            )
        }

        /* ---------- EDIT BUNGA ---------- */
        initializer {
            EditBungaViewModel(
                this.createSavedStateHandle(),
                aplikasiFlorist().container.bungaRepository
            )
        }

        /* ---------- LAPORAN ---------- */
        initializer {
            LaporanViewModel(
                aplikasiFlorist().container.laporanRepository
            )
        }
    }
}