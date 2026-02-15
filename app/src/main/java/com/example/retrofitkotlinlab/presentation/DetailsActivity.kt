package com.example.retrofitkotlinlab.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavController
import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.retrofitkotlinlab.data.model.Product
import com.example.retrofitkotlinlab.ui.theme.RetrofitKotlinLabTheme

@Composable
fun ProdHelper(){
    val viewModel: ProductViewModel = viewModel()
    val products = viewModel.allFavProducts.collectAsState()
    ProductFavList(products.value,Modifier)
}
@Composable
fun ProductFavList(prod:List<Product>,modifier: Modifier){
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
    ) {
        items(prod){
            product-> ToDisplay(product,modifier)
        }
    }
}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ToDisplay(product: Product?, modifier: Modifier){
    Row(
        modifier=modifier.padding(vertical =5.dp )
    )
    {
        GlideImage(
            model = product?.thumbnail,
            contentDescription = "Translated description of what the image contains"
        )
        Column(modifier=Modifier.padding(20.dp)) {
            product?.title?.let { Text(text = it,Modifier.padding(vertical = 5.dp), fontWeight = FontWeight.Bold) }
            product?.description?.let { Text(text = it) }
        }

    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview2() {
    RetrofitKotlinLabTheme {
      //  Greeting("Android")
    }
}