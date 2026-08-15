package com.example.foodrecipe.Presentation.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipe.Data.local.RecipeDatabase
import com.example.foodrecipe.Data.local.RecipeEntity
import com.example.foodrecipe.Data.remote.KtorClient
import com.example.foodrecipe.Data.remote.RecipeAPIService
import com.example.foodrecipe.Data.repository.RecipeRepositoryImpl
import com.example.foodrecipe.Domain.repository.RecipeRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class SavedRecipesViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = RecipeDatabase.getDatabase(application).recipeDao()
    private val repository: RecipeRepository = RecipeRepositoryImpl(
        apiService = RecipeAPIService(KtorClient.client),
        recipeDao = dao
    )

    val savedRecipes: StateFlow<List<RecipeEntity>> = repository.getAllSavedRecipes()
        .stateIn(
            scope = viewModelScope,
            started = SharingStarted.WhileSubscribed(5000),
            initialValue = emptyList()
        )

    fun deleteRecipe(recipe: RecipeEntity) {
        viewModelScope.launch {
            repository.deleteRecipe(recipe)
        }
    }
}
