package com.shopstorage.data.database

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.shopstorage.data.dao.IngredientDao
import com.shopstorage.data.dao.RecipeDao
import com.shopstorage.data.dao.RecipeIngredientDao
import com.shopstorage.data.model.Ingredient
import com.shopstorage.data.model.Recipe
import com.shopstorage.data.model.RecipeIngredient

@Database(
    entities = [Ingredient::class, Recipe::class, RecipeIngredient::class],
    version = 1,
    exportSchema = false
)
abstract class ShopDatabase : RoomDatabase() {
    
    abstract fun ingredientDao(): IngredientDao
    abstract fun recipeDao(): RecipeDao
    abstract fun recipeIngredientDao(): RecipeIngredientDao
    
    companion object {
        @Volatile
        private var INSTANCE: ShopDatabase? = null
        
        fun getDatabase(context: Context): ShopDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    ShopDatabase::class.java,
                    "shop_storage_database"
                ).build()
                INSTANCE = instance
                instance
            }
        }
    }
}
