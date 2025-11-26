package com.shopstorage.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.shopstorage.data.database.ShopDatabase
import com.shopstorage.data.model.Ingredient
import com.shopstorage.data.repository.IngredientRepository
import kotlinx.coroutines.launch

class IngredientViewModel(application: Application) : AndroidViewModel(application) {
    
    private val repository: IngredientRepository
    val allIngredients: LiveData<List<Ingredient>>
    val lowStockIngredients: LiveData<List<Ingredient>>
    
    init {
        val ingredientDao = ShopDatabase.getDatabase(application).ingredientDao()
        repository = IngredientRepository(ingredientDao)
        allIngredients = repository.allIngredients
        lowStockIngredients = repository.lowStockIngredients
    }
    
    fun insert(ingredient: Ingredient) = viewModelScope.launch {
        repository.insert(ingredient)
    }
    
    fun update(ingredient: Ingredient) = viewModelScope.launch {
        repository.update(ingredient)
    }
    
    fun delete(ingredient: Ingredient) = viewModelScope.launch {
        repository.delete(ingredient)
    }
    
    suspend fun getIngredientByName(name: String): Ingredient? {
        return repository.getIngredientByName(name)
    }
    
    fun deductAmount(id: Long, amount: Double) = viewModelScope.launch {
        repository.deductAmount(id, amount)
    }
}
