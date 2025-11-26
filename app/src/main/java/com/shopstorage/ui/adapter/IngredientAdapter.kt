package com.shopstorage.ui.adapter

import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.shopstorage.data.model.Ingredient
import com.shopstorage.databinding.ItemIngredientBinding

class IngredientAdapter : ListAdapter<Ingredient, IngredientAdapter.IngredientViewHolder>(DiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): IngredientViewHolder {
        val binding = ItemIngredientBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return IngredientViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: IngredientViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    class IngredientViewHolder(
        private val binding: ItemIngredientBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(ingredient: Ingredient) {
            binding.ingredientNameTextView.text = ingredient.name
            binding.amountTextView.text = "الكمية: ${ingredient.amount}g"
            binding.priceTextView.text = "السعر: ${String.format("%.2f", ingredient.pricePerGram)}/g"
            
            if (ingredient.description.isNotEmpty()) {
                binding.descriptionTextView.text = ingredient.description
            } else {
                binding.descriptionTextView.text = ""
            }
            
            // Highlight low stock items
            if (ingredient.amount < 10) {
                binding.root.setCardBackgroundColor(Color.parseColor("#FFEBEE"))
            } else {
                binding.root.setCardBackgroundColor(Color.WHITE)
            }
        }
    }
    
    class DiffCallback : DiffUtil.ItemCallback<Ingredient>() {
        override fun areItemsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
            return oldItem.id == newItem.id
        }
        
        override fun areContentsTheSame(oldItem: Ingredient, newItem: Ingredient): Boolean {
            return oldItem == newItem
        }
    }
}
