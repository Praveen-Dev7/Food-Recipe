package com.example.foodrecipe.Presentation.viewmodels

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.foodrecipe.Data.remote.Dto.RecipeDTO
import com.example.foodrecipe.Data.remote.KtorClient
import com.example.foodrecipe.Data.remote.RecipeAPIService
import com.example.foodrecipe.Data.repository.RecipeRepositoryImpl
import com.example.foodrecipe.Domain.repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeDetailViewModel : ViewModel() {

    private val repository: RecipeRepository = RecipeRepositoryImpl(
        apiService = RecipeAPIService(KtorClient.client)
    )

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var recipe by mutableStateOf<RecipeDTO?>(null)
        private set

    fun fetchRecipeDetail(id: Int) {
        viewModelScope.launch {
            isLoading = true
            errorMessage = null
            try {
                // ✅ API se data layega
                recipe = repository.getRecipeByID(id)
            } catch (e: Exception) {
                errorMessage = if (e.message?.contains("stream") == true) {
                    "Network connection lost. Please try again."
                } else {
                    e.message ?: "An unexpected error occurred"
                }
            } finally {
                isLoading = false
            }
        }
    }
}
