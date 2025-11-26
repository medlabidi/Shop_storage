package com.shopstorage.ui.adapter

import android.app.AlertDialog
import android.view.LayoutInflater
import android.view.ViewGroup
import android.widget.EditText
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.shopstorage.R
import com.shopstorage.data.model.Ingredient
import com.shopstorage.databinding.ItemIngredientBinding

class IngredientSellingAdapter(
    private val onSell: (Ingredient, Double) -> Unit
) : ListAdapter<Ingredient, IngredientSellingAdapter.ViewHolder>(DiffCallback()) {
    
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemIngredientBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return ViewHolder(binding)
    }
    
    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        holder.bind(getItem(position))
    }
    
    inner class ViewHolder(
        private val binding: ItemIngredientBinding
    ) : RecyclerView.ViewHolder(binding.root) {
        
        fun bind(ingredient: Ingredient) {
            binding.ingredientNameTextView.text = ingredient.name
            binding.amountTextView.text = "متوفر: ${ingredient.amount}g"
            binding.priceTextView.text = "${String.format("%.2f", ingredient.pricePerGram)}/g"
            
            if (ingredient.description.isNotEmpty()) {
                binding.descriptionTextView.text = ingredient.description
            }
            
            binding.root.setOnClickListener {
                showSellDialog(ingredient)
            }
        }
        
        private fun showSellDialog(ingredient: Ingredient) {
            val context = binding.root.context
            val editText = EditText(context)
            editText.hint = "الكمية بالجرام"
            editText.inputType = android.text.InputType.TYPE_CLASS_NUMBER or 
                                android.text.InputType.TYPE_NUMBER_FLAG_DECIMAL
            
            AlertDialog.Builder(context)
                .setTitle("بيع ${ingredient.name}")
                .setMessage("متوفر: ${ingredient.amount}g\nالسعر: ${String.format("%.2f", ingredient.pricePerGram)}/g")
                .setView(editText)
                .setPositiveButton(context.getString(R.string.sell)) { _, _ ->
                    val amountStr = editText.text.toString()
                    val amount = amountStr.toDoubleOrNull()
                    
                    if (amount != null && amount > 0 && amount <= ingredient.amount) {
                        onSell(ingredient, amount)
                    } else {
                        android.widget.Toast.makeText(
                            context,
                            "الكمية غير صحيحة",
                            android.widget.Toast.LENGTH_SHORT
                        ).show()
                    }
                }
                .setNegativeButton(context.getString(R.string.cancel), null)
                .show()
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
