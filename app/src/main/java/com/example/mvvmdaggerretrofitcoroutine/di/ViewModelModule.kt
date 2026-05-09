package com.example.mvvmdaggerretrofitcoroutine.di

import androidx.lifecycle.ViewModel
import com.example.mvvmdaggerretrofitcoroutine.viewmodels.MainViewModel
import com.example.mvvmdaggerretrofitcoroutine.viewmodels.MainViewModel2
import dagger.Binds
import dagger.Module
import dagger.multibindings.ClassKey
import dagger.multibindings.IntoMap

@Module
abstract class ViewModelModule {
    @Binds
    @ClassKey(MainViewModel::class)
    @IntoMap
    abstract fun getMainViewModel(mainViewModel: MainViewModel): ViewModel

    @Binds
    @ClassKey(MainViewModel2::class)
    @IntoMap
    abstract fun getMainViewMode2(mainViewModel2: MainViewModel2): ViewModel

}