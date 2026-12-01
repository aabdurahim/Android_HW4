package com.example.hw3_logisticsmanager.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.hw3_logisticsmanager.data.DeliveryEntity
import com.example.hw3_logisticsmanager.data.DeliveryRepository
import com.example.hw3_logisticsmanager.data.remote.CustomerDto
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.util.UUID

class LogisticsViewModel(private val repository: DeliveryRepository) : ViewModel() {
    val deliveries: StateFlow<List<DeliveryEntity>> =
        repository.deliveries.stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5_000),
            emptyList()
        )

    private val _remoteState = MutableStateFlow<RemoteCustomersState>(RemoteCustomersState.Idle)
    val remoteState: StateFlow<RemoteCustomersState> = _remoteState.asStateFlow()

    private val _selectedDelivery = MutableStateFlow<DeliveryEntity?>(null)
    val selectedDelivery: StateFlow<DeliveryEntity?> = _selectedDelivery.asStateFlow()

    fun addDelivery(
        recipient: String,
        address: String,
        description: String,
        priority: String
    ) {
        viewModelScope.launch {
            val tracking = "LM-${UUID.randomUUID().toString().take(8).uppercase()}"
            repository.addDelivery(
                DeliveryEntity(
                    trackingNumber = tracking,
                    recipient = recipient.trim(),
                    address = address.trim(),
                    packageDescription = description.trim(),
                    priority = priority
                )
            )
        }
    }

    fun updateStatus(delivery: DeliveryEntity, status: String) {
        viewModelScope.launch { repository.updateDelivery(delivery.copy(status = status)) }
    }

    fun cancelDelivery(delivery: DeliveryEntity) {
        viewModelScope.launch { repository.updateDelivery(delivery.copy(status = "Cancelled")) }
    }

    fun deleteDelivery(delivery: DeliveryEntity) {
        viewModelScope.launch { repository.deleteDelivery(delivery) }
    }

    fun selectDelivery(id: Long) {
        viewModelScope.launch { _selectedDelivery.value = repository.getDelivery(id) }
    }

    fun loadRemoteCustomers() {
        viewModelScope.launch {
            _remoteState.value = RemoteCustomersState.Loading
            repository.fetchRemoteCustomers()
                .onSuccess { _remoteState.value = RemoteCustomersState.Success(it) }
                .onFailure {
                    _remoteState.value = RemoteCustomersState.Error(
                        it.localizedMessage ?: "Network request failed"
                    )
                }
        }
    }

    fun useCustomer(customer: CustomerDto, onCreated: () -> Unit) {
        addDelivery(
            recipient = customer.fullName,
            address = customer.address.fullAddress,
            description = "Customer order",
            priority = "Normal"
        )
        onCreated()
    }
}
