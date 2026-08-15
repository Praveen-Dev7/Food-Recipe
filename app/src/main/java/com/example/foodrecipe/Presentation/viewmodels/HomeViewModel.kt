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

// viewModel ui ka data handle karta he or screen aur repository ke bich connection banata he
// Flow : UI > ViewModel > Repository > API services > ktor client > service > data vaapas aata hai
//  > server data bhejega > ktor client > API services  > Repository > ViewModel dega data > UI ko

class HomeViewModel : ViewModel() {

    private val repository: RecipeRepository =
        RecipeRepositoryImpl(apiService = RecipeAPIService(KtorClient.client))

    var isLoading by mutableStateOf(false)
        private set

    var errorMessage by mutableStateOf<String?>(null)
        private set

    var recipes by mutableStateOf<List<RecipeDTO>>(emptyList())
        private set

    var categories by mutableStateOf<List<String>>(listOf("All"))
        private set

    var selectedCategory by mutableStateOf("All")
        private set

    private var allRecipes: List<RecipeDTO> = emptyList()

    init {
        fetchRecipes()
    }


    fun fetchRecipes() {

        isLoading = true
        errorMessage = null

        viewModelScope.launch {

            try {
                val result = repository.getAllRecipes()
                allRecipes = result

                val cuisines = result.map { it.cuisine }.distinct().sorted()
                categories = listOf("All") + cuisines

                applyFilters()
            } catch (e: Exception) {
                errorMessage = e.message ?: "An unexcepted error occurred"
            } finally {
                isLoading = false
            }
        }
    }

        fun onCategorySelected(category: String) {
            selectedCategory = category
            applyFilters()
        }



        private fun applyFilters() {
            recipes =
                if(selectedCategory == "All") allRecipes
                else allRecipes.filter {it.cuisine === selectedCategory }
       }

}