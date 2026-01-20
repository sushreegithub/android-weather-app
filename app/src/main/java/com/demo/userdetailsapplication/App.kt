package com.demo.userdetailsapplication

import android.app.Application
import com.demo.userdetailsapplication.di.appModule
import com.demo.userdetailsapplication.di.networkModule
import org.koin.android.ext.koin.androidContext
import org.koin.core.context.GlobalContext.startKoin

class App : Application() {
    override fun onCreate() {
        super.onCreate()

        startKoin {
            androidContext(this@App)
            modules(networkModule, appModule)
        }
    }
}

