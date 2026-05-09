package com.example.mvvmdaggerretrofitcoroutine.di

import android.content.Context
import androidx.room.Room
import com.example.mvvmdaggerretrofitcoroutine.db.FakerDB
import dagger.Module
import dagger.Provides
import javax.inject.Singleton

@Module
class DatabaseModule {

    @Singleton
    @Provides
    fun provideFakerDB(context : Context) : FakerDB {
        return Room.databaseBuilder(context, FakerDB::class.java, "FakerDB").build()
    }
}