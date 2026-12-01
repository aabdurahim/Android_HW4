package com.example.hw3_logisticsmanager.ui.screens

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw3_logisticsmanager.data.DeliveryEntity
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel

@Composable
fun DeliveriesScreen(viewModel: LogisticsViewModel, onOpen: (Long) -> Unit) {
    val deliveries by viewModel.deliveries.collectAsState()
    var query by remember { mutableStateOf("") }
    var status by remember { mutableStateOf("All") }
    val statuses = listOf("All", "Pending", "In Transit", "Delivered", "Cancelled")
    val filtered = deliveries.filter {
        (status == "All" || it.status == status) &&
            listOf(it.recipient, it.trackingNumber, it.address)
                .any { field -> field.contains(query, ignoreCase = true) }
    }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("Deliveries", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = query, onValueChange = { query = it },
            modifier = Modifier.fillMaxWidth().padding(top = 12.dp),
            label = { Text("Search recipient, tracking number or address") },
            singleLine = true
        )
        ScrollableTabRow(selectedTabIndex = statuses.indexOf(status), modifier = Modifier.padding(top = 8.dp)) {
            statuses.forEach { item ->
                Tab(selected = status == item, onClick = { status = item }, text = { Text(item) })
            }
        }
        if (filtered.isEmpty()) {
            Text("No deliveries found.", modifier = Modifier.padding(20.dp))
        } else {
            LazyColumn(
                contentPadding = PaddingValues(vertical = 12.dp),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                items(filtered, key = { it.id }) { delivery ->
                    DeliveryCard(delivery = delivery, onClick = { onOpen(delivery.id) })
                }
            }
        }
    }
}

@Composable
fun DeliveryCard(delivery: DeliveryEntity, onClick: () -> Unit) {
    Card(Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Column(Modifier.padding(16.dp)) {
            Row(horizontalArrangement = Arrangement.SpaceBetween, modifier = Modifier.fillMaxWidth()) {
                Text(delivery.recipient, style = MaterialTheme.typography.titleMedium)
                StatusChip(delivery.status)
            }
            Text(delivery.trackingNumber, color = MaterialTheme.colorScheme.primary,
                style = MaterialTheme.typography.labelMedium)
            Text(delivery.address, modifier = Modifier.padding(top = 5.dp))
            Text("Priority: ${delivery.priority}", style = MaterialTheme.typography.labelMedium,
                modifier = Modifier.padding(top = 5.dp))
        }
    }
}

@Composable
fun StatusChip(status: String) {
    SuggestionChip(onClick = {}, label = { Text(status) })
}
