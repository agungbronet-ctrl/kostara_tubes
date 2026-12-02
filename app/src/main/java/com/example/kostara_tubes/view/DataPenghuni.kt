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
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.example.kostara_tubes.viewmodel.ViewModelKamar
import com.example.kostara_tubes.viewmodel.ViewModelPenghuni

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ComDataPenghuni(
    viewModel: ViewModelPenghuni,
    navController: NavController,
    viewModelKamar: ViewModelKamar = viewModel()
) {
    var showDialog by remember { mutableStateOf(false) }
    var showSaveConfirmDialog by remember { mutableStateOf(false) }
    var showDeleteConfirmDialog by remember { mutableStateOf(false) }
    var selectedIdForDelete by remember { mutableStateOf<String?>(null) }

    var expandedKamar by remember { mutableStateOf(false) }
    var expandedStatus by remember { mutableStateOf(false) }

    val daftarStatus = listOf("Aktif", "Tidak Aktif")
    val context = LocalContext.current

    LaunchedEffect(Unit) {
        viewModel.ambilPenghuni()
        viewModelKamar.ambilKamar()
    }

    LaunchedEffect(viewModel.errorMessage) {
        if (!showDialog) {
            viewModel.errorMessage?.let { message ->
                Toast.makeText(context, message, Toast.LENGTH_LONG).show()
            }
        }
    }

    val labelKamarTerpilih = remember(viewModel.id_kamar, viewModelKamar.listKamar) {
        if (viewModel.id_kamar.isBlank()) {
            "Tanpa Kamar"
        } else {
            val cocok = viewModelKamar.listKamar.find { it.id_kamar == viewModel.id_kamar }
            if (cocok != null) {
                "${cocok.id_kamar} - ${cocok.nomor_kamar} (${cocok.status_kamar})"
            } else {
                "ID Kamar: ${viewModel.id_kamar}"
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Data Penghuni (CRUD)") },
                navigationIcon = {
                    IconButton(onClick = { navController.popBackStack() }) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Kembali"
                        )
                    }
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(onClick = {
                viewModel.clearForm()
                viewModel.status_penghuni = "Aktif"
                viewModelKamar.ambilKamar()
                showDialog = true
            }) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Penghuni")
            }
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .padding(padding)
                .fillMaxSize()
        ) {
            if (viewModel.isLoading && viewModel.listPenghuni.isEmpty()) {
                CircularProgressIndicator(modifier = Modifier.align(Alignment.Center))
            } else {
                LazyColumn(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    items(viewModel.listPenghuni) { penghuni ->
                        Card(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(bottom = 8.dp)
                        ) {
                            Column(modifier = Modifier.padding(16.dp)) {
                                Text(
                                    text = "ID Penghuni : ${penghuni.id_penghuni}\n" +
                                            "Nama        : ${penghuni.nama_penghuni}\n" +
                                            "No. HP      : ${penghuni.no_hp}\n" +
                                            "Email       : ${penghuni.email}\n" +
                                            "Alamat Asal : ${penghuni.alamat_asal}\n" +
                                            "No. Kamar   : ${penghuni.nomor_kamar}\n" +
                                            "ID Kamar    : ${penghuni.id_kamar}\n" +
                                            "Tgl. Masuk  : ${penghuni.tanggal_masuk}\n" +
                                            "Status      : ${penghuni.status_penghuni}",
                                    fontFamily = FontFamily.Monospace
                                )

                                Row(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .padding(top = 8.dp),
                                    horizontalArrangement = Arrangement.End
                                ) {
                                    IconButton(onClick = {
                                        viewModel.editPenghuni(penghuni)
                                        viewModelKamar.ambilKamar()
                                        showDialog = true
                                    }) {
                                        Icon(
                                            Icons.Default.Edit,
                                            contentDescription = "Edit",
                                            tint = MaterialTheme.colorScheme.primary
                                        )
                                    }

                                    IconButton(onClick = {
                                        selectedIdForDelete = penghuni.id_penghuni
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
                            if (viewModel.id_penghuni.isEmpty()) "Tambah Penghuni Baru"
                            else "Edit Data Penghuni"
                        )
                    },
                    text = {
                        Column(
                            modifier = Modifier.verticalScroll(rememberScrollState()),
                            verticalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            OutlinedTextField(
                                value = viewModel.nama_penghuni,
                                onValueChange = { viewModel.nama_penghuni = it },
                                label = { Text(text = "Nama Penghuni") }
                            )
                            OutlinedTextField(
                                value = viewModel.no_hp,
                                onValueChange = { viewModel.no_hp = it },
                                label = { Text(text = "No. HP") }
                            )
                            OutlinedTextField(
                                value = viewModel.email,
                                onValueChange = { viewModel.email = it },
                                label = { Text(text = "Email") }
                            )
                            OutlinedTextField(
                                value = viewModel.alamat_asal,
                                onValueChange = { viewModel.alamat_asal = it },
                                label = { Text(text = "Alamat Asal") }
                            )

                            ExposedDropdownMenuBox(
                                expanded = expandedKamar,
                                onExpandedChange = { expandedKamar = !expandedKamar }
                            ) {
                                OutlinedTextField(
                                    value = labelKamarTerpilih,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text(text = "Pilih Kamar") },
                                    trailingIcon = {
                                        ExposedDropdownMenuDefaults.TrailingIcon(
                                            expanded = expandedKamar
                                        )
                                    },
                                    modifier = Modifier.menuAnchor(
                                        ExposedDropdownMenuAnchorType.PrimaryNotEditable
                                    )
                                )
                                ExposedDropdownMenu(
                                    expanded = expandedKamar,
                                    onDismissRequest = { expandedKamar = false }
                                ) {
                                    DropdownMenuItem(
                                        text = { Text("Tanpa Kamar") },
                                        onClick = {
                                            viewModel.id_kamar = ""
                                            expandedKamar = false
                                        }
                                    )
                                    viewModelKamar.listKamar.forEach { kamar ->
                                        DropdownMenuItem(
                                            text = {
                                                Text("${kamar.id_kamar} - ${kamar.nomor_kamar} (${kamar.status_kamar})")
                                            },
                                            onClick = {
                                                viewModel.id_kamar = kamar.id_kamar ?: ""
                                                expandedKamar = false
                                            }
                                        )
                                    }
                                }
                            }

                            OutlinedTextField(
                                value = viewModel.tanggal_masuk,
                                onValueChange = { viewModel.tanggal_masuk = it },
                                label = { Text(text = "Tanggal Masuk (YYYY-MM-DD)") }
                            )

                            ExposedDropdownMenuBox(
                                expanded = expandedStatus,
                                onExpandedChange = { expandedStatus = !expandedStatus }
                            ) {
                                OutlinedTextField(
                                    value = viewModel.status_penghuni,
                                    onValueChange = {},
                                    readOnly = true,
                                    label = { Text(text = "Status Penghuni") },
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
                                                viewModel.status_penghuni = status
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
                val isEdit = viewModel.id_penghuni.isNotEmpty()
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
                            viewModel.simpanPenghuni { }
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
                                    viewModel.bersihPenghuni(id)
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