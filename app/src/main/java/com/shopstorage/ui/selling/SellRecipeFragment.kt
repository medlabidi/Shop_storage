package com.shopstorage.ui.selling

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.shopstorage.R
import com.shopstorage.data.model.Ingredient
import com.shopstorage.databinding.FragmentSellRecipeBinding
import com.shopstorage.ui.adapter.RecipeSellingAdapter
import com.shopstorage.ui.viewmodel.RecipeViewModel
import kotlinx.coroutines.launch

class SellRecipeFragment : Fragment() {
    
    private var _binding: FragmentSellRecipeBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeSellingAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSellRecipeBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeRecipes()
    }
    
    private fun setupRecyclerView() {
        adapter = RecipeSellingAdapter { recipe ->
            showRecipeDetails(recipe.id)
        }
        binding.recipesRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recipesRecyclerView.adapter = adapter
    }
    
    private fun observeRecipes() {
        viewModel.allRecipes.observe(viewLifecycleOwner) { recipes ->
            adapter.submitList(recipes)
        }
    }
    
    private fun showRecipeDetails(recipeId: Long) {
        lifecycleScope.launch {
            val recipeWithIngredients = viewModel.getRecipeWithIngredients(recipeId)
            val (canMake, missingIngredients) = viewModel.canMakeRecipe(recipeId)
            val totalPrice = viewModel.calculateRecipePrice(recipeId)
            
            if (recipeWithIngredients == null) {
                Toast.makeText(requireContext(), "خطأ في تحميل الوصفة", Toast.LENGTH_SHORT).show()
                return@launch
            }
            
            val message = buildString {
                append("الوصفة: ${recipeWithIngredients.recipe.name}\n\n")
                append("المكونات:\n")
                recipeWithIngredients.ingredients.forEach { ingredientAmount ->
                    append("• ${ingredientAmount.ingredient.name}: ${ingredientAmount.amountNeeded}g")
                    if (missingIngredients.any { it.id == ingredientAmount.ingredient.id }) {
                        append(" ⚠️ (غير كافٍ)")
                    }
                    append("\n")
                }
                append("\nالسعر الإجمالي: ${String.format("%.2f", totalPrice)}")
                
                if (missingIngredients.isNotEmpty()) {
                    append("\n\n${getString(R.string.missing_ingredients)}:\n")
                    missingIngredients.forEach {
                        append("• ${it.name} (متوفر: ${it.amount}g)\n")
                    }
                }
            }
            
            AlertDialog.Builder(requireContext())
                .setTitle("تفاصيل الوصفة")
                .setMessage(message)
                .setPositiveButton(getString(R.string.sell)) { _, _ ->
                    if (canMake) {
                        sellRecipe(recipeId)
                    } else {
                        Toast.makeText(
                            requireContext(),
                            R.string.error_insufficient_stock,
                            Toast.LENGTH_LONG
                        ).show()
                    }
                }
                .setNegativeButton(getString(R.string.cancel), null)
                .show()
        }
    }
    
    private fun sellRecipe(recipeId: Long) {
        lifecycleScope.launch {
            val success = viewModel.sellRecipe(recipeId)
            if (success) {
                Toast.makeText(requireContext(), R.string.success_sold, Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(
                    requireContext(),
                    R.string.error_insufficient_stock,
                    Toast.LENGTH_SHORT
                ).show()
            }
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
