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
data class CoordinateEntity(
    @PrimaryKey(autoGenerate = true)
    val coordinateId: Long = 0,
    val latitude: Double,
    val longitude: Double,
    val openWeatherIdFk: Long
)
