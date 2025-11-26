package com.shopstorage.ui.storage

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.shopstorage.R
import com.shopstorage.databinding.ActivityManageStorageBinding
import com.shopstorage.ui.adapter.StoragePagerAdapter

class ManageStorageActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityManageStorageBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityManageStorageBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.manage_storage)
        
        setupViewPager()
        
        binding.addIngredientButton.setOnClickListener {
            startActivity(Intent(this, AddIngredientActivity::class.java))
        }
        
        binding.addRecipeButton.setOnClickListener {
            startActivity(Intent(this, AddRecipeActivity::class.java))
        }
    }
    
    private fun setupViewPager() {
        val adapter = StoragePagerAdapter(this)
        binding.viewPager.adapter = adapter
        
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> getString(R.string.ingredients)
                1 -> getString(R.string.view_all_recipes)
                else -> ""
            }
        }.attach()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
