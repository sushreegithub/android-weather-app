package com.demo.userdetailsapplication.domain.repository

import com.demo.userdetailsapplication.data.model.WeatherResponse
import com.demo.userdetailsapplication.ui.state.WeatherState

interface WeatherRepository {
    suspend fun getWeather(city: String): WeatherState<WeatherResponse>
}