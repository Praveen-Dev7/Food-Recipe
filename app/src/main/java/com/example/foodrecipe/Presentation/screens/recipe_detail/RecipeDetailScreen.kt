package com.example.foodrecipe.Presentation.screens.recipe_detail

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foodrecipe.Presentation.components.ErrorMessage
import com.example.foodrecipe.Presentation.components.LoadingIndicator
import com.example.foodrecipe.Presentation.components.MyTopBar
import com.example.foodrecipe.Presentation.viewmodels.RecipeDetailViewModel
import com.example.foodrecipe.ui.theme.Orange

@Composable
fun RecipeDetailScreen(
    recipeId: Int,
    onBack: () -> Unit,
    viewModel: RecipeDetailViewModel = viewModel()
) {
    val recipe = viewModel.recipe
    val isLoading = viewModel.isLoading
    val errorMessage = viewModel.errorMessage

    LaunchedEffect(key1 = recipeId) {
        viewModel.fetchRecipeDetail(recipeId)
    }

    Scaffold(
        topBar = {
            MyTopBar(
                title = "Recipe Details",
                onBackClick = onBack,
                icon = Icons.AutoMirrored.Filled.ArrowBack
            )
        }
    ) { innerPadding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(color = Orange.copy(alpha = 0.02f))
        ) {
            when {
                isLoading -> LoadingIndicator(strokeWidth = 4.dp)

                errorMessage != null -> ErrorMessage(
                    errorMessage = errorMessage,
                    onRetry = { viewModel.fetchRecipeDetail(recipeId) }
                )

                recipe != null -> {
                    RecipeDetailContent(details = recipe)
                }
            }
        }
    }
}
