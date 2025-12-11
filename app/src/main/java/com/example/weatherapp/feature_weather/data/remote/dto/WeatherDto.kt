package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Weather
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WeatherDto(
    @SerialName(value = "description")
    val description: String,
    @SerialName(value = "icon")
    val iconId: String,
    @SerialName(value = "id")
    val weatherId: Int,
    @SerialName(value = "main")
    val type: String
){
    fun toWeather(): Weather {
        return Weather(
            description = description,
            iconId = iconId,
            weatherId = weatherId,
            type = type
        )
    }
}