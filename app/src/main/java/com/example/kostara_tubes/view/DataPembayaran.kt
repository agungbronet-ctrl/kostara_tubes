package com.example.kostara_tubes.view

import android.widget.Toast
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kostara_tubes.viewmodel.ViewModelPembayaran
import com.example.kostara_tubes.viewmodel.ViewModelPenghuni

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComDataPembayaran(
    viewModel: ViewModelPembayaran,
    navController: NavController,
    viewModelPenghuni: ViewModelPenghuni = viewModel()
) {
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }

    var expandedPenghuni by remember { mutableStateOf(false) }

    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.ambilPembayaran()
        viewModelPenghuni.ambilPenghuni()
    }

    LaunchedEffect(viewModel.errorMessage) {
        if (!showDialog) {
            viewModel.errorMessage?.let { message ->
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }

    val labelPenghuniTerpilih = remember(viewModel.id_penghuni, viewModelPenghuni.listPenghuni) {
        if (viewModel.id_penghuni.isBlank()) {
            ""
        } else {
            val cocok = viewModelPenghuni.listPenghuni.find { it.id_penghuni == viewModel.id_penghuni }
            if (cocok != null) {
                "${cocok.id_penghuni} - ${cocok.nama_penghuni}"
            } else {
                "ID Penghuni: ${viewModel.id_penghuni}"
            }
        }
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.clearForm()
                viewModelPenghuni.ambilPenghuni()
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Pembayaran")
            }
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
                .padding(16.dp)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(bottom = 8.dp),
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = { navController.popBackStack() }) {
                    Icon(
                        Icons.Default.ArrowBack,
                        contentDescription = "Kembali"
                    )
                }
                Text(
                    text = "Data Pembayaran (CRUD)",
                    style = MaterialTheme.typography.titleLarge
                )
            }

            Box(modifier = Modifier.fillMaxSize()) {
                if (viewModel.isLoading && viewModel.listPembayaran.isEmpty()) {
                    CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
                } else {
                    LazyColumn(modifier = Modifier.fillMaxSize()) {
                        items(viewModel.listPembayaran) { pembayaran ->
                            Card(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(bottom = 8.dp)
                            ) {
                                Column(modifier = Modifier.padding(16.dp)) {
                                    Text(
                                        text = "Penghuni      : ${pembayaran.nama_penghuni}\n" +
                                                "ID Penghuni   : ${pembayaran.id_penghuni}\n" +
                                                "Bulan Bayar   : ${pembayaran.bulan_bayar}\n" +
                                                "Tgl. Bayar    : ${pembayaran.tanggal_bayar}\n" +
                                                "Jumlah Bayar  : ${pembayaran.jumlah_bayar}\n" +
                                                "Metode        : ${pembayaran.metode_pembayaran}\n" +
                                                "Status        : ${pembayaran.status_pembayaran}",
                                        fontFamily = FontFamily.Monospace
                                    )

                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(top = 8.dp),
                                        horizontalArrangement = Arrangement.End
                                    ) {
                                        IconButton(onClick = {
                                            viewModel.editPembayaran(pembayaran)
                                            viewModelPenghuni.ambilPenghuni()
                                            showDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Edit,
                                                contentDescription = "Edit",
                                                tint = MaterialTheme.colorScheme.primary
                                            )
                                        }

                                        IconButton(onClick = {
                                            selectedIdForDelete = pembayaran.id_pembayaran
                                            showDeleteConfirmDialog = true
                                        }) {
                                            Icon(
                                                Icons.Default.Delete,
                                                contentDescription = "Hapus",
                                                tint = MaterialTheme.colorScheme.error
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                if (showDialog) {
                    AlertDialog(
                        onDismissRequest = { showDialog = false },
                        title = {
                            Text(
                                if (viewModel.id_pembayaran.isEmpty()) "Tambah Pembayaran Baru"
                                else "Edit Data Pembayaran"
                            )
                        },
                        text = {
                            Column(
                                modifier = Modifier.verticalScroll(rememberScrollState()),
                                verticalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                ExposedDropdownMenuBox(
                                    expanded = expandedPenghuni,
                                    onExpandedChange = { expandedPenghuni = !expandedPenghuni }
                                ) {
                                    OutlinedTextField(
                                        value = labelPenghuniTerpilih,
                                        onValueChange = {},
                                        readOnly = true,
                                        label = { Text(text = "Pilih Penghuni") },
                                        trailingIcon = {
                                            ExposedDropdownMenuDefaults.TrailingIcon(
                                                expanded = expandedPenghuni
                                            )
                                        },
                                        modifier = Modifier.menuAnchor(
                                            ExposedDropdownMenuAnchorType.PrimaryNotEditable
                                        )
                                    )
                                    ExposedDropdownMenu(
                                        expanded = expandedPenghuni,
                                        onDismissRequest = { expandedPenghuni = false }
                                    ) {
                                        viewModelPenghuni.listPenghuni.forEach { penghuni ->
                                            DropdownMenuItem(
                                                text = {
                                                    Text("${penghuni.id_penghuni} - ${penghuni.nama_penghuni}")
                                                },
                                                onClick = {
                                                    viewModel.id_penghuni = penghuni.id_penghuni ?: ""
                                                    expandedPenghuni = false
                                                }
                                            )
                                        }
                                    }
                                }

                                OutlinedTextField(
                                    value = viewModel.bulan_bayar,
                                    onValueChange = { viewModel.bulan_bayar = it },
                                    label = { Text(text = "Bulan Bayar") }
                                )
                                OutlinedTextField(
                                    value = viewModel.tanggal_bayar,
                                    onValueChange = { viewModel.tanggal_bayar = it },
                                    label = { Text(text = "Tanggal Bayar (YYYY-MM-DD)") }
                                )
                                OutlinedTextField(
                                    value = viewModel.jumlah_bayar,
                                    onValueChange = { viewModel.jumlah_bayar = it },
                                    label = { Text(text = "Jumlah Bayar") }
                                )
                                OutlinedTextField(
                                    value = viewModel.metode_pembayaran,
                                    onValueChange = { viewModel.metode_pembayaran = it },
                                    label = { Text(text = "Metode (Tunai / Transfer)") }
                                )
                                OutlinedTextField(
                                    value = viewModel.status_pembayaran,
                                    onValueChange = { viewModel.status_pembayaran = it },
                                    label = { Text(text = "Status (Lunas / Belum Lunas)") }
                                )
                                viewModel.errorMessage?.let {
                                    Text(text = it, color = MaterialTheme.colorScheme.error)
                                }
                            }
                        },
                        confirmButton = {
                            Button(onClick = {
                                viewModel.cekValidasiForm {
                                    showDialog = false
                                    showSaveConfirmDialog = true
                                }
                            }) {
                                Text(text = "Simpan")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = { showDialog = false }) {
                                Text(text = "Batal")
                            }
                        }
                    )
                }

                if (showSaveConfirmDialog) {
                    val isEdit = viewModel.id_pembayaran.isNotEmpty()
                    val pesanKonfirmasi = if (isEdit) {
                        "Yakin ingin menyimpan perubahan?"
                    } else {
                        "Yakin ingin menyimpan data?"
                    }

                    AlertDialog(
                        onDismissRequest = { showSaveConfirmDialog = false },
                        title = { Text(text = "Konfirmasi") },
                        text = { Text(pesanKonfirmasi) },
                        confirmButton = {
                            Button(onClick = {
                                showSaveConfirmDialog = false
                                viewModel.simpanPembayaran { }
                            }) {
                                Text(text = "Ya")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = {
                                showSaveConfirmDialog = false
                                showDialog = true
                            }) {
                                Text(text = "Tidak")
                            }
                        }
                    )
                }

                if (showDeleteConfirmDialog) {
                    AlertDialog(
                        onDismissRequest = { showDeleteConfirmDialog = false },
                        title = { Text(text = "Konfirmasi Hapus") },
                        text = { Text(text = "Yakin ingin menghapus data?") },
                        confirmButton = {
                            Button(
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = Color(0xFFD32F2F)
                                ),
                                onClick = {
                                    showDeleteConfirmDialog = false
                                    selectedIdForDelete?.let { id ->
                                        viewModel.bersihPembayaran(id)
                                    }
                                }
                            ) {
                                Text(text = "Ya, Hapus")
                            }
                        },
                        dismissButton = {
                            TextButton(onClick = {
                                showDeleteConfirmDialog = false
                            }) {
                                Text(text = "Batal")
                            }
                        }
                    )
                }
            }
        }
    }
}