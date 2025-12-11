package com.example.weatherapp.feature_weather.domain.model

data class MainTemperature(
    val feelsLike: Double,
    val humidity: Int,
    val pressure: Int,
    val temperature: Double,
    val maxTemperature: Double,
    val minTemperature: Double
)
