package com.example.foodrecipe.Presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.foodrecipe.Presentation.screens.add_recipe.AddRecipeScreen
import com.example.foodrecipe.Presentation.screens.home.HomeScreen
import com.example.foodrecipe.Presentation.screens.recipe_detail.RecipeDetailScreen
import com.example.foodrecipe.Presentation.screens.saved_recipe_detail.SavedRecipeDetailScreen
import com.example.foodrecipe.Presentation.screens.saved_recipes.SavedRecipesScreen

@Composable
fun RecipeNavHost() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = HomeRoute
    ) {
        // 1. Home Screen (API Recipes)
        composable<HomeRoute> {
            HomeScreen(
                onRecipeClick = { recipeId ->
                    // ✅ Online API Recipe Details khulegi
                    navController.navigate(RecipeDetailRoute(recipeId = recipeId))
                },
                onAddRecipeClick = {
                    navController.navigate(SavedRecipesRoute)
                }
            )
        }

        // 2. Online API Recipe Detail Screen
        composable<RecipeDetailRoute> { backStackEntry ->
            val detailRoute: RecipeDetailRoute = backStackEntry.toRoute()
            RecipeDetailScreen(
                recipeId = detailRoute.recipeId,
                onBack = { navController.popBackStack() }
            )
        }

        // 3. My Saved Recipes Screen (Local Room DB)
        composable<SavedRecipesRoute> {
            SavedRecipesScreen(
                onRecipeClick = { recipeId ->
                    // ✅ Local Room Recipe Details khulegi (Paani Puri, etc.)
                    navController.navigate(SavedRecipeDetailRoute(recipeId = recipeId))
                },
                onEditRecipe = { recipeId ->
                    navController.navigate(AddEditRecipeRoute(recipeId = recipeId))
                },
                onAddRecipe = {
                    navController.navigate(AddEditRecipeRoute())
                }
            )
        }

        // 4. Local Saved Recipe Detail Screen
        composable<SavedRecipeDetailRoute> { backStackEntry ->
            val savedDetailRoute: SavedRecipeDetailRoute = backStackEntry.toRoute()
            SavedRecipeDetailScreen(
                recipeId = savedDetailRoute.recipeId,
                onBack = { navController.popBackStack() }
            )
        }

        // 5. Add / Edit Recipe Form
        composable<AddEditRecipeRoute> { backStackEntry ->
            val addRoute: AddEditRecipeRoute = backStackEntry.toRoute()
            AddRecipeScreen(
                recipeId = addRoute.recipeId,
                onBack = { navController.popBackStack() }
            )
        }
    }
}