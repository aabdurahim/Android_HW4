package com.example.hw3_logisticsmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel

@Composable
fun DeliveryDetailsScreen(
    viewModel: LogisticsViewModel,
    deliveryId: Long,
    onBack: () -> Unit
) {
    val deliveries by viewModel.deliveries.collectAsState()
    val delivery = deliveries.firstOrNull { it.id == deliveryId }

    Column(
        Modifier.fillMaxSize().padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        TextButton(onClick = onBack) { Text("← Back to deliveries") }
        if (delivery == null) {
            Text("Delivery not found.")
        } else {
            Text("Delivery details", style = MaterialTheme.typography.headlineMedium)
            Text(delivery.recipient, style = MaterialTheme.typography.titleLarge)
            DetailLine("Tracking number", delivery.trackingNumber)
            DetailLine("Address", delivery.address)
            DetailLine("Package", delivery.packageDescription)
            DetailLine("Priority", delivery.priority)
            DetailLine("Current status", delivery.status)
            Text("Update status", style = MaterialTheme.typography.titleMedium)
            listOf("Pending", "In Transit", "Delivered").forEach { next ->
                OutlinedButton(
                    onClick = { viewModel.updateStatus(delivery, next) },
                    modifier = Modifier.fillMaxWidth(),
                    enabled = delivery.status != next && delivery.status != "Cancelled"
                ) { Text("Mark as $next") }
            }
            OutlinedButton(
                onClick = { viewModel.cancelDelivery(delivery) },
                modifier = Modifier.fillMaxWidth(),
                enabled = delivery.status == "Pending" || delivery.status == "In Transit"
            ) { Text("Cancel delivery") }
            TextButton(
                onClick = { viewModel.deleteDelivery(delivery); onBack() },
                modifier = Modifier.fillMaxWidth()
            ) { Text("Delete record", color = MaterialTheme.colorScheme.error) }
        }
    }
}

@Composable
private fun DetailLine(label: String, value: String) {
    Column {
        Text(label, style = MaterialTheme.typography.labelMedium,
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(value, style = MaterialTheme.typography.bodyLarge)
    }
}
