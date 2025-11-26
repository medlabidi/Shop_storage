package com.shopstorage.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.shopstorage.data.model.Ingredient

@Dao
interface IngredientDao {
    
    @Query("SELECT * FROM ingredients ORDER BY name ASC")
    fun getAllIngredients(): LiveData<List<Ingredient>>
    
    @Query("SELECT * FROM ingredients WHERE id = :id")
    suspend fun getIngredientById(id: Long): Ingredient?
    
    @Query("SELECT * FROM ingredients WHERE name = :name LIMIT 1")
    suspend fun getIngredientByName(name: String): Ingredient?
    
    @Query("SELECT * FROM ingredients WHERE amount < 10") // Low stock threshold
    fun getLowStockIngredients(): LiveData<List<Ingredient>>
    
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(ingredient: Ingredient): Long
    
    @Update
    suspend fun update(ingredient: Ingredient)
    
    @Delete
    suspend fun delete(ingredient: Ingredient)
    
    @Query("UPDATE ingredients SET amount = amount - :amountToDeduct WHERE id = :id")
    suspend fun deductAmount(id: Long, amountToDeduct: Double)
}
