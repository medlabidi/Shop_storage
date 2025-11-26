package com.shopstorage.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.shopstorage.data.database.ShopDatabase
import com.shopstorage.data.model.*
import com.shopstorage.data.repository.RecipeRepository
import kotlinx.coroutines.launch

class RecipeViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: RecipeRepository
    val allRecipes: LiveData<List<Recipe>>
    
    init {
        val database = ShopDatabase.getDatabase(application)
        repository = RecipeRepository(
            database.recipeDao(),
            database.recipeIngredientDao(),
            database.ingredientDao()
        )
        allRecipes = repository.allRecipes
    }
    
    fun insert(recipe: Recipe, ingredientAmounts: List<IngredientAmount>) = viewModelScope.launch {
        repository.insert(recipe, ingredientAmounts)
    }
    
    fun update(recipe: Recipe) = viewModelScope.launch {
        repository.update(recipe)
    }
    
    fun delete(recipe: Recipe) = viewModelScope.launch {
        repository.delete(recipe)
    }
    
    suspend fun getRecipeWithIngredients(recipeId: Long): RecipeWithIngredients? {
        return repository.getRecipeWithIngredients(recipeId)
    }
    
    suspend fun canMakeRecipe(recipeId: Long): Pair<Boolean, List<Ingredient>> {
        return repository.canMakeRecipe(recipeId)
    }
    
    suspend fun calculateRecipePrice(recipeId: Long): Double {
        return repository.calculateRecipePrice(recipeId)
    }
    
    suspend fun sellRecipe(recipeId: Long): Boolean {
        return repository.sellRecipe(recipeId)
    }
    
    suspend fun getRecipesAffectedByIngredient(ingredientId: Long): List<Long> {
        return repository.getRecipesAffectedByIngredient(ingredientId)
    }
}
