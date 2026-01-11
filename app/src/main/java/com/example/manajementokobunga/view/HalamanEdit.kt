package com.example.manajementokobunga.view

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.manajementokobunga.R
import com.example.manajementokobunga.viewmodel.EditBungaViewModel
import com.example.manajementokobunga.viewmodel.provide.PenyediaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HalamanEdit(
    viewModel: EditBungaViewModel = viewModel(factory = PenyediaViewModel.Factory),
    navigateBack: () -> Unit
) {
    val uiState by viewModel.uiStateBunga.collectAsState()
    val isLoading by viewModel.isLoading.collectAsState()
    val errorMessage by viewModel.errorMessage.collectAsState()
    val isSuccess by viewModel.isSuccess.collectAsState()

    // ✅ balik hanya jika update sukses
    LaunchedEffect(isSuccess) {
        if (isSuccess) {
            viewModel.resetStatus()
            navigateBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(stringResource(R.string.edit_bunga)) }
            )
        }
    ) { padding ->

        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize(),
            contentAlignment = Alignment.TopCenter
        ) {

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
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {

                    // ❌ ERROR
                    errorMessage?.let {
                        Text(
                            text = it,
                            color = MaterialTheme.colorScheme.error
                        )
                    }

                    OutlinedTextField(
                        value = uiState.detailBunga.nama_bunga,
                        onValueChange = {
                            viewModel.updateUiState(
                                uiState.detailBunga.copy(nama_bunga = it)
                            )
                        },
                        label = { Text(stringResource(R.string.nama_bunga)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = uiState.detailBunga.kategori,
                        onValueChange = {
                            viewModel.updateUiState(
                                uiState.detailBunga.copy(kategori = it)
                            )
                        },
                        label = { Text(stringResource(R.string.kategori)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = uiState.detailBunga.harga,
                        onValueChange = {
                            viewModel.updateUiState(
                                uiState.detailBunga.copy(harga = it)
                            )
                        },
                        label = { Text(stringResource(R.string.harga)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    OutlinedTextField(
                        value = uiState.detailBunga.stok,
                        onValueChange = {
                            viewModel.updateUiState(
                                uiState.detailBunga.copy(stok = it)
                            )
                        },
                        label = { Text(stringResource(R.string.stok)) },
                        modifier = Modifier.fillMaxWidth()
                    )

                    Spacer(modifier = Modifier.height(8.dp))

                    Button(
                        onClick = { viewModel.updateBunga() },
                        modifier = Modifier.fillMaxWidth(),
                        enabled = !isLoading
                    ) {
                        if (isLoading) {
                            CircularProgressIndicator(
                                color = MaterialTheme.colorScheme.onPrimary,
                                modifier = Modifier.size(20.dp),
                                strokeWidth = 2.dp
                            )
                        } else {
                            Text(stringResource(R.string.btn_simpan))
                        }
                    }
                }
            }
        }
    }
}
