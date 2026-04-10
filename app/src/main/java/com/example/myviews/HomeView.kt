package com.example.myviews

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.bottomnavigation.BottomNavigationView
import androidx.appcompat.app.AppCompatActivity
import androidx.navigation.findNavController
import androidx.navigation.ui.setupWithNavController
import com.example.myviews.databinding.ActivityHomeViewBinding

class HomeView : AppCompatActivity() {

    private lateinit var binding: ActivityHomeViewBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityHomeViewBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get username from Login and save to SharedPreferences
        val username = intent.getStringExtra("USERNAME") ?: "Guest"

        // Save username to SharedPreferences
        val sharedPref = getSharedPreferences("MyAppPrefs", MODE_PRIVATE)
        sharedPref.edit().putString("USERNAME", username).apply()

        Toast.makeText(this, "Welcome, $username!", Toast.LENGTH_LONG).show()

        // Setup Bottom Navigation
        val navView: BottomNavigationView = binding.navView
        val navController = findNavController(R.id.nav_host_fragment_activity_home_view)

        binding.imageButton6.setOnClickListener {
            val intent = Intent(this, ShoppingCartView::class.java)
            startActivity(intent)
        }

        // Setup bottom navigation
        navView.setupWithNavController(navController)
    }
}