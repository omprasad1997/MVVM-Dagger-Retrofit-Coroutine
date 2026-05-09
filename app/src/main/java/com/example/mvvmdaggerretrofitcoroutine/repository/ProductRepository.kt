package com.example.mvvmdaggerretrofitcoroutine.repository

import androidx.lifecycle.MutableLiveData
import com.example.mvvmdaggerretrofitcoroutine.models.Product
import com.example.mvvmdaggerretrofitcoroutine.retrofit.FakerAPI
import javax.inject.Inject

class ProductRepository @Inject constructor(private val fakerAPI: FakerAPI)  {

    private val _products = MutableLiveData<List<Product>>()
    val products: MutableLiveData<List<Product>>
        get() = _products

    suspend fun getProducts(){
        val result = fakerAPI.getProducts()
        if(result.isSuccessful && result.body() != null){
            _products.postValue(result.body())
        }
    }
}