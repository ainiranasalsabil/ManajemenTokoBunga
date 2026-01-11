package com.example.manajementokobunga.view

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manajementokobunga.R
import com.example.manajementokobunga.viewmodel.LaporanViewModel
import com.example.manajementokobunga.viewmodel.provide.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanLaporan(
    viewModel: LaporanViewModel = viewModel(factory = PenyediaViewModel.Factory),
    navigateBack: () -> Unit
) {
    // ✅ Ambil StateFlow dengan BENAR
    val laporan by viewModel.laporan.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadLaporan()
        viewModel.loadRiwayatStok() // kalau nanti mau dipakai
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.laporan_title)) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxWidth(),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {

            Card(
                modifier = Modifier.fillMaxWidth(),
                elevation = CardDefaults.cardElevation(4.dp)
            ) {
                Column(
                    modifier = Modifier.padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = "${stringResource(R.string.total_masuk)}: ${laporan.total_masuk}",
                        style = MaterialTheme.typography.titleMedium
                    )

                    Text(
                        text = "${stringResource(R.string.total_keluar)}: ${laporan.total_keluar}",
                        style = MaterialTheme.typography.titleMedium
                    )
                }
            }
        }
    }
}
