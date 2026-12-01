package com.example.hw3_logisticsmanager.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "deliveries")
data class DeliveryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val trackingNumber: String,
    val recipient: String,
    val address: String,
    val packageDescription: String,
    val priority: String,
    val status: String = "Pending",
    val createdAt: Long = System.currentTimeMillis()
)
