package com.shopstorage.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.shopstorage.data.model.RecipeIngredient

@Dao
interface RecipeIngredientDao {
    
    @Query("SELECT * FROM recipe_ingredients WHERE recipeId = :recipeId")
    suspend fun getIngredientsForRecipe(recipeId: Long): List<RecipeIngredient>
    
    @Query("SELECT * FROM recipe_ingredients WHERE ingredientId = :ingredientId")
    suspend fun getRecipesWithIngredient(ingredientId: Long): List<RecipeIngredient>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipeIngredient: RecipeIngredient)
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertAll(recipeIngredients: List<RecipeIngredient>)
    
    @Delete
    suspend fun delete(recipeIngredient: RecipeIngredient)
    
    @Query("DELETE FROM recipe_ingredients WHERE recipeId = :recipeId")
    suspend fun deleteAllForRecipe(recipeId: Long)
}
