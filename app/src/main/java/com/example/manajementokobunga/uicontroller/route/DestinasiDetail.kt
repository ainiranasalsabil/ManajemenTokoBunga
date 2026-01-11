package com.example.manajementokobunga.uicontroller.route

import com.example.manajementokobunga.R

object DestinasiDetail : DestinasiNavigasi {
    override val route = "detail_bunga"
    override val titleRes = R.string.bunga_list_title

    const val itemIdArg = "idBunga"
    val routeWithArgs = "$route/{$itemIdArg}"
}