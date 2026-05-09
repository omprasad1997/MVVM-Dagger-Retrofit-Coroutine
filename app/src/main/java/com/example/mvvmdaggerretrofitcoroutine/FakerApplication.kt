package com.example.mvvmdaggerretrofitcoroutine

import android.app.Application
import com.example.mvvmdaggerretrofitcoroutine.di.ApplicationComponent
import com.example.mvvmdaggerretrofitcoroutine.di.DaggerApplicationComponent

class FakerApplication : Application() {

    lateinit var applicationComponent: ApplicationComponent

    override fun onCreate() {
        super.onCreate()

        applicationComponent = DaggerApplicationComponent.factory().create(this)
    }
}