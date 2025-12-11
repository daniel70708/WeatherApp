package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Wind
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class WindDto(
    @SerialName(value = "deg")
    val degrees: Int,
    @SerialName(value = "gust")
    val gust: Double,
    @SerialName(value = "speed")
    val speed: Double
){
    fun toWind(): Wind {
        return Wind(
            degrees = degrees
        )
    }
}