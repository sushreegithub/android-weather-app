package com.demo.userdetailsapplication.ui

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.demo.userdetailsapplication.data.model.WeatherResponse
import com.demo.userdetailsapplication.domain.usecase.GetWeatherUseCase
import com.demo.userdetailsapplication.ui.state.WeatherState
import com.demo.userdetailsapplication.utils.NetworkConnectivityObserver
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.async
import kotlinx.coroutines.awaitAll
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel(
    private val getWeatherUseCase: GetWeatherUseCase,
    private val networkObserver: NetworkConnectivityObserver
) : ViewModel() {
    private val _weatherState =
        MutableStateFlow<WeatherState<List<WeatherResponse>>>(WeatherState.Loading)
    val weatherState: StateFlow<WeatherState<List<WeatherResponse>>> = _weatherState

    init {
        // Observe network and auto-refresh
        viewModelScope.launch {
            networkObserver.isConnected.collect { connected ->
                if (connected) {
                    loadWeather()  // auto-refresh when network is back
                }
            }
        }
    }

    fun loadWeather() {
        viewModelScope.launch {
            if (!networkObserver.isConnected.value) {
                _weatherState.value = WeatherState.Error("No internet connection")
                return@launch
            }

            try {
                _weatherState.value = WeatherState.Loading
                //asynchronously
                val asyncCities = listOf("Delhi", "Mumbai", "Pune", "Chennai", "Kolkata")
                val asyncResults = asyncCities.map { city ->
                    async(Dispatchers.IO) {
                        (getWeatherUseCase(city) as? WeatherState.Success)?.data
                    }
                }.awaitAll().filterNotNull()
                _weatherState.value = WeatherState.Success(asyncResults)

                delay(4000)
                _weatherState.value = WeatherState.Loading
                //synchronously
                val syncCities = listOf("Hyderabad", "Ahmedabad", "Jaipur", "Bangalore", "Surat")
                val syncResults = mutableListOf<WeatherResponse>()
                for (city in syncCities) {
                    val result = getWeatherUseCase(city)
                    if (result is WeatherState.Success) {
                        syncResults.add(result.data)
                    }
                }
                _weatherState.value = WeatherState.Success(syncResults.toList())
            } catch (e: Exception) {
                _weatherState.value = WeatherState.Error(e.message ?: "Unknown error")
            }
        }
    }
}