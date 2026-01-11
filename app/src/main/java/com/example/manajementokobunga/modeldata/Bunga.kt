package com.example.manajementokobunga.modeldata

import kotlinx.serialization.Serializable

/* ===== ENTITY (DATABASE) ===== */

@Serializable
data class Bunga(
    val id_bunga: Int,
    val nama_bunga: String,
    val kategori: String,
    val harga: String,
    val stok: String,
    val foto_bunga: String? = null
)

/* ===== UI STATE ===== */

data class DetailBunga(
    val id_bunga: Int = 0,
    val nama_bunga: String = "",
    val kategori: String = "",
    val harga: String = "",
    val stok: String = "",
    val foto_bunga: String = ""
)

data class UiStateBunga(
    val detailBunga: DetailBunga = DetailBunga(),
    val isEntryValid: Boolean = false
)

/* ===== MAPPER ===== */

fun DetailBunga.toBunga(): Bunga = Bunga(
    id_bunga = id_bunga,
    nama_bunga = nama_bunga,
    kategori = kategori,
    harga = harga,
    stok = stok,
    foto_bunga = foto_bunga.ifBlank { null }
)

fun Bunga.toDetailBunga(): DetailBunga = DetailBunga(
    id_bunga = id_bunga,
    nama_bunga = nama_bunga,
    kategori = kategori,
    harga = harga,
    stok = stok,
    foto_bunga = foto_bunga ?: ""
)

fun Bunga.toUiStateBunga(
    isEntryValid: Boolean = false
): UiStateBunga = UiStateBunga(
    detailBunga = this.toDetailBunga(),
    isEntryValid = isEntryValid
)
