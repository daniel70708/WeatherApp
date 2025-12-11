package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.MainTemperature
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class MainTemperatureDto(
    @SerialName(value = "feels_like")
    val feelsLike: Double,
    @SerialName(value = "grnd_level")
    val pressureGroundLevel: Int,
    @SerialName(value = "humidity")
    val humidity: Int,
    @SerialName(value = "pressure")
    val pressure: Int,
    @SerialName(value = "sea_level")
    val pressureSeaLevel: Int,
    @SerialName(value = "temp")
    val temperature: Double,
    @SerialName(value = "temp_max")
    val maxTemperature: Double,
    @SerialName(value = "temp_min")
    val minTemperature: Double
){
    fun toMainTemperature(): MainTemperature {
        return MainTemperature(
            feelsLike = feelsLike,
            humidity = humidity,
            pressure = pressure,
            temperature = temperature,
            maxTemperature = maxTemperature,
            minTemperature = minTemperature
        )
    }
}