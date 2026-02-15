package com.example.retrofitkotlinlab.data.repository

import android.content.Context
import android.util.Log
import com.example.retrofitkotlinlab.data.local.ProductLocalDataSource
import com.example.retrofitkotlinlab.data.model.Product
import com.example.retrofitkotlinlab.data.model.ProductResponse
import com.example.retrofitkotlinlab.data.remote.ProductRemoteDataSource
import kotlinx.coroutines.flow.Flow

class ProductRepo(context: Context) {
    val productRemoteDataSource: ProductRemoteDataSource = ProductRemoteDataSource()
    val productLocalDataSource: ProductLocalDataSource = ProductLocalDataSource(context)
    suspend fun getProduct(): ProductResponse {
        Log.i("myTAG", "getProduct: To activity")
        return productRemoteDataSource.getProducts()
    }
    suspend fun insertProdToFav(product: Product){
        Log.i("myTAG", "getProduct: To activity")
        return productLocalDataSource.insetProdToFav(product)
    }
    fun getFavFromDB(): Flow<List<Product>> {
        return productLocalDataSource.getFavFromDB()

    }
}