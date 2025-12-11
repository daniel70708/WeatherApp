package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.Clouds
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class CloudsDto(
    @SerialName(value = "all")
    val cloudPercent: Int
){
    fun toClouds(): Clouds {
        return Clouds(
            cloudPercent = cloudPercent
        )
    }
}