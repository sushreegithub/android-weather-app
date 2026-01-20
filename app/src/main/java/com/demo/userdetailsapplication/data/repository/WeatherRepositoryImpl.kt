package com.demo.userdetailsapplication.data.repository

import com.demo.userdetailsapplication.data.api.ApiService
import com.demo.userdetailsapplication.data.model.WeatherResponse
import com.demo.userdetailsapplication.domain.repository.WeatherRepository
import com.demo.userdetailsapplication.ui.state.WeatherState

class WeatherRepositoryImpl(private val api: ApiService) : WeatherRepository {
    override suspend fun getWeather(city: String): WeatherState<WeatherResponse> {
        return try {
            val response = api.getCurrentWeather(city = city)
            WeatherState.Success(response)
        } catch (e: Exception) {
            WeatherState.Error(e.message ?: "Unknown Error")
        }
    }
}