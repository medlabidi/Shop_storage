package com.shopstorage.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.shopstorage.databinding.ActivityMainBinding
import com.shopstorage.ui.selling.SellingActivity
import com.shopstorage.ui.storage.ManageStorageActivity

class MainActivity : AppCompatActivity() {
    
    private lateinit var binding: ActivityMainBinding
    
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)
        
        binding.manageStorageButton.setOnClickListener {
            startActivity(Intent(this, ManageStorageActivity::class.java))
        }
        
        binding.sellingButton.setOnClickListener {
            startActivity(Intent(this, SellingActivity::class.java))
        }
    }
}
