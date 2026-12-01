package com.example.hw3_logisticsmanager.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.hw3_logisticsmanager.data.remote.CustomerDto
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel
import com.example.hw3_logisticsmanager.viewmodel.RemoteCustomersState

@Composable
fun RemoteCustomersScreen(
    viewModel: LogisticsViewModel,
    onCustomerAdded: () -> Unit
) {
    val state by viewModel.remoteState.collectAsState()
    LaunchedEffect(Unit) { viewModel.loadRemoteCustomers() }

    Column(Modifier.fillMaxSize().padding(16.dp)) {
        Text("API Customers", style = MaterialTheme.typography.headlineMedium)
        Text(
            "Customer directory loaded from DummyJSON REST API using Retrofit.",
            color = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.padding(top = 4.dp, bottom = 12.dp)
        )
        when (val current = state) {
            RemoteCustomersState.Idle, RemoteCustomersState.Loading -> {
                Box(Modifier.fillMaxSize(), contentAlignment = androidx.compose.ui.Alignment.Center) {
                    Column(horizontalAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                        CircularProgressIndicator()
                        Text("Loading customers…", modifier = Modifier.padding(top = 10.dp))
                    }
                }
            }
            is RemoteCustomersState.Error -> {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Text("Unable to load customers", style = MaterialTheme.typography.titleLarge)
                    Text(current.message, color = MaterialTheme.colorScheme.error)
                    Button(onClick = viewModel::loadRemoteCustomers) { Text("Retry") }
                }
            }
            is RemoteCustomersState.Success -> {
                Text("Received: ${current.customers.size} customers",
                    style = MaterialTheme.typography.labelLarge)
                LazyColumn(
                    contentPadding = PaddingValues(vertical = 10.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    items(current.customers, key = { it.id }) { customer ->
                        CustomerCard(customer) {
                            viewModel.useCustomer(customer, onCustomerAdded)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomerCard(customer: CustomerDto, onImport: () -> Unit) {
    Card(Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp), verticalArrangement = Arrangement.spacedBy(5.dp)) {
            Text(customer.fullName, style = MaterialTheme.typography.titleMedium)
            Text(customer.email, style = MaterialTheme.typography.bodyMedium)
            Text(customer.phone, style = MaterialTheme.typography.bodyMedium)
            Text(customer.address.fullAddress, style = MaterialTheme.typography.bodySmall)
            Button(onClick = onImport, modifier = Modifier.fillMaxWidth()) {
                Text("Create delivery for this customer")
            }
        }
    }
}
