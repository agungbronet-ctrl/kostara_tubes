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
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Add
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
import androidx.compose.material3.TopAppBar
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
import androidx.navigation.NavController
import com.example.kostara_tubes.viewmodel.ViewModelKamar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComDataKamar(viewModel: ViewModelKamar,
    navController: NavController
) {
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }
    var expandedStatus by remember { mutableStateOf(false) }

    val daftarStatus = listOf("Tersedia", "Terisi")
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.ambilKamar()
    }

    LaunchedEffect(viewModel.errorMessage) {
        if (!showDialog) {
            viewModel.errorMessage?.let { message ->
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }

    Scaffold(
        topBar = { TopAppBar(title = { Text(text = "Data Kamar (CRUD)") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali",
                            tint = Color.White
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.clearForm()
                viewModel.status_kamar = "Tersedia"
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Kamar")
            }
        }
    ) { padding ->
        Box(modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (viewModel.isLoading && viewModel.listKamar.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(viewModel.listKamar) { kamar ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "Nomor Kamar : ${kamar.nomor_kamar}\n" +
                                            "Tipe Kamar  : ${kamar.tipe_kamar}\n" +
                                            "Harga/Bulan : ${kamar.harga_per_bulan}\n" +
                                            "Fasilitas   : ${kamar.fasilitas}\n" +
                                            "Status      : ${kamar.status_kamar}",
                                    fontFamily = FontFamily.Monospace
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    IconButton(onClick = {
                                        viewModel.editKamar(kamar)
                                        showDialog = true
                                    }) {
                                        Icon(
                                            Icons.Default.Edit,
                                            contentDescription = "Edit",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    IconButton(onClick = {
                                        selectedIdForDelete = kamar.id_kamar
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
                            if (viewModel.id_kamar.isEmpty()) "Tambah Kamar Baru"
                            else "Edit Data Kamar"
                        )
                    },
                    text = {
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedTextField(
                                value = viewModel.nomor_kamar,
                                onValueChange = { viewModel.nomor_kamar = it },
                                label = { Text(text = "Nomor Kamar") }
                            )
                            OutlinedTextField(
                                value = viewModel.tipe_kamar,
                                onValueChange = { viewModel.tipe_kamar = it },
                                label = { Text(text = "Tipe Kamar") }
                            )
                            OutlinedTextField(
                                value = viewModel.harga_per_bulan,
                                onValueChange = { viewModel.harga_per_bulan = it },
                                label = { Text(text = "Harga per Bulan") }
                            )
                            OutlinedTextField(
                                value = viewModel.fasilitas,
                                onValueChange = { viewModel.fasilitas = it },
                                label = { Text(text = "Fasilitas") }
                            )

                            ExposedDropdownMenuBox(
                                expanded = expandedStatus,
                                onExpandedChange = { expandedStatus = !expandedStatus }
                            ) {
                                OutlinedTextField(
                                    value = viewModel.status_kamar,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text(text = "Status Kamar") },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(
                                            expanded = expandedStatus
                                        )
                                    },
                                    modifier = Modifier.menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                                    )
                                )
                                ExposedDropdownMenu(
                                    expanded = expandedStatus,
                                    onDismissRequest = { expandedStatus = false }
                                ) {
                                    daftarStatus.forEach { status ->
                                        DropdownMenuItem(
                                            text = { Text(status) },
                                            onClick = {
                                                viewModel.status_kamar = status
                                                expandedStatus = false
                                            }
                                        )
                                    }
                                }
                            }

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
                val isEdit = viewModel.id_kamar.isNotEmpty()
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
                            viewModel.simpanKamar { }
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
                                    viewModel.bersihKamar(id)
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