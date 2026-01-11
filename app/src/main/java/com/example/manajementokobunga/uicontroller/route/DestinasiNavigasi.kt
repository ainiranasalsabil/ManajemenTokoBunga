package com.example.manajementokobunga.uicontroller.route

import androidx.annotation.StringRes

interface DestinasiNavigasi {
    val route: String
    @get:StringRes
    val titleRes: Int
}