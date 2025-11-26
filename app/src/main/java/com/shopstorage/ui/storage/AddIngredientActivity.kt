package com.shopstorage.ui.storage

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.shopstorage.R
import com.shopstorage.data.model.Ingredient
import com.shopstorage.databinding.ActivityAddIngredientBinding
import com.shopstorage.ui.viewmodel.IngredientViewModel

class AddIngredientActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityAddIngredientBinding
    private val viewModel: IngredientViewModel by viewModels()
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAddIngredientBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.add_ingredient)
        
        binding.saveButton.setOnClickListener {
            saveIngredient()
        }
        
        binding.cancelButton.setOnClickListener {
            finish()
        }
    }
    
    private fun saveIngredient() {
        val name = binding.nameEditText.text.toString().trim()
        val amountStr = binding.amountEditText.text.toString().trim()
        val priceStr = binding.priceEditText.text.toString().trim()
        val description = binding.descriptionEditText.text.toString().trim()
        
        // Validation
        if (name.isEmpty()) {
            binding.nameInputLayout.error = getString(R.string.error_empty_name)
            return
        }
        
        val amount = amountStr.toDoubleOrNull()
        if (amount == null || amount <= 0) {
            binding.amountInputLayout.error = getString(R.string.error_invalid_amount)
            return
        }
        
        val price = priceStr.toDoubleOrNull()
        if (price == null || price <= 0) {
            binding.priceInputLayout.error = getString(R.string.error_invalid_price)
            return
        }
        
        // Clear errors
        binding.nameInputLayout.error = null
        binding.amountInputLayout.error = null
        binding.priceInputLayout.error = null
        
        // Create and save ingredient
        val ingredient = Ingredient(
            name = name,
            amount = amount,
            pricePerGram = price,
            description = description
        )
        
        viewModel.insert(ingredient)
        Toast.makeText(this, R.string.success_added, Toast.LENGTH_SHORT).show()
        finish()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
