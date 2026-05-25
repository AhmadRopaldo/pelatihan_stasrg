package com.example.dashboard.network

import com.example.dashboard.model.SensorData
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET

interface ApiService {
    @GET("api/sensor")
    suspend fun getSensorData(): SensorData
}

object NetworkConfig {
    // Sesuaikan dengan IP laptop
    private const val BASE_URL = "http:// 10.20.112.50/"

    fun getService(): ApiService {
        return Retrofit.Builder()
            .baseUrl(BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(ApiService::class.java)
    }
}