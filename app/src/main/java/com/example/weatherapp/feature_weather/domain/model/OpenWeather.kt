package com.example.weatherapp.feature_weather.domain.model

data class OpenWeather(
    val clouds: Clouds,
    val coordinates: Coordinate,
    val timeCalculation: Int,
    val mainTemperature: MainTemperature,
    val cityName: String,
    val naturalFeatures: NaturalFeatures,
    val timeZone: Int,
    val weather: List<Weather>,
    val wind: Wind,
    val rain: Rain?,
    val snow: Snow?
)