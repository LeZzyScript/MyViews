package com.example.myviews.ui.user

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.appcompat.app.AlertDialog
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import com.example.myviews.LoginView
import com.example.myviews.R
import com.example.myviews.databinding.FragmentUserBinding

class UserFragment : Fragment() {

    private var _binding: FragmentUserBinding? = null
    private val binding get() = _binding!!

    private lateinit var userViewModel: UserViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        userViewModel = ViewModelProvider(this).get(UserViewModel::class.java)

        _binding = FragmentUserBinding.inflate(inflater, container, false)
        val root = binding.root

        // Load and display user data
        loadUserData()

        // Setup click listeners
        setupClickListeners()

        return root
    }

    private fun loadUserData() {
        // Get username from SharedPreferences - USE requireContext() NOT AppCompatActivity
        val sharedPref = requireActivity().getSharedPreferences("MyAppPrefs", android.content.Context.MODE_PRIVATE)
        val username = sharedPref.getString("USERNAME", "Guest") ?: "Guest"

        // Display username
        binding.tvUsername.text = username

        // Set member since date
        binding.tvMemberSince.text = "Member since: March 2024"

        // Update ViewModel
        userViewModel.setUserData(username)
    }

    private fun setupClickListeners() {
        // Edit Profile button
        binding.btnEditProfile.setOnClickListener {
            showEditProfileDialog()
        }

        // My Purchases
        binding.layoutMyPurchases.setOnClickListener {
            Toast.makeText(requireContext(), "My Purchases - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // My Watchlist
        binding.layoutWatchlist.setOnClickListener {
            Toast.makeText(requireContext(), "Watchlist - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Payment Methods
        binding.layoutPaymentMethods.setOnClickListener {
            Toast.makeText(requireContext(), "Payment Methods - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Shipping Addresses
        binding.layoutShippingAddresses.setOnClickListener {
            Toast.makeText(requireContext(), "Shipping Addresses - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Settings
        binding.layoutSettings.setOnClickListener {
            Toast.makeText(requireContext(), "Settings - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Help & Support
        binding.layoutHelpSupport.setOnClickListener {
            Toast.makeText(requireContext(), "Help & Support - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Logout button
        binding.btnLogout.setOnClickListener {
            showLogoutConfirmation()
        }
    }

    private fun showEditProfileDialog() {
        val dialogView = layoutInflater.inflate(R.layout.dialog_edit_profile, null)
        val etNewUsername = dialogView.findViewById<com.google.android.material.textfield.TextInputEditText>(R.id.et_new_username)
        // Pre-fill current data
        etNewUsername.setText(binding.tvUsername.text.toString())

        AlertDialog.Builder(requireContext())
            .setTitle("Edit Profile")
            .setView(dialogView)
            .setPositiveButton("Save") { _, _ ->
                val newUsername = etNewUsername.text.toString().trim()

                if (newUsername.isNotEmpty()) {
                    binding.tvUsername.text = newUsername
                    userViewModel.updateUserData(newUsername)

                    // Also update SharedPreferences
                    val sharedPref = requireActivity().getSharedPreferences("MyAppPrefs", android.content.Context.MODE_PRIVATE)
                    sharedPref.edit().putString("USERNAME", newUsername).apply()

                    Toast.makeText(requireContext(), "Profile Updated!", Toast.LENGTH_SHORT).show()
                } else {
                    Toast.makeText(requireContext(), "Username cannot be empty", Toast.LENGTH_SHORT).show()
                }
            }
            .setNegativeButton("Cancel", null)
            .show()
    }

    private fun showLogoutConfirmation() {
        AlertDialog.Builder(requireContext())
            .setTitle("Logout")
            .setMessage("Are you sure you want to logout?")
            .setPositiveButton("Yes") { _, _ ->
                // Clear user data in ViewModel
                userViewModel.clearUserData()

                // Clear SharedPreferences
                val sharedPref = requireActivity().getSharedPreferences("MyAppPrefs", android.content.Context.MODE_PRIVATE)
                sharedPref.edit().clear().apply()

                // Show logout message
                Toast.makeText(requireContext(), "Logged out successfully", Toast.LENGTH_SHORT).show()

                // Navigate back to Login screen
                val intent = Intent(requireContext(), LoginView::class.java)
                intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                startActivity(intent)

                // Close the activity
                requireActivity().finish()
            }
            .setNegativeButton("No", null)
            .show()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}