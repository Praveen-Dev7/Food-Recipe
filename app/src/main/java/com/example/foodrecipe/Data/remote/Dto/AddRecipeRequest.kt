package com.example.foodrecipe.Data.remote.Dto

import kotlinx.serialization.Serializable


// data ko server pe bhejna hoga tab is class ka use karo
@Serializable
data class AddRecipeRequest(
    val caloriesPerServing: Int,
    val cookTimeMinutes: Int,
    val cuisine: String,
    val difficulty: String,
   // val image: String,
    val ingredients: List<String>,
    val instructions: List<String>,
    val mealType: List<String>,
    val name: String,
    val prepTimeMinutes: Int,
    val rating: Double,
    val tags: List<String>,
) {
}