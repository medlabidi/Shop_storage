package com.shopstorage.data.repository

import androidx.lifecycle.LiveData
import com.shopstorage.data.dao.IngredientDao
import com.shopstorage.data.model.Ingredient

class IngredientRepository(private val ingredientDao: IngredientDao) {
    
    val allIngredients: LiveData<List<Ingredient>> = ingredientDao.getAllIngredients()
    val lowStockIngredients: LiveData<List<Ingredient>> = ingredientDao.getLowStockIngredients()
    
    suspend fun insert(ingredient: Ingredient): Long {
        return ingredientDao.insert(ingredient)
    }
    
    suspend fun update(ingredient: Ingredient) {
        ingredientDao.update(ingredient)
    }
    
    suspend fun delete(ingredient: Ingredient) {
        ingredientDao.delete(ingredient)
    }
    
    suspend fun getIngredientById(id: Long): Ingredient? {
        return ingredientDao.getIngredientById(id)
    }
    
    suspend fun getIngredientByName(name: String): Ingredient? {
        return ingredientDao.getIngredientByName(name)
    }
    
    suspend fun deductAmount(id: Long, amount: Double) {
        ingredientDao.deductAmount(id, amount)
    }
}
