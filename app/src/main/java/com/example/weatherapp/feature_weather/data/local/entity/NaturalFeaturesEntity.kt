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
data class NaturalFeaturesEntity(
    @PrimaryKey(autoGenerate = true)
    val naturalFeatureId: Long = 0,
    val country: String,
    val sunrise: Int,
    val sunset: Int,
    val openWeatherIdFk: Long
)
