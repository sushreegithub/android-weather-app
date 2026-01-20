package com.demo.userdetailsapplication.domain.usecase

import com.demo.userdetailsapplication.data.model.WeatherResponse
import com.demo.userdetailsapplication.domain.repository.WeatherRepository
import com.demo.userdetailsapplication.ui.state.WeatherState

class GetWeatherUseCase(private val repository: WeatherRepository) {
    suspend operator fun invoke(city: String): WeatherState<WeatherResponse> {
        if (city.isBlank()) {
            return WeatherState.Error("City cannot be empty")
        }
        return repository.getWeather(city)
    }
}