package com.example.foodrecipe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import com.example.foodrecipe.Presentation.navigation.RecipeNavHost
import com.example.foodrecipe.ui.theme.FoodRecipeTheme


// DTO - kotlin data class hoti hai jo ki api se ane wale json ko store karti hai
// seerver se jo data araha vuska shape deine karti he
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FoodRecipeTheme {
                RecipeNavHost()
            }
        }
    }
}
