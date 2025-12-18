package com.example.weatherapp.feature_weather.domain.repository

import android.graphics.Bitmap
import com.example.weatherapp.core.util.Resource
import com.example.weatherapp.feature_weather.data.remote.dto.OpenWeatherDto
import kotlinx.coroutines.flow.Flow

interface OpenWeatherRepository {
    suspend fun getWeather(
        latitude: Double,
        longitude: Double,
        apiKey: String,
        language: String = "es",
        unit: String = "metric"
    ): Flow<Resource<OpenWeatherDto>>
    suspend fun getIcon(icon: String): Flow<Resource<Bitmap>>
}