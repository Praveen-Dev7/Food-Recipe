package com.example.foodrecipe.Presentation.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class RecipeDetailRoute(val recipeId: Int) // API Recipe ke liye

@Serializable
object SavedRecipesRoute

@Serializable
data class SavedRecipeDetailRoute(val recipeId: Int) // Room DB Recipe ke liye

@Serializable
data class AddEditRecipeRoute(val recipeId: Int? = null)
