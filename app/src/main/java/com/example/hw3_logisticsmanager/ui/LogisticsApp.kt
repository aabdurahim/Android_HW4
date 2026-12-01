package com.example.hw3_logisticsmanager.ui

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.LocalShipping
import androidx.compose.material.icons.filled.People
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavType
import androidx.navigation.compose.*
import androidx.navigation.navArgument
import com.example.hw3_logisticsmanager.ui.screens.*
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel

@Composable
fun LogisticsApp(viewModel: LogisticsViewModel) {
    val nav = rememberNavController()
    val backStack = nav.currentBackStackEntryAsState()
    val route = backStack.value?.destination?.route

    Scaffold(
        bottomBar = {
            NavigationBar {
                NavigationBarItem(
                    selected = route == "dashboard",
                    onClick = { nav.navigate("dashboard") { launchSingleTop = true } },
                    icon = { Icon(Icons.Default.Dashboard, null) },
                    label = { Text("Overview") }
                )
                NavigationBarItem(
                    selected = route == "deliveries",
                    onClick = { nav.navigate("deliveries") { launchSingleTop = true } },
                    icon = { Icon(Icons.Default.LocalShipping, null) },
                    label = { Text("Deliveries") }
                )
                NavigationBarItem(
                    selected = route == "customers",
                    onClick = { nav.navigate("customers") { launchSingleTop = true } },
                    icon = { Icon(Icons.Default.People, null) },
                    label = { Text("API Customers") }
                )
                NavigationBarItem(
                    selected = route == "add",
                    onClick = { nav.navigate("add") },
                    icon = { Icon(Icons.Default.Add, null) },
                    label = { Text("Add") }
                )
            }
        }
    ) { padding ->
        NavHost(
            navController = nav,
            startDestination = "dashboard",
            modifier = Modifier.padding(padding)
        ) {
            composable("dashboard") { DashboardScreen(viewModel) }
            composable("deliveries") { DeliveriesScreen(viewModel, onOpen = { nav.navigate("details/$it") }) }
            composable("add") { AddDeliveryScreen(viewModel, onDone = { nav.navigate("deliveries") { popUpTo("add") { inclusive = true } } }) }
            composable("customers") { RemoteCustomersScreen(viewModel, onCustomerAdded = { nav.navigate("deliveries") }) }
            composable(
                "details/{deliveryId}",
                arguments = listOf(navArgument("deliveryId") { type = NavType.LongType })
            ) { entry ->
                val id = entry.arguments?.getLong("deliveryId") ?: 0L
                DeliveryDetailsScreen(viewModel, id, onBack = { nav.popBackStack() })
            }
        }
    }
}
