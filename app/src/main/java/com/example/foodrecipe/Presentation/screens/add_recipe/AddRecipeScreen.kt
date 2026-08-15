package com.example.foodrecipe.Presentation.screens.add_recipe

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.foodrecipe.Presentation.viewmodels.AddEditRecipeViewModel
import com.example.foodrecipe.ui.theme.Orange

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AddRecipeScreen(
    recipeId: Int? = null,
    onBack: () -> Unit,
    viewModel: AddEditRecipeViewModel = viewModel()
) {
    LaunchedEffect(key1 = recipeId) {
        recipeId?.let {
            viewModel.loadRecipeForEdit(it)
        }
    }

    LaunchedEffect(key1 = viewModel.saveSuccess) {
        if (viewModel.saveSuccess) {
            onBack()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = if (viewModel.isEditMode) "Edit Recipe" else "Add New Recipe",
                        fontWeight = FontWeight.Bold
                    )
                },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = "Back"
                        )
                    }
                },
                actions = {
                    if (viewModel.isEditMode) {
                        IconButton(onClick = { viewModel.deleteRecipe() }) {
                            Icon(
                                imageVector = Icons.Default.Delete,
                                contentDescription = "Delete",
                                tint = Color.Red
                            )
                        }
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.White,
                    titleContentColor = Color.DarkGray
                )
            )
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .padding(16.dp)
                .verticalScroll(rememberScrollState()),
            verticalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            RecipeInputField(
                value = viewModel.title,
                onValueChange = { viewModel.title = it },
                label = "Recipe Name",
                placeholder = "e.g. Spicy Pasta"
            )

            RecipeInputField(
                value = viewModel.cuisine,
                onValueChange = { viewModel.cuisine = it },
                label = "Cuisine",
                placeholder = "e.g. Italian"
            )

            Text(text = "Difficulty", fontWeight = FontWeight.SemiBold, color = Color.Gray)
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                listOf("Easy", "Medium", "Hard").forEach { level ->
                    DifficultyChip(
                        label = level,
                        isSelected = viewModel.difficulty == level,
                        onClick = { viewModel.difficulty = level }
                    )
                }
            }

            RecipeInputField(
                value = viewModel.prepTime,
                onValueChange = { viewModel.prepTime = it },
                label = "Prep Time (min)",
                placeholder = "e.g. 30"
            )

            RecipeInputField(
                value = viewModel.imageUrl,
                onValueChange = { viewModel.imageUrl = it },
                label = "Image URL",
                placeholder = "Paste image link here"
            )

            RecipeInputField(
                value = viewModel.ingredients,
                onValueChange = { viewModel.ingredients = it },
                label = "Ingredients",
                placeholder = "List ingredients here...",
                minLines = 3
            )

            RecipeInputField(
                value = viewModel.instructions,
                onValueChange = { viewModel.instructions = it },
                label = "Instructions",
                placeholder = "Describe steps here...",
                minLines = 5
            )

            Spacer(modifier = Modifier.height(16.dp))

            Button(
                onClick = { viewModel.saveRecipe() },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(containerColor = Orange),
                shape = RoundedCornerShape(12.dp),
                enabled = !viewModel.isSaving
            ) {
                Text(
                    text = if (viewModel.isEditMode) "Update Recipe" else "Save Recipe",
                    modifier = Modifier.padding(8.dp),
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
            }
        }
    }
}

@Composable
fun DifficultyChip(
    label: String,
    isSelected: Boolean,
    onClick: () -> Unit
) {
    Box(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .background(if (isSelected) Orange else Color.LightGray.copy(alpha = 0.3f))
            .clickable { onClick() }
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Text(
            text = label,
            color = if (isSelected) Color.White else Color.DarkGray,
            fontWeight = if (isSelected) FontWeight.Bold else FontWeight.Normal
        )
    }
}

@Composable
fun RecipeInputField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    minLines: Int = 1
) {
    OutlinedTextField(
        value = value,
        onValueChange = onValueChange,
        label = { Text(text = label) },
        placeholder = { Text(text = placeholder, color = Color.LightGray) },
        modifier = Modifier.fillMaxWidth(),
        minLines = minLines,
        colors = OutlinedTextFieldDefaults.colors(
            focusedBorderColor = Orange,
            focusedLabelColor = Orange,
            cursorColor = Orange,
            unfocusedBorderColor = Color.LightGray
        ),
        shape = RoundedCornerShape(12.dp)
    )
}
