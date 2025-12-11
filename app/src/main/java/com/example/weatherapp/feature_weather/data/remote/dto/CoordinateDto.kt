package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Coordinate
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable
@Serializable
data class CoordinateDto(
    @SerialName("lat")
    val latitude: Double,
    @SerialName(value = "lon")
    val longitude: Double
){
    fun toCoordinates(): Coordinate {
        return Coordinate(
            latitude = latitude,
            longitude = longitude
        )
    }
}