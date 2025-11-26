package com.shopstorage.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.shopstorage.ui.selling.SellIngredientFragment
import com.shopstorage.ui.selling.SellRecipeFragment

class SellingPagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    
    override fun getItemCount(): Int = 2
    
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> SellIngredientFragment()
            1 -> SellRecipeFragment()
            else -> SellIngredientFragment()
        }
    }
}
