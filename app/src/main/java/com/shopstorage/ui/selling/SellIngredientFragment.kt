package com.shopstorage.ui.selling

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.lifecycle.lifecycleScope
import androidx.recyclerview.widget.LinearLayoutManager
import com.shopstorage.R
import com.shopstorage.databinding.FragmentSellIngredientBinding
import com.shopstorage.ui.adapter.IngredientSellingAdapter
import com.shopstorage.ui.viewmodel.IngredientViewModel
import kotlinx.coroutines.launch

class SellIngredientFragment : Fragment() {
    
    private var _binding: FragmentSellIngredientBinding? = null
    private val binding get() = _binding!!
    private val viewModel: IngredientViewModel by viewModels()
    private lateinit var adapter: IngredientSellingAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentSellIngredientBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeIngredients()
    }
    
    private fun setupRecyclerView() {
        adapter = IngredientSellingAdapter { ingredient, amount ->
            sellIngredient(ingredient.id, amount)
        }
        binding.ingredientsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.ingredientsRecyclerView.adapter = adapter
    }
    
    private fun observeIngredients() {
        viewModel.allIngredients.observe(viewLifecycleOwner) { ingredients ->
            adapter.submitList(ingredients)
        }
    }
    
    private fun sellIngredient(ingredientId: Long, amount: Double) {
        lifecycleScope.launch {
            viewModel.deductAmount(ingredientId, amount)
            Toast.makeText(requireContext(), R.string.success_sold, Toast.LENGTH_SHORT).show()
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
