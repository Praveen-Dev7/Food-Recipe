package com.example.foodrecipe.Presentation.viewmodels

import android.app.Application
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipe.Data.local.RecipeDatabase
import com.example.foodrecipe.Data.local.RecipeEntity
import com.example.foodrecipe.Data.remote.KtorClient
import com.example.foodrecipe.Data.remote.RecipeAPIService
import com.example.foodrecipe.Data.repository.RecipeRepositoryImpl
import com.example.foodrecipe.Domain.repository.RecipeRepository
import kotlinx.coroutines.launch

class AddEditRecipeViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = RecipeDatabase.getDatabase(application).recipeDao()
    private val repository: RecipeRepository = RecipeRepositoryImpl(
        apiService = RecipeAPIService(KtorClient.client),
        recipeDao = dao
    )

    var title by mutableStateOf("")
    var cuisine by mutableStateOf("")
    var difficulty by mutableStateOf("Easy")
    var prepTime by mutableStateOf("")
    var imageUrl by mutableStateOf("")
    var ingredients by mutableStateOf("")
    var instructions by mutableStateOf("")

    var isEditMode by mutableStateOf(false)
    var currentRecipeId by mutableStateOf<Int?>(null)

    var isSaving by mutableStateOf(false)
    var saveSuccess by mutableStateOf(false)

    fun loadRecipeForEdit(recipeId: Int) {
        viewModelScope.launch {
            repository.getRecipeById(recipeId)?.let { recipe ->
                title = recipe.title
                cuisine = recipe.cuisine
                difficulty = recipe.difficulty
                prepTime = recipe.prepTime
                imageUrl = recipe.imageUrl
                ingredients = recipe.ingredients
                instructions = recipe.instructions
                currentRecipeId = recipe.id
                isEditMode = true
            }
        }
    }

    fun saveRecipe() {
        if (title.isBlank()) return

        isSaving = true
        viewModelScope.launch {
            val recipe = RecipeEntity(
                id = currentRecipeId ?: 0,
                title = title,
                cuisine = cuisine,
                difficulty = difficulty,
                prepTime = prepTime,
                imageUrl = imageUrl,
                ingredients = ingredients,
                instructions = instructions,
                timestamp = System.currentTimeMillis()
            )

            if (isEditMode) {
                repository.updateRecipe(recipe)
            } else {
                repository.insertRecipe(recipe)
            }
            isSaving = false
            saveSuccess = true
        }
    }

    fun deleteRecipe() {
        currentRecipeId?.let { id ->
            viewModelScope.launch {
                val recipe = repository.getRecipeById(id)
                recipe?.let {
                    repository.deleteRecipe(it)
                    saveSuccess = true
                }
            }
        }
    }
}
