package com.example.hw3_logisticsmanager.data.remote

import com.google.gson.annotations.SerializedName

data class CustomerResponse(
    val users: List<CustomerDto>,
    val total: Int,
    val skip: Int,
    val limit: Int
)

data class CustomerDto(
    val id: Int,
    val firstName: String,
    val lastName: String,
    val email: String,
    val phone: String,
    val address: CustomerAddressDto
) {
    val fullName: String get() = "$firstName $lastName"
}

data class CustomerAddressDto(
    val address: String,
    val city: String,
    @SerializedName("state") val region: String?
) {
    val fullAddress: String
        get() = listOf(address, city, region).filterNotNull().filter { it.isNotBlank() }.joinToString(", ")
}
