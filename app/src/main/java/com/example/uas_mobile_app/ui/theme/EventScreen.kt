package com.example.uas_mobile_app.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.ExperimentalMaterialApi
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.uas_mobile_app.viewmodel.EventViewModel

@OptIn(ExperimentalMaterial3Api::class, ExperimentalMaterialApi::class)
@Composable
fun EventScreen(viewModel: EventViewModel) {

    val events by viewModel.events
    val stats by viewModel.stats
    val isLoading by viewModel.isLoading

    var searchDate by remember { mutableStateOf("") }
    var showCreateDialog by remember { mutableStateOf(false) }
    var showEditDialog by remember { mutableStateOf<com.example.uas_mobile_app.model.Event?>(null) }
    var showDeleteDialog by remember { mutableStateOf<com.example.uas_mobile_app.model.Event?>(null) }


    // 🔍 FILTER EVENT BERDASARKAN TANGGAL
    val filteredEvents = events.filter { event ->
        searchDate.isBlank() ||
                event.date.trim().lowercase()
                    .contains(searchDate.trim().lowercase())
    }

    LaunchedEffect(Unit) {
        viewModel.loadData()
    }

    Scaffold(
        topBar = {
            CenterAlignedTopAppBar(
                title = {
                    Text(
                        text = "Event Management",
                        color = MaterialTheme.colorScheme.primary
                    )
                }
            )
        },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCreateDialog = true }, // ✅ AKTIF
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Default.Add, contentDescription = "Tambah Event")
            }
        }
    ) { padding ->

        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize()
        ) {

            // 🔍 SEARCH FIELD
            OutlinedTextField(
                value = searchDate,
                onValueChange = { searchDate = it },
                label = { Text("Cari berdasarkan tanggal (YYYY-MM-DD)") },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true
            )

            Spacer(modifier = Modifier.height(16.dp))

            // 📊 STAT CARD
            stats?.let { s ->
                Card(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(16.dp),
                    colors = CardDefaults.cardColors(
                        containerColor = MaterialTheme.colorScheme.primary
                    )
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(16.dp),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        SimpleStat("Total", s.total)
                        SimpleStat("Upcoming", s.upcoming)
                        SimpleStat("Ongoing", s.ongoing)
                        SimpleStat("Done", s.completed)
                    }
                }
            }

            Spacer(modifier = Modifier.height(16.dp))

            // 📃 EVENT LIST
            Box(modifier = Modifier.fillMaxSize()) {

                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    items(filteredEvents.size) { index ->
                        EventCard(
                            event = filteredEvents[index],
                            onEdit = { showEditDialog = filteredEvents[index] },
                            onDelete = { showDeleteDialog = filteredEvents[index] }
                        )
                    }

                    item { Spacer(modifier = Modifier.height(80.dp)) }
                }

                if (isLoading && filteredEvents.isEmpty()) {
                    CircularProgressIndicator(
                        modifier = Modifier.align(Alignment.Center)
                    )
                }
            }
        }
    }
    showEditDialog?.let { event ->
        EventDialog(
            event = event,
            onDismiss = { showEditDialog = null },
            onSave = { updatedEvent ->
                viewModel.updateEvent(event.id!!, updatedEvent) {
                    showEditDialog = null
                }
            }
        )
    }

    showDeleteDialog?.let { event ->
        AlertDialog(
            onDismissRequest = { showDeleteDialog = null },
            title = { Text("Hapus Event") },
            text = { Text("Yakin ingin menghapus \"${event.title}\"?") },
            confirmButton = {
                TextButton(
                    onClick = {
                        viewModel.deleteEvent(event.id!!) {
                            showDeleteDialog = null
                        }
                    },
                    colors = ButtonDefaults.textButtonColors(
                        contentColor = MaterialTheme.colorScheme.error
                    )
                ) {
                    Text("Hapus")
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = null }) {
                    Text("Batal")
                }
            }
        )
    }



    // ✅ DIALOG TAMBAH EVENT
    if (showCreateDialog) {
        EventDialog(
            onDismiss = { showCreateDialog = false },
            onSave = { newEvent ->
                viewModel.createEvent(newEvent) {
                    showCreateDialog = false
                }
            }
        )
    }
}

@Composable
fun SimpleStat(label: String, value: Int) {
    Column(
        modifier = Modifier.width(90.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = value.toString(),
            style = MaterialTheme.typography.headlineSmall,
            color = MaterialTheme.colorScheme.onPrimary
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onPrimary
        )
    }
}
