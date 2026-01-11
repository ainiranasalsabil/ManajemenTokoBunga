package com.example.manajementokobunga.uicontroller.route

import com.example.manajementokobunga.R

object DestinasiEdit : DestinasiNavigasi {
    override val route = "edit_bunga"
    override val titleRes = R.string.edit_bunga

    const val itemIdArg = "idBunga"
    val routeWithArgs = "$route/{$itemIdArg}"
}
