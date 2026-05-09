package com.example.mvvmdaggerretrofitcoroutine.viewmodels

import androidx.lifecycle.LiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.mvvmdaggerretrofitcoroutine.models.Product
import com.example.mvvmdaggerretrofitcoroutine.repository.ProductRepository
import kotlinx.coroutines.launch

class MainViewModel (private val repository: ProductRepository) : ViewModel(){
    val productsLiveData: LiveData<List<Product>>
        get() = repository.products

    init {
        viewModelScope.launch {
            repository.getProducts()
        }
    }
}