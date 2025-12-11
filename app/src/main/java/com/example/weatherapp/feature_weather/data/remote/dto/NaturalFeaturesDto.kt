package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.NaturalFeatures
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class NaturalFeaturesDto(
    @SerialName(value = "country")
    val country: String,
    @SerialName(value = "sunrise")
    val sunrise: Int,
    @SerialName(value = "sunset")
    val sunset: Int
){
    fun toNaturalFeatures(): NaturalFeatures {
        return NaturalFeatures(
            country = country,
            sunrise = sunrise,
            sunset = sunset
        )
    }
}