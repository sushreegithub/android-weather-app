package com.demo.userdetailsapplication.ui

import com.demo.userdetailsapplication.data.model.Condition
import com.demo.userdetailsapplication.data.model.Current
import com.demo.userdetailsapplication.data.model.Location
import com.demo.userdetailsapplication.data.model.WeatherResponse
import com.demo.userdetailsapplication.domain.usecase.GetWeatherUseCase
import com.demo.userdetailsapplication.ui.state.WeatherState
import com.demo.userdetailsapplication.utils.NetworkConnectivityObserver
import io.mockk.coEvery
import io.mockk.every
import io.mockk.mockk
import junit.framework.TestCase.assertEquals
import junit.framework.TestCase.assertTrue
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.toList
import kotlinx.coroutines.launch
import kotlinx.coroutines.test.advanceTimeBy
import kotlinx.coroutines.test.runTest
import org.junit.Before
import org.junit.Rule
import org.junit.Test

class WeatherViewModelTest {
    private lateinit var getWeatherUseCase: GetWeatherUseCase
    private lateinit var networkObserver: NetworkConnectivityObserver
    private lateinit var viewModel: WeatherViewModel

    @Before
    fun setup() {
        getWeatherUseCase = mockk()
        networkObserver = mockk(relaxed = true)
        every { networkObserver.isConnected } returns MutableStateFlow(true)

        viewModel = WeatherViewModel(getWeatherUseCase, networkObserver)
    }

    @Test
    fun loadWeather_returns_success() = runTest {
        val weatherResponse = WeatherResponse(
            Current(0, Condition(0,"","Sunny"),0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0,0,"",0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0.0,0,"",0.0,0.0,0.0,0.0), Location("Visakhapatnam", 17.4, "2025-11-26 16:57", 0, 17.0, "Visakhapatnam", "Asia/Kolkata", "1764156445"))
        coEvery { getWeatherUseCase("Visakhapatnam") } returns WeatherState.Success(weatherResponse)
        viewModel.loadWeather()
        val states = mutableListOf<WeatherState<List<WeatherResponse>>>()
        val job = launch {
            viewModel.weatherState.toList(states)
        }
        val lastState = states.last()
        assertTrue(lastState is WeatherState.Success)
        assertEquals(5, (lastState as WeatherState.Success).data.size)

        job.cancel()
    }

    @Test
    fun loadWeather_returns_error() = runTest {
        every { networkObserver.isConnected } returns MutableStateFlow(false)
        viewModel.loadWeather()
        val state = viewModel.weatherState.value
        assertTrue(state is WeatherState.Error)
        assertEquals("No internet connection", (state as WeatherState.Error).message)
    }
}