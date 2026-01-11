package com.example.manajementokobunga.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manajementokobunga.R
import com.example.manajementokobunga.viewmodel.DetailBungaViewModel
import com.example.manajementokobunga.viewmodel.provide.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanDetail(
    viewModel: DetailBungaViewModel = viewModel(factory = PenyediaViewModel.Factory),
    navigateToEdit: (Int) -> Unit,
    navigateBack: () -> Unit
) {
    val bunga by viewModel.bunga.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.detail_bunga)) },
                navigationIcon = {
                    IconButton(onClick = navigateBack) {
                        Icon(
                            imageVector = Icons.Default.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.Center
        ) {

            // ⏳ LOADING
            if (isLoading) {
                CircularProgressIndicator()
                return@Box
            }

            // ❌ ERROR
            errorMessage?.let {
                Text(
                    text = it,
                    color = MaterialTheme.colorScheme.error
                )
                return@Box
            }

            // ❌ DATA KOSONG
            if (bunga == null) {
                Text("Data bunga tidak ditemukan")
                return@Box
            }

            // ✅ DETAIL CARD
            Card(
                modifier = Modifier
                    .padding(16.dp)
                    .fillMaxWidth(),
                shape = RoundedCornerShape(16.dp),
                elevation = CardDefaults.cardElevation(6.dp)
            ) {
                Column(
                    modifier = Modifier
                        .padding(20.dp)
                        .fillMaxWidth(),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {

                    Text(
                        text = bunga!!.nama_bunga,
                        style = MaterialTheme.typography.titleLarge
                    )

                    Divider()

                    Text("Kategori : ${bunga!!.kategori}")
                    Text("Harga : ${bunga!!.harga}")
                    Text("Stok : ${bunga!!.stok}")

                    Spacer(modifier = Modifier.height(16.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        Button(
                            onClick = { navigateToEdit(bunga!!.id_bunga) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(stringResource(R.string.btn_edit))
                        }

                        OutlinedButton(
                            onClick = navigateBack,
                            modifier = Modifier.weight(1f)
                        ) {
                            Text(stringResource(R.string.btn_kembali))
                        }
                    }
                }
            }
        }
    }
}
