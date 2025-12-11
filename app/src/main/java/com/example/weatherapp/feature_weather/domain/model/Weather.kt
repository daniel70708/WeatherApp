package com.example.weatherapp.feature_weather.domain.model

data class Weather(
    val description: String,
    val iconId: String,
    val weatherId: Int,
    val type: String
)
