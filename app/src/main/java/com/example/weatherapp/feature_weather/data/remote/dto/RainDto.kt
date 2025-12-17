package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Rain
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class RainDto(
    @SerialName(value = "1h")
    val precipitation: Double
){
    fun toRain(): Rain {
        return Rain(
            precipitation = precipitation
        )
    }
}
