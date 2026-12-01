package com.example.hw3_logisticsmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel

@Composable
fun DashboardScreen(viewModel: LogisticsViewModel) {
    val deliveries by viewModel.deliveries.collectAsState()
    val pending = deliveries.count { it.status == "Pending" }
    val transit = deliveries.count { it.status == "In Transit" }
    val delivered = deliveries.count { it.status == "Delivered" }

    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(20.dp),
        verticalArrangement = Arrangement.spacedBy(16.dp)
    ) {
        item {
            Text("Logistics Manager", style = MaterialTheme.typography.headlineMedium)
            Text("Delivery operations overview", color = MaterialTheme.colorScheme.onSurfaceVariant)
        }
        item {
            Card(colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary)) {
                Column(Modifier.padding(20.dp)) {
                    Text("TOTAL DELIVERIES", color = MaterialTheme.colorScheme.onPrimary)
                    Text("${deliveries.size}", style = MaterialTheme.typography.displayMedium,
                        color = MaterialTheme.colorScheme.onPrimary)
                    Text("All delivery records", color = MaterialTheme.colorScheme.onPrimary)
                }
            }
        }
        item { Text("Status summary", style = MaterialTheme.typography.titleLarge) }
        item {
            Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                StatCard("Pending", pending, Modifier.weight(1f))
                StatCard("In transit", transit, Modifier.weight(1f))
            }
        }
        item { StatCard("Delivered", delivered, Modifier.fillMaxWidth()) }
        item {
            Text("Quick information", style = MaterialTheme.typography.titleLarge)
            Text(
                "Manage local deliveries in the Deliveries tab. Open API Customers to load customer records from the remote REST service.",
                modifier = Modifier.padding(top = 6.dp),
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }
    }
}

@Composable
private fun StatCard(label: String, value: Int, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Column(Modifier.padding(16.dp)) {
            Text(label, style = MaterialTheme.typography.labelLarge)
            Text("$value", style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.primary)
        }
    }
}
