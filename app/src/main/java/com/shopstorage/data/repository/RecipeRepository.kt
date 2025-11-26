package com.shopstorage.data.repository

import androidx.lifecycle.LiveData
import com.shopstorage.data.dao.IngredientDao
import com.shopstorage.data.dao.RecipeDao
import com.shopstorage.data.dao.RecipeIngredientDao
import com.shopstorage.data.model.*

class RecipeRepository(
    private val recipeDao: RecipeDao,
    private val recipeIngredientDao: RecipeIngredientDao,
    private val ingredientDao: IngredientDao
) {
    
    val allRecipes: LiveData<List<Recipe>> = recipeDao.getAllRecipes()
    
    suspend fun insert(recipe: Recipe, ingredientAmounts: List<IngredientAmount>): Long {
        val recipeId = recipeDao.insert(recipe)
        
        val recipeIngredients = ingredientAmounts.map {
            RecipeIngredient(
                recipeId = recipeId,
                ingredientId = it.ingredient.id,
                amountNeeded = it.amountNeeded
            )
        }
        recipeIngredientDao.insertAll(recipeIngredients)
        
        return recipeId
    }
    
    suspend fun update(recipe: Recipe) {
        recipeDao.update(recipe)
    }
    
    suspend fun delete(recipe: Recipe) {
        recipeDao.delete(recipe)
    }
    
    suspend fun getRecipeById(id: Long): Recipe? {
        return recipeDao.getRecipeById(id)
    }
    
    suspend fun getRecipeWithIngredients(recipeId: Long): RecipeWithIngredients? {
        val recipe = recipeDao.getRecipeById(recipeId) ?: return null
        val recipeIngredients = recipeIngredientDao.getIngredientsForRecipe(recipeId)
        
        val ingredientAmounts = recipeIngredients.mapNotNull { ri ->
            val ingredient = ingredientDao.getIngredientById(ri.ingredientId)
            ingredient?.let {
                IngredientAmount(it, ri.amountNeeded)
            }
        }
        
        return RecipeWithIngredients(recipe, ingredientAmounts)
    }
    
    suspend fun canMakeRecipe(recipeId: Long): Pair<Boolean, List<Ingredient>> {
        val recipeWithIngredients = getRecipeWithIngredients(recipeId) ?: return Pair(false, emptyList())
        
        val missingIngredients = mutableListOf<Ingredient>()
        
        recipeWithIngredients.ingredients.forEach { ingredientAmount ->
            if (ingredientAmount.ingredient.amount < ingredientAmount.amountNeeded) {
                missingIngredients.add(ingredientAmount.ingredient)
            }
        }
        
        return Pair(missingIngredients.isEmpty(), missingIngredients)
    }
    
    suspend fun calculateRecipePrice(recipeId: Long): Double {
        val recipeWithIngredients = getRecipeWithIngredients(recipeId) ?: return 0.0
        
        return recipeWithIngredients.ingredients.sumOf { ingredientAmount ->
            ingredientAmount.ingredient.pricePerGram * ingredientAmount.amountNeeded
        }
    }
    
    suspend fun sellRecipe(recipeId: Long): Boolean {
        val (canMake, _) = canMakeRecipe(recipeId)
        if (!canMake) return false
        
        val recipeWithIngredients = getRecipeWithIngredients(recipeId) ?: return false
        
        recipeWithIngredients.ingredients.forEach { ingredientAmount ->
            ingredientDao.deductAmount(ingredientAmount.ingredient.id, ingredientAmount.amountNeeded)
        }
        
        return true
    }
    
    suspend fun getRecipesAffectedByIngredient(ingredientId: Long): List<Long> {
        return recipeIngredientDao.getRecipesWithIngredient(ingredientId).map { it.recipeId }
    }
}
