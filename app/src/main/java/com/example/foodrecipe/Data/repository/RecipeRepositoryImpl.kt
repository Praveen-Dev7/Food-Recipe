package com.example.foodrecipe.Data.repository

import com.example.foodrecipe.Data.local.RecipeDao
import com.example.foodrecipe.Data.local.RecipeEntity
import com.example.foodrecipe.Data.remote.Dto.RecipeDTO
import com.example.foodrecipe.Data.remote.RecipeAPIService
import com.example.foodrecipe.Domain.repository.RecipeRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.emptyFlow

class RecipeRepositoryImpl(
    private val apiService: RecipeAPIService,
    private val recipeDao: RecipeDao? = null
) : RecipeRepository {

    // 1. Remote API Methods
    override suspend fun getAllRecipes(): List<RecipeDTO> {
        return apiService.getAllRecipes().recipes
    }

    override suspend fun getRecipeByID(id: Int): RecipeDTO {
        return apiService.getRecipeByID(id)
    }

    // 2. Room Local DB Methods
    override suspend fun insertRecipe(recipe: RecipeEntity) {
        recipeDao?.insertRecipe(recipe)
    }

    override suspend fun updateRecipe(recipe: RecipeEntity) {
        recipeDao?.updateRecipe(recipe)
    }

    override suspend fun deleteRecipe(recipe: RecipeEntity) {
        recipeDao?.deleteRecipe(recipe)
    }

    override fun getAllSavedRecipes(): Flow<List<RecipeEntity>> {
        return recipeDao?.getAllSavedRecipes() ?: emptyFlow()
    }

    override suspend fun getRecipeById(id: Int): RecipeEntity? {
        return recipeDao?.getRecipeById(id)
    }
}