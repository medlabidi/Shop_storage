package com.shopstorage.ui.selling

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.tabs.TabLayoutMediator
import com.shopstorage.R
import com.shopstorage.databinding.ActivitySellingBinding
import com.shopstorage.ui.adapter.SellingPagerAdapter

class SellingActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivitySellingBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySellingBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        supportActionBar?.title = getString(R.string.selling)
        
        setupViewPager()
    }
    
    private fun setupViewPager() {
        val adapter = SellingPagerAdapter(this)
        binding.viewPager.adapter = adapter
        
        TabLayoutMediator(binding.tabLayout, binding.viewPager) { tab, position ->
            tab.text = when (position) {
                0 -> getString(R.string.sell_ingredient)
                1 -> getString(R.string.sell_recipe)
                else -> ""
            }
        }.attach()
    }
    
    override fun onSupportNavigateUp(): Boolean {
        finish()
        return true
    }
}
