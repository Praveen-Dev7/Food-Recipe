package com.example.foodrecipe.Domain.repository


import com.example.foodrecipe.Data.local.RecipeEntity
import com.example.foodrecipe.Data.remote.Dto.RecipeDTO
import kotlinx.coroutines.flow.Flow

interface RecipeRepository {
    // Remote API
    suspend fun getAllRecipes(): List<RecipeDTO>
    suspend fun getRecipeByID(id: Int): RecipeDTO

    // Room DB
    suspend fun insertRecipe(recipe: RecipeEntity)
    suspend fun updateRecipe(recipe: RecipeEntity)
    suspend fun deleteRecipe(recipe: RecipeEntity)
    fun getAllSavedRecipes(): Flow<List<RecipeEntity>>
    suspend fun getRecipeById(id: Int): RecipeEntity?
}