package com.example.retrofitkotlinlab.data.remote

import com.example.retrofitkotlinlab.data.model.ProductResponse
import retrofit2.http.GET

interface ProductService {

   @GET("products")
   suspend fun getProducts(): ProductResponse

}