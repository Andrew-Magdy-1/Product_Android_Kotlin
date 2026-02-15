package com.example.retrofitkotlinlab.network

import com.example.retrofitkotlinlab.data.remote.ProductService
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

object RetrofitHelper {
val ret: Retrofit = Retrofit.Builder()
    .baseUrl("https://dummyjson.com/").addConverterFactory(GsonConverterFactory.create())
    .build()
   val productService: ProductService = ret.create(ProductService::class.java)
}