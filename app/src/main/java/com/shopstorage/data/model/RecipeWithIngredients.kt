package com.shopstorage.data.model

data class RecipeWithIngredients(
    val recipe: Recipe,
    val ingredients: List<IngredientAmount>
)

data class IngredientAmount(
    val ingredient: Ingredient,
    val amountNeeded: Double
)
