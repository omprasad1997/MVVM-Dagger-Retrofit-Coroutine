package com.example.mvvmdaggerretrofitcoroutine.retrofit

import com.example.mvvmdaggerretrofitcoroutine.models.Product
import retrofit2.Response
import retrofit2.http.GET

interface FakerAPI {

    @GET("products")
    suspend fun getProducts() : Response<List<Product>>
}