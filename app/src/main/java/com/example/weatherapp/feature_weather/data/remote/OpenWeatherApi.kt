package com.example.weatherapp.feature_weather.data.remote

import android.graphics.Bitmap
import com.example.weatherapp.feature_weather.data.remote.dto.OpenWeatherDto
import retrofit2.http.GET
import retrofit2.http.Path

interface OpenWeatherApi {
    @GET(value = "/data/2.5/weather?lat={lat}&lon={lon}&appid={apiKey}&lang={lang}&units={unit}")
    suspend fun getCurrentWeather(
        @Path(value = "lat") latitude: Double,
        @Path(value = "lon") longitude: Double,
        @Path(value = "apiKey") apiKey: String,
        @Path(value = "lang") language: String,
        @Path(value = "unit") unit: String
    ): OpenWeatherDto

    @GET(value = "https://openweathermap.org/img/wn/{icon}@2x.png")
    suspend fun getWeatherIcon(
        @Path(value = "icon") icon: String
    ): Bitmap

    companion object {
        const val BASE_URL = "https://api.openweathermap.org/"
    }
}