package com.example.retrofitkotlinlab.data.remote

import android.util.Log
import com.example.retrofitkotlinlab.network.RetrofitHelper
import com.example.retrofitkotlinlab.data.model.ProductResponse

class ProductRemoteDataSource {
     var productService: ProductService = RetrofitHelper.productService
     suspend fun getProducts(): ProductResponse {
         Log.i("myTAG", "getProducts:To repo ")
         Log.i("myTAG", "getProducts:To repo ")
         if (productService.getProducts().products!=null)Log.i("myTAG", "getProducts:${productService.getProducts().products}")
         else Log.i("myTAG", "getProducts:To repo 5")
         return productService.getProducts()
     }

}