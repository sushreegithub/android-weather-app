package com.demo.userdetailsapplication.data.api

import com.demo.userdetailsapplication.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {
    @GET("current.json")
    suspend fun getCurrentWeather(
        @Query("key") apiKey: String = "API_KEY_HERE",
        @Query("q") city: String
    ): WeatherResponse
}