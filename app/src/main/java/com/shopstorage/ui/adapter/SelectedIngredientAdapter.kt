package com.shopstorage.ui.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.shopstorage.data.model.IngredientAmount
import com.shopstorage.databinding.ItemSelectedIngredientBinding

class SelectedIngredientAdapter(
    private val ingredients: List<IngredientAmount>,
    private val onRemove: (Int) -> Unit
) : RecyclerView.Adapter<SelectedIngredientAdapter.ViewHolder>() {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemSelectedIngredientBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(ingredients[position], position)
    }
    
    override fun getItemCount(): Int = ingredients.size
    
    inner class ViewHolder(
        private val binding: ItemSelectedIngredientBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(ingredientAmount: IngredientAmount, position: Int) {
            binding.ingredientNameTextView.text = ingredientAmount.ingredient.name
            binding.amountTextView.text = "${ingredientAmount.amountNeeded}g"
            
            binding.removeButton.setOnClickListener {
                onRemove(position)
            }
        }
    }
}
