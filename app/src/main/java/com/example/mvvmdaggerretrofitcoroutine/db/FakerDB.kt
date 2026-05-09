package com.example.mvvmdaggerretrofitcoroutine.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.mvvmdaggerretrofitcoroutine.models.Product

@Database(entities = [Product::class], version = 1)
abstract class FakerDB : RoomDatabase(){

    abstract fun getFakeDao() : FakerDao

}