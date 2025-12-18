package com.example.weatherapp.feature_weather.data.local.relations

import androidx.room.Embedded
import androidx.room.Relation
import com.example.weatherapp.feature_weather.data.local.entity.CoordinateEntity
import com.example.weatherapp.feature_weather.data.local.entity.MainTemperatureEntity
import com.example.weatherapp.feature_weather.data.local.entity.NaturalFeaturesEntity
import com.example.weatherapp.feature_weather.data.local.entity.OpenWeatherEntity
import com.example.weatherapp.feature_weather.data.local.entity.WeatherEntity
import com.example.weatherapp.feature_weather.domain.model.Clouds
import com.example.weatherapp.feature_weather.domain.model.Coordinate
import com.example.weatherapp.feature_weather.domain.model.MainTemperature
import com.example.weatherapp.feature_weather.domain.model.NaturalFeatures
import com.example.weatherapp.feature_weather.domain.model.OpenWeather
import com.example.weatherapp.feature_weather.domain.model.Rain
import com.example.weatherapp.feature_weather.domain.model.Snow
import com.example.weatherapp.feature_weather.domain.model.Weather
import com.example.weatherapp.feature_weather.domain.model.Wind

data class OpenWeatherWithCoordinateAndTemperatureAndNaturalFeaturesAndWeather(
    @Embedded
    val openWeather: OpenWeatherEntity,
    //with coordinates (one to one relationship)
    @Relation(
        parentColumn = "openWeatherId",
        entityColumn = "openWeatherIdFk"
    )
    val coordinates: CoordinateEntity,
    //with main temperature (one to one relationship)
    @Relation(
        parentColumn = "openWeatherId",
        entityColumn = "openWeatherIdFk"
    )
    val mainTemperature: MainTemperatureEntity,
    //with natural features (one to one relationship)
    @Relation(
        parentColumn = "openWeatherId",
        entityColumn = "openWeatherIdFk"
    )
    val naturalFeatures: NaturalFeaturesEntity,
    //with weather (one to many relationship)
    @Relation(
        parentColumn = "openWeatherId",
        entityColumn = "openWeatherIdFk"
    )
    val weather: List<WeatherEntity>
){
    fun toOpenWeather(): OpenWeather {
        return OpenWeather(
            clouds = Clouds(cloudPercent = openWeather.cloudPercent),
            coordinates = Coordinate(
                latitude = coordinates.latitude,
                longitude = coordinates.longitude
            ),
            timeCalculation = openWeather.timeCalculation,
            mainTemperature = MainTemperature(
                feelsLike = mainTemperature.feelsLike,
                humidity = mainTemperature.humidity,
                pressure = mainTemperature.pressure,
                temperature = mainTemperature.temperature,
                maxTemperature = mainTemperature.maxTemperature,
                minTemperature = mainTemperature.minTemperature
            ),
            cityName = openWeather.cityName,
            naturalFeatures = NaturalFeatures(
                country = naturalFeatures.country,
                sunrise = naturalFeatures.sunrise,
                sunset = naturalFeatures.sunset
            ),
            timeZone = openWeather.timeZone,
            weather = weather.map { weatherEntity ->
                Weather(
                    description = weatherEntity.description,
                    iconId = weatherEntity.iconPath,
                    type = weatherEntity.title
                )
            },
            wind = Wind(degrees = openWeather.windDegrees),
            rain = Rain(precipitation = openWeather.rain),
            snow = Snow(precipitation = openWeather.snow)
        )
    }
}
