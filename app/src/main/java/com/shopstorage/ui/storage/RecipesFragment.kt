package com.shopstorage.ui.storage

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
import com.shopstorage.databinding.FragmentRecipesBinding
import com.shopstorage.ui.adapter.RecipeAdapter
import com.shopstorage.ui.viewmodel.RecipeViewModel
import kotlinx.coroutines.launch

class RecipesFragment : Fragment() {
    
    private var _binding: FragmentRecipesBinding? = null
    private val binding get() = _binding!!
    private val viewModel: RecipeViewModel by viewModels()
    private lateinit var adapter: RecipeAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentRecipesBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeRecipes()
    }
    
    private fun setupRecyclerView() {
        adapter = RecipeAdapter { recipe ->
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
            
            if (recipeWithIngredients == null) {
                Toast.makeText(requireContext(), "خطأ في تحميل الوصفة", Toast.LENGTH_SHORT).show()
                return@launch
            }
            
            val message = buildString {
                append("المكونات:\n")
                recipeWithIngredients.ingredients.forEach { ingredientAmount ->
                    append("• ${ingredientAmount.ingredient.name}: ${ingredientAmount.amountNeeded}g\n")
                }
            }
            
            AlertDialog.Builder(requireContext())
                .setTitle(recipeWithIngredients.recipe.name)
                .setMessage(message)
                .setPositiveButton("موافق", null)
                .show()
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
