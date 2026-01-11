package com.example.manajementokobunga.uicontroller

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.manajementokobunga.uicontroller.route.*
import com.example.manajementokobunga.view.*

@Composable
fun PetaNavigasi(
    navController: NavHostController = rememberNavController(),
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = DestinasiLogin.route,
        modifier = modifier
    ) {

        /* ---------- LOGIN ---------- */
        composable(DestinasiLogin.route) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(DestinasiHome.route) {
                        popUpTo(DestinasiLogin.route) { inclusive = true }
                    }
                }
            )
        }

        /* ---------- HOME ---------- */
        composable(DestinasiHome.route) {
            HalamanHome(
                navigateToEntry = {
                    navController.navigate(DestinasiEntry.route)
                },
                navigateToDetail = {
                    navController.navigate("${DestinasiDetail.route}/$it")
                },
                navigateToLaporan = {
                    navController.navigate(DestinasiLaporan.route)
                }
            )
        }

        /* ---------- ENTRY ---------- */
        composable(DestinasiEntry.route) {
            HalamanEntry(
                navigateBack = { navController.navigateUp() }
            )
        }

        /* ---------- DETAIL ---------- */
        composable(
            route = DestinasiDetail.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiDetail.itemIdArg) {
                    type = NavType.StringType
                }
            )
        ) {
            HalamanDetail(
                navigateToEdit = {
                    navController.navigate("${DestinasiEdit.route}/$it")
                },
                navigateBack = { navController.navigateUp() }
            )
        }

        /* ---------- EDIT ---------- */
        composable(
            route = DestinasiEdit.routeWithArgs,
            arguments = listOf(
                navArgument(DestinasiEdit.itemIdArg) {
                    type = NavType.StringType
                }
            )
        ) {
            HalamanEdit(
                navigateBack = { navController.navigateUp() }
            )
        }

        /* ---------- LAPORAN ---------- */
        composable(DestinasiLaporan.route) {
            HalamanLaporan(
                navigateBack = { navController.navigateUp() }
            )
        }
    }
}