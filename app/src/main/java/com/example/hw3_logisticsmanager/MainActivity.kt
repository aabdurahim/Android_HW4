package com.example.hw3_logisticsmanager

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.hw3_logisticsmanager.data.AppDatabase
import com.example.hw3_logisticsmanager.data.DeliveryRepository
import com.example.hw3_logisticsmanager.data.remote.RetrofitProvider
import com.example.hw3_logisticsmanager.ui.LogisticsApp
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModel
import com.example.hw3_logisticsmanager.viewmodel.LogisticsViewModelFactory
import com.example.hw3_logisticsmanager.ui.theme.LogisticsTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = AppDatabase.getDatabase(applicationContext)
        val repository = DeliveryRepository(
            deliveryDao = database.deliveryDao(),
            customerApi = RetrofitProvider.customerApi
        )
        setContent {
            LogisticsTheme {
                val vm: LogisticsViewModel = viewModel(
                    factory = LogisticsViewModelFactory(repository)
                )
                LogisticsApp(viewModel = vm)
            }
        }
    }
}
