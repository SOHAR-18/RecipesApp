package com.dybala.recipesapp

data class Recipe(
    val id: Int,
    val name: String,
    val description: String,
    val ingredients: List<String>,
    val instructions: String,
    val imageUrl: String
)