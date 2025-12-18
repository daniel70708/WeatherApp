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
data class WeatherEntity(
    @PrimaryKey(autoGenerate = true)
    val weatherId: Long = 0,
    val title: String,
    val description: String,
    val iconPath: String,
    val openWeatherIdFk: Long
)
