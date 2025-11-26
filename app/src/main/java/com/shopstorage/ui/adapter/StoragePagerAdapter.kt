package com.shopstorage.ui.adapter

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.viewpager2.adapter.FragmentStateAdapter
import com.shopstorage.ui.storage.IngredientsFragment
import com.shopstorage.ui.storage.RecipesFragment

class StoragePagerAdapter(activity: FragmentActivity) : FragmentStateAdapter(activity) {
    
    override fun getItemCount(): Int = 2
    
    override fun createFragment(position: Int): Fragment {
        return when (position) {
            0 -> IngredientsFragment()
            1 -> RecipesFragment()
            else -> IngredientsFragment()
        }
    }
}
