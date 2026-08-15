package com.example.foodrecipe.Data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "recipes")
data class RecipeEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Int = 0,
    val title: String,
    val cuisine: String,
    val difficulty: String,
    val prepTime: String,
    val imageUrl: String,
    val ingredients: String,
    val instructions: String,
    val timestamp: Long = System.currentTimeMillis()
)
