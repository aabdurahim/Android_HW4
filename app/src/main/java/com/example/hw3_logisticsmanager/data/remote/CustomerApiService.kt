package com.example.hw3_logisticsmanager.data.remote

import retrofit2.http.GET
import retrofit2.http.Query

interface CustomerApiService {
    @GET("users")
    suspend fun getCustomers(@Query("limit") limit: Int = 30): CustomerResponse
}
