package com.example.mvvmdaggerretrofitcoroutine.di

import com.example.mvvmdaggerretrofitcoroutine.MainActivity
import dagger.Component
import javax.inject.Singleton

@Singleton
@Component(modules = [NetworkModule::class])
interface ApplicationComponent {
    fun inject(activity: MainActivity)
}