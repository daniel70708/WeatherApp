package com.example.weatherapp.feature_weather.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.weatherapp.feature_weather.data.local.entity.CoordinateEntity
import com.example.weatherapp.feature_weather.data.local.entity.MainTemperatureEntity
import com.example.weatherapp.feature_weather.data.local.entity.NaturalFeaturesEntity
import com.example.weatherapp.feature_weather.data.local.entity.OpenWeatherEntity
import com.example.weatherapp.feature_weather.data.local.entity.WeatherEntity

@Database(
    entities = [
        OpenWeatherEntity::class,
        CoordinateEntity::class,
        MainTemperatureEntity::class,
        NaturalFeaturesEntity::class,
        WeatherEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class OpenWeatherDatabase: RoomDatabase(){
    abstract fun openWeatherDao(): OpenWeatherDao
}