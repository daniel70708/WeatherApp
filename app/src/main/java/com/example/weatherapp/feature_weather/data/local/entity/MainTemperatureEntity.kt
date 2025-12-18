package com.example.weatherapp.feature_weather.data.local.entity

import androidx.room.Entity
import androidx.room.ForeignKey
import androidx.room.ForeignKey.Companion.CASCADE
import androidx.room.PrimaryKey

@Entity(
    foreignKeys = [
        ForeignKey(
            entity = OpenWeatherEntity::class,
            parentColumns = ["openWeatherId"],
            childColumns = ["openWeatherIdFk"],
            onDelete = CASCADE
        )
    ]
)
data class MainTemperatureEntity(
    @PrimaryKey(autoGenerate = true)
    val mainTemperatureId: Long = 0,
    val feelsLike: Double,
    val humidity: Int,
    val pressure: Int,
    val temperature: Double,
    val maxTemperature: Double,
    val minTemperature: Double,
    val openWeatherIdFk: Long
)
