package com.example.mvvmdaggerretrofitcoroutine.viewmodels

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmdaggerretrofitcoroutine.models.Product
import com.example.mvvmdaggerretrofitcoroutine.repository.ProductRepository
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor(private val repository: ProductRepository,
    private val randomise: Randomise) : ViewModel(){
    val productsLiveData: LiveData<List<Product>>
        get() = repository.products

    init {
        viewModelScope.launch {
            repository.getProducts()
        }
    }
}

class Randomise @Inject constructor(){
    fun doAction(){
        Log.d("MYTAG", "doAction: ")
    }
}