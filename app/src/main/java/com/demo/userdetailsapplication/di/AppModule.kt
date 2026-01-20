package com.demo.userdetailsapplication.di

import com.demo.userdetailsapplication.data.repository.WeatherRepositoryImpl
import com.demo.userdetailsapplication.domain.repository.WeatherRepository
import com.demo.userdetailsapplication.domain.usecase.GetWeatherUseCase
import com.demo.userdetailsapplication.ui.WeatherViewModel
import com.demo.userdetailsapplication.utils.NetworkConnectivityObserver
import org.koin.android.ext.koin.androidContext
import org.koin.androidx.viewmodel.dsl.viewModel
import org.koin.dsl.module

val appModule = module {
    single<WeatherRepository> { WeatherRepositoryImpl(get()) }

    single { GetWeatherUseCase(get()) }
    single { NetworkConnectivityObserver(androidContext()) }

    viewModel { WeatherViewModel(get(),get()) }
}
