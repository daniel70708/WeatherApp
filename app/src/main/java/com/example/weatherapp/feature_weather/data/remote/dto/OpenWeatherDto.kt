package com.example.weatherapp.feature_weather.data.remote.dto

import com.example.weatherapp.feature_weather.domain.model.OpenWeather
import com.example.weatherapp.feature_weather.domain.model.Rain
import kotlinx.serialization.SerialName
import kotlinx.serialization.Serializable

@Serializable
data class OpenWeatherDto(
    @SerialName(value = "base")
    val internalParameter: String,
    @SerialName(value = "clouds")
    val clouds: CloudsDto,
    @SerialName(value = "cod")
    val responseCode: Int,
    @SerialName(value = "coord")
    val coordinates: CoordinateDto,
    @SerialName(value = "dt")
    val timeCalculation: Int,
    @SerialName(value = "id")
    val cityId: Int,
    @SerialName(value = "main")
    val mainTemperature: MainTemperatureDto,
    @SerialName(value = "name")
    val cityName: String,
    @SerialName(value = "sys")
    val naturalFeatures: NaturalFeaturesDto,
    @SerialName(value = "timezone")
    val timeZone: Int,
    @SerialName(value = "visibility")
    val visibility: Int,
    @SerialName(value = "weather")
    val weather: List<WeatherDto>,
    @SerialName(value = "wind")
    val wind: WindDto,
    @SerialName(value = "rain")
    val rain: RainDto?,
    @SerialName(value = "snow")
    val snow: SnowDto?
){
    fun toOpenWeather(): OpenWeather {
        return OpenWeather(
            clouds = clouds.toClouds(),
            coordinates = coordinates.toCoordinates(),
            timeCalculation = timeCalculation,
            mainTemperature = mainTemperature.toMainTemperature(),
            cityName = cityName,
            naturalFeatures = naturalFeatures.toNaturalFeatures(),
            timeZone = timeZone,
            weather = weather.map { it.toWeather() },
            wind = wind.toWind(),
            rain = rain?.toRain(),
            snow = snow?.toSnow()
        )
    }
}