package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Snow
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class SnowDto(
    @SerialName(value = "1h")
    val precipitation: Double
){
    fun toSnow(): Snow {
        return Snow(
            precipitation = precipitation
        )
    }
}
