package com.example.retrofitkotlinlab.presentation

import android.app.Application
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.State
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.retrofitkotlinlab.data.model.Product
import com.example.retrofitkotlinlab.data.repository.ProductRepo
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class ProductViewModel(var app:Application): AndroidViewModel(app){
     var productRepo=ProductRepo(app)
     private val _allProducts:MutableState<List<Product>> = mutableStateOf(emptyList())
     private val _allFavProducts= MutableStateFlow<List<Product>>(emptyList())
     val allFavProducts:StateFlow<List<Product>> =_allFavProducts
     val allProducts: State<List<Product>>
        get() = _allProducts
    private var _error:MutableLiveData<String> = MutableLiveData()
    val error: LiveData<String>
        get() = _error
    init {
        getProducts()
        getFav()
    }
    private fun getProducts(){
        viewModelScope.launch{
            _allProducts.value=productRepo.getProduct().products
        }

    }
    fun insertToFav(product: Product){
        viewModelScope.launch{
            productRepo.insertProdToFav(product)
        }

    }
    fun getFav(){
        viewModelScope.launch {
            productRepo.getFavFromDB().collect{
                    item->_allFavProducts.value=item
            }
        }

    }


}