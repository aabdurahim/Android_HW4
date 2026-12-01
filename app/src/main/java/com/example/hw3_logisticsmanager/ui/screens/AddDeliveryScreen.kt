package com.example.hw3_logisticsmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel

@Composable
fun AddDeliveryScreen(viewModel: LogisticsViewModel, onDone: () -> Unit) {
    var recipient by remember { mutableStateOf("") }
    var address by remember { mutableStateOf("") }
    var description by remember { mutableStateOf("") }
    var priority by remember { mutableStateOf("Normal") }
    var error by remember { mutableStateOf<String?>(null) }

    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text("Create delivery", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(recipient, { recipient = it; error = null },
            Modifier.fillMaxWidth(), label = { Text("Recipient name") }, singleLine = true)
        OutlinedTextField(address, { address = it; error = null },
            Modifier.fillMaxWidth(), label = { Text("Delivery address") })
        OutlinedTextField(description, { description = it },
            Modifier.fillMaxWidth(), label = { Text("Package description") })
        Text("Priority", style = MaterialTheme.typography.titleMedium)
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            listOf("Low", "Normal", "High").forEach {
                FilterChip(selected = priority == it, onClick = { priority = it }, label = { Text(it) })
            }
        }
        error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        Button(
            onClick = {
                if (recipient.isBlank() || address.isBlank() || description.isBlank()) {
                    error = "Please complete all fields."
                } else {
                    viewModel.addDelivery(recipient, address, description, priority)
                    onDone()
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) { Text("Save delivery") }
    }
}
