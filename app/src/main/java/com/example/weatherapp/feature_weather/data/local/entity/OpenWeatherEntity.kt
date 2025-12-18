package com.example.weatherapp.feature_weather.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey
import java.sql.Date

@Entity
data class OpenWeatherEntity(
    @PrimaryKey(autoGenerate = true)
    val openWeatherId: Long = 0,
    val currentDate: Date,
    val cityName: String,
    val timeZone: Int,
    val timeCalculation: Int,
    val windDegrees: Int,
    val cloudPercent: Int,
    val rain: Double,
    val snow: Double
)
