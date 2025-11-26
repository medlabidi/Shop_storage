package com.shopstorage.ui.storage

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import androidx.recyclerview.widget.LinearLayoutManager
import com.shopstorage.databinding.FragmentIngredientsBinding
import com.shopstorage.ui.adapter.IngredientAdapter
import com.shopstorage.ui.viewmodel.IngredientViewModel

class IngredientsFragment : Fragment() {
    
    private var _binding: FragmentIngredientsBinding? = null
    private val binding get() = _binding!!
    private val viewModel: IngredientViewModel by viewModels()
    private lateinit var adapter: IngredientAdapter
    
    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentIngredientsBinding.inflate(inflater, container, false)
        return binding.root
    }
    
    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        
        setupRecyclerView()
        observeIngredients()
    }
    
    private fun setupRecyclerView() {
        adapter = IngredientAdapter()
        binding.ingredientsRecyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.ingredientsRecyclerView.adapter = adapter
    }
    
    private fun observeIngredients() {
        viewModel.allIngredients.observe(viewLifecycleOwner) { ingredients ->
            adapter.submitList(ingredients)
        }
    }
    
    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
