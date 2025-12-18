package com.example.weatherapp.feature_weather.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.weatherapp.feature_weather.data.local.entity.CoordinateEntity
import com.example.weatherapp.feature_weather.data.local.entity.MainTemperatureEntity
import com.example.weatherapp.feature_weather.data.local.entity.NaturalFeaturesEntity
import com.example.weatherapp.feature_weather.data.local.entity.OpenWeatherEntity
import com.example.weatherapp.feature_weather.data.local.entity.WeatherEntity
import com.example.weatherapp.feature_weather.data.local.relations.OpenWeatherWithCoordinateAndTemperatureAndNaturalFeaturesAndWeather
import com.example.weatherapp.feature_weather.domain.model.OpenWeather
import java.sql.Date

@Dao
interface OpenWeatherDao {
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertOpenWeather(openWeather: OpenWeatherEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCoordinate(coordinate: CoordinateEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMainTemperature(mainTemperature: MainTemperatureEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertNaturalFeatures(naturalFeatures: NaturalFeaturesEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeather(weather: WeatherEntity)

    @Transaction
    suspend fun insertOpenWeather(
        openWeather: OpenWeather,
        currentDate: Date
    ) {
        val openWeatherEntity = OpenWeatherEntity(
            currentDate = currentDate,
            cityName = openWeather.cityName,
            timeZone = openWeather.timeZone,
            timeCalculation = openWeather.timeCalculation,
            windDegrees = openWeather.wind.degrees,
            cloudPercent = openWeather.clouds.cloudPercent,
            rain = openWeather.rain?.precipitation ?: 0.0,
            snow = openWeather.snow?.precipitation ?: 0.0
        )
        val openWeatherId = insertOpenWeather(openWeatherEntity)
        val coordinateEntity = CoordinateEntity(
            latitude = openWeather.coordinates.latitude,
            longitude = openWeather.coordinates.longitude,
            openWeatherIdFk = openWeatherId
        )
        insertCoordinate(coordinateEntity)
        val mainTemperatureEntity = MainTemperatureEntity(
            feelsLike = openWeather.mainTemperature.feelsLike,
            humidity = openWeather.mainTemperature.humidity,
            pressure = openWeather.mainTemperature.pressure,
            temperature = openWeather.mainTemperature.temperature,
            maxTemperature = openWeather.mainTemperature.maxTemperature,
            minTemperature = openWeather.mainTemperature.minTemperature,
            openWeatherIdFk = openWeatherId
        )
        insertMainTemperature(mainTemperatureEntity)
        val naturalFeaturesEntity = NaturalFeaturesEntity(
            country = openWeather.naturalFeatures.country,
            sunrise = openWeather.naturalFeatures.sunrise,
            sunset = openWeather.naturalFeatures.sunset,
            openWeatherIdFk = openWeatherId
        )
        insertNaturalFeatures(naturalFeaturesEntity)
        val weatherEntity = openWeather.weather.map { weather ->
            WeatherEntity(
                title = weather.type,
                description = weather.description,
                iconPath = weather.iconId,
                openWeatherIdFk = openWeatherId
            )
        }
        weatherEntity.forEach { weatherEntity->
            insertWeather(weatherEntity)
        }
    }

    @Query("DELETE FROM OpenWeatherEntity WHERE currentDate = :currentDate")
    suspend fun deleteWeather(currentDate: Date)

    @Transaction
    @Query("SELECT * FROM OpenWeatherEntity WHERE currentDate = :currentDate")
    suspend fun getWeather(currentDate: Date): OpenWeatherWithCoordinateAndTemperatureAndNaturalFeaturesAndWeather
}