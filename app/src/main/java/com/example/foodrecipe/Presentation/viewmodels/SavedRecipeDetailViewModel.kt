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
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SavedRecipeDetailViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = RecipeDatabase.getDatabase(application).recipeDao()
    private val repository: RecipeRepository = RecipeRepositoryImpl(
        apiService = RecipeAPIService(KtorClient.client),
        recipeDao = dao
    )

    private val _recipeState = MutableStateFlow<RecipeEntity?>(null)
    val recipeState: StateFlow<RecipeEntity?> = _recipeState

    fun loadSavedRecipe(recipeId: Int) {
        viewModelScope.launch {
            _recipeState.value = repository.getRecipeById(recipeId)
        }
    }
}
