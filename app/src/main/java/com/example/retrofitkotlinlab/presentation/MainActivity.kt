package com.example.retrofitkotlinlab.presentation

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.retrofitkotlinlab.ui.theme.RetrofitKotlinLabTheme
import kotlinx.serialization.Serializable
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            RetrofitKotlinLabTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MyApp(

                    )
                }
            }
        }
    }
}
@Composable
fun MyApp(){
    val nav = rememberNavController()
    NavHost(
        nav,
        modifier = Modifier,
        startDestination = Screens.HomePage
    ) {
        composable<Screens.HomePage> {
            MainMenuScreen(nav)

        }
        composable<Screens.ProdPage> {
            ProductScreen()

        }
        composable<Screens.FavPage> {
            ProdHelper()

        }



    }
}
@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    RetrofitKotlinLabTheme {
        // ProductWidget("Android")
    }
}
@Serializable
sealed class Screens{
    @Serializable
    object HomePage {}

    @Serializable
    object  ProdPage {}

    @Serializable
    object FavPage {}


}