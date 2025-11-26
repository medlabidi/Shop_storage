package com.shopstorage.ui.storage

import android.os.Bundle
import android.view.View
import android.widget.AdapterView
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.shopstorage.R
import com.shopstorage.data.model.Ingredient
import com.shopstorage.data.model.IngredientAmount
import com.shopstorage.data.model.Recipe
import com.shopstorage.databinding.ActivityAddRecipeBinding
import com.shopstorage.ui.adapter.SelectedIngredientAdapter
import com.shopstorage.ui.viewmodel.IngredientViewModel
import com.shopstorage.ui.viewmodel.RecipeViewModel
import kotlinx.coroutines.launch

class AddRecipeActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAddRecipeBinding
    private val ingredientViewModel: IngredientViewModel by viewModels()
    private val recipeViewModel: RecipeViewModel by viewModels()
    
    private var allIngredients = listOf<Ingredient>()
    private val selectedIngredients = mutableListOf<IngredientAmount>()
    private lateinit var adapter: SelectedIngredientAdapter
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.add_recipe)
        
        setupRecyclerView()
        setupObservers()
        
        binding.addIngredientButton.setOnClickListener {
            addIngredient()
        }
        
        binding.saveRecipeButton.setOnClickListener {
            saveRecipe()
        }
        
        binding.cancelButton.setOnClickListener {
            finish()
        }
    }
    
    private fun setupRecyclerView() {
        adapter = SelectedIngredientAdapter(selectedIngredients) { position ->
            selectedIngredients.removeAt(position)
            adapter.notifyItemRemoved(position)
        }
        binding.selectedIngredientsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.selectedIngredientsRecyclerView.adapter = adapter
    }
    
    private fun setupObservers() {
        ingredientViewModel.allIngredients.observe(this) { ingredients ->
            allIngredients = ingredients
            setupIngredientSpinner()
        }
    }
    
    private fun setupIngredientSpinner() {
        val ingredientNames = allIngredients.map { it.name }
        val spinnerAdapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, ingredientNames)
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.ingredientSpinner.adapter = spinnerAdapter
    }
    
    private fun addIngredient() {
        val selectedPosition = binding.ingredientSpinner.selectedItemPosition
        if (selectedPosition < 0 || selectedPosition >= allIngredients.size) {
            return
        }
        
        val ingredient = allIngredients[selectedPosition]
        val amountStr = binding.amountEditText.text.toString().trim()
        
        val amount = amountStr.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            binding.amountInputLayout.error = getString(R.string.error_invalid_amount)
            return
        }
        
        binding.amountInputLayout.error = null
        
        // Check if ingredient already in list
        if (selectedIngredients.any { it.ingredient.id == ingredient.id }) {
            Toast.makeText(this, "المكون موجود بالفعل", Toast.LENGTH_SHORT).show()
            return
        }
        
        selectedIngredients.add(IngredientAmount(ingredient, amount))
        adapter.notifyItemInserted(selectedIngredients.size - 1)
        binding.amountEditText.text?.clear()
    }
    
    private fun saveRecipe() {
        val name = binding.recipeNameEditText.text.toString().trim()
        val description = binding.descriptionEditText.text.toString().trim()
        
        if (name.isEmpty()) {
            binding.recipeNameInputLayout.error = getString(R.string.error_empty_name)
            return
        }
        
        if (selectedIngredients.isEmpty()) {
            Toast.makeText(this, "أضف مكوناً واحداً على الأقل", Toast.LENGTH_SHORT).show()
            return
        }
        
        binding.recipeNameInputLayout.error = null
        
        // Check if all ingredients exist
        lifecycleScope.launch {
            var allExist = true
            for (ingredientAmount in selectedIngredients) {
                val exists = ingredientViewModel.getIngredientByName(ingredientAmount.ingredient.name)
                if (exists == null) {
                    allExist = false
                    showIngredientNotFoundDialog(ingredientAmount.ingredient.name)
                    break
                }
            }
            
            if (allExist) {
                val recipe = Recipe(name = name, description = description)
                recipeViewModel.insert(recipe, selectedIngredients)
                Toast.makeText(this@AddRecipeActivity, R.string.success_added, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }
    
    private fun showIngredientNotFoundDialog(ingredientName: String) {
        AlertDialog.Builder(this)
            .setTitle(getString(R.string.ingredient_not_found))
            .setMessage("$ingredientName ${getString(R.string.add_new_ingredient)}")
            .setPositiveButton(getString(R.string.yes)) { _, _ ->
                // Navigate to add ingredient screen
                finish()
            }
            .setNegativeButton(getString(R.string.no), null)
            .show()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
