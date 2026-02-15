package com.example.retrofitkotlinlab.data.local

import android.content.Context
import com.example.retrofitkotlinlab.data.model.Product
import com.example.retrofitkotlinlab.data.remote.ProductService
import com.example.retrofitkotlinlab.database.DataBase
import kotlinx.coroutines.flow.Flow

class ProductLocalDataSource(ctx:Context) {
    var prodDAO=DataBase.getInstance(ctx).getProdDao()
    suspend fun insetProdToFav(product: Product){
        prodDAO.insert(product)
    }
    fun getFavFromDB(): Flow<List<Product>> {
        return prodDAO.getAllFav()

    }
}