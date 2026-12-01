package com.example.hw3_logisticsmanager.viewmodel

import com.example.hw3_logisticsmanager.data.remote.CustomerDto

sealed interface RemoteCustomersState {
    data object Idle : RemoteCustomersState
    data object Loading : RemoteCustomersState
    data class Success(val customers: List<CustomerDto>) : RemoteCustomersState
    data class Error(val message: String) : RemoteCustomersState
}
