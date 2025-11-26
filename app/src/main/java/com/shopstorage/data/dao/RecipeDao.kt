package com.shopstorage.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.shopstorage.data.model.Recipe

@Dao
interface RecipeDao {
    
    @Query("SELECT * FROM recipes ORDER BY name ASC")
    fun getAllRecipes(): LiveData<List<Recipe>>
    
    @Query("SELECT * FROM recipes WHERE id = :id")
    suspend fun getRecipeById(id: Long): Recipe?
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(recipe: Recipe): Long
    
    @Update
    suspend fun update(recipe: Recipe)
    
    @Delete
    suspend fun delete(recipe: Recipe)
}
