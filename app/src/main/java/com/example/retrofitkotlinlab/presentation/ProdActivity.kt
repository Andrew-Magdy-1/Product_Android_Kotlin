package com.example.retrofitkotlinlab.presentation

import android.content.res.Configuration
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

import com.bumptech.glide.integration.compose.ExperimentalGlideComposeApi
import com.bumptech.glide.integration.compose.GlideImage
import com.example.retrofitkotlinlab.data.model.Product
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun ProductScreen() {

    val viewModel: ProductViewModel = viewModel()
    val products = viewModel.allProducts.value

    ProductWidget(products = products)
}

@Composable
fun ProductWidget(products: List<Product>, modifier: Modifier = Modifier) {
    val configuration = LocalConfiguration.current
    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(products) { product ->
            Todisplay(
                product = product,
                modifier = modifier,

                )
        }
    }

}

@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun Todisplay(product: Product, modifier: Modifier) {
    val viewModel: ProductViewModel = viewModel()
val cxt=LocalContext.current
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(vertical = 5.dp)
    ) {
        GlideImage(
            model = product.thumbnail,
            contentDescription = "place",
            modifier = Modifier.size(120.dp)
        )

        Column(
            modifier = Modifier
                .padding(16.dp)
                .weight(1f)
        ) {
            Text(
                text = product.title,
                fontWeight = FontWeight.Bold
            )

            Text(text = product.description)

            Spacer(modifier = Modifier.height(8.dp))

            Button(
                modifier = Modifier.fillMaxWidth(),
                onClick = {
                    viewModel.insertToFav(product)
                    Toast
                        .makeText(cxt, "Added successfully to favourites", Toast.LENGTH_SHORT)
                        .show()
                }
            ) {
                Text("Add To Favourite")
            }
        }
    }



}
@OptIn(ExperimentalGlideComposeApi::class)
@Composable
fun ProductDetails(product: Product?, modifier: Modifier){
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
//            Button(modifier = Modifier.width(280.dp),onClick = {}) {
//                Text("Add to Favourites")
//            }
        }

    }
}

//fun isNetworkAvailable(context: Context): Boolean {
//    val connectivityManager =
//        context.getSystemService(Context.CONNECTIVITY_SERVICE) as ConnectivityManager
//
//    val network = connectivityManager.activeNetwork ?: return false
//    val capabilities = connectivityManager.getNetworkCapabilities(network) ?: return false
//
//    return capabilities.hasTransport(NetworkCapabilities.TRANSPORT_WIFI) ||
//            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_CELLULAR) ||
//            capabilities.hasTransport(NetworkCapabilities.TRANSPORT_ETHERNET)
//}


