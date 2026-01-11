package com.example.manajementokobunga.view

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manajementokobunga.R
import com.example.manajementokobunga.viewmodel.HomeViewModel
import com.example.manajementokobunga.viewmodel.provide.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanHome(
    viewModel: HomeViewModel = viewModel(factory = PenyediaViewModel.Factory),
    navigateToEntry: () -> Unit,
    navigateToDetail: (Int) -> Unit,
    navigateToLaporan: () -> Unit
) {
    val bungaList by viewModel.filteredBunga.collectAsState()
    val searchQuery by viewModel.searchQuery.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val error by viewModel.errorMessage.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.loadBunga()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.bunga_list_title)) }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = navigateToEntry) {
                Text("+")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(12.dp)
                .fillMaxSize()
        ) {

            // 🔍 SEARCH
            OutlinedTextField(
                value = searchQuery,
                onValueChange = viewModel::onSearch,
                label = { Text("Cari bunga / kategori") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(8.dp))

            // 📊 TOMBOL LAPORAN
            Button(
                onClick = navigateToLaporan,
                modifier = Modifier.fillMaxWidth()
            ) {
                Text("Lihat Laporan")
            }

            Spacer(modifier = Modifier.height(12.dp))

            // ⏳ LOADING
            if (isLoading) {
                Box(
                    modifier = Modifier.fillMaxSize(),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator()
                }
                return@Column
            }

            // ❌ ERROR
            error?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
                return@Column
            }

            // 🪴 GRID DATA BUNGA (TANPA GAMBAR)
            LazyVerticalGrid(
                columns = GridCells.Fixed(2),
                verticalArrangement = Arrangement.spacedBy(12.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                modifier = Modifier.fillMaxSize()
            ) {
                items(bungaList) { bunga ->
                    Card(
                        shape = RoundedCornerShape(12.dp),
                        elevation = CardDefaults.cardElevation(4.dp),
                        modifier = Modifier
                            .fillMaxWidth()
                            .clickable {
                                navigateToDetail(bunga.id_bunga)
                            }
                    ) {
                        Column(
                            modifier = Modifier
                                .padding(16.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            Text(
                                text = bunga.nama_bunga,
                                style = MaterialTheme.typography.titleMedium
                            )
                            Text(
                                text = bunga.kategori,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.primary
                            )
                        }
                    }
                }
            }
        }
    }
}
