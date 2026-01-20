package com.demo.userdetailsapplication.ui.state

sealed class WeatherState<out T> {
    object Loading : WeatherState<Nothing>()
    data class Success<out T>(val data: T) : WeatherState<T>()
    data class Error(val message: String) : WeatherState<Nothing>()
}