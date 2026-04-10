package com.example.myviews

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class LoginView : AppCompatActivity() {

    private lateinit var etUsername: EditText
    private lateinit var etPassword: EditText
    private lateinit var btnSignIn: Button
    private lateinit var btnGuest: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login_view)

        // Initialize views
        initViews()

        // Set up click listeners
        setupClickListeners()
    }

    private fun initViews() {
        etUsername = findViewById(R.id.editTextUsername)
        etPassword = findViewById(R.id.editTextPassword)
        btnSignIn = findViewById(R.id.btnSignIn)
        btnGuest = findViewById(R.id.btnGuest)
    }

    private fun setupClickListeners() {
        // Sign In button click
        btnSignIn.setOnClickListener {
            performLogin()
        }

        // Guest button click
        btnGuest.setOnClickListener {
            // Navigate to Home as Guest
            val intent = Intent(this, HomeView::class.java)
            intent.putExtra("USERNAME", "Guest")
            intent.putExtra("IS_GUEST", true)
            startActivity(intent)
            finish()  // Close Login screen
        }
    }

    private fun performLogin() {
        val username = etUsername.text.toString().trim()
        val password = etPassword.text.toString().trim()

        // Validation
        when {
            username.isEmpty() -> {
                etUsername.error = "Username is required"
                etUsername.requestFocus()
            }
            password.isEmpty() -> {
                etPassword.error = "Password is required"
                etPassword.requestFocus()
            }
            else -> {
                // Show success message
                Toast.makeText(this, "Welcome, $username!", Toast.LENGTH_LONG).show()
                // Navigate to HomeView
                val intent = Intent(this, HomeView::class.java)
                intent.putExtra("USERNAME", username)
                intent.putExtra("IS_GUEST", false)
                startActivity(intent)

                // Close Login activity
                finish()
            }
        }
    }
}