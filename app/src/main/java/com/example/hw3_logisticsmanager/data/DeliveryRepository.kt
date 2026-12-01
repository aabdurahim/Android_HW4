package com.example.hw3_logisticsmanager.data

import com.example.hw3_logisticsmanager.data.remote.CustomerApiService
import com.example.hw3_logisticsmanager.data.remote.CustomerDto
import kotlinx.coroutines.flow.Flow

class DeliveryRepository(
    private val deliveryDao: DeliveryDao,
    private val customerApi: CustomerApiService
) {
    val deliveries: Flow<List<DeliveryEntity>> = deliveryDao.observeAll()

    suspend fun addDelivery(delivery: DeliveryEntity) = deliveryDao.insert(delivery)
    suspend fun updateDelivery(delivery: DeliveryEntity) = deliveryDao.update(delivery)
    suspend fun deleteDelivery(delivery: DeliveryEntity) = deliveryDao.delete(delivery)
    suspend fun getDelivery(id: Long) = deliveryDao.findById(id)

    suspend fun fetchRemoteCustomers(): Result<List<CustomerDto>> = runCatching {
        customerApi.getCustomers(limit = 30).users
    }
}
