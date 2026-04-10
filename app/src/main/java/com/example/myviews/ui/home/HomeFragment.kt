package com.example.myviews.ui.home

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.GridLayoutManager
import com.example.myviews.ProductDetailsView
import com.example.myviews.R
import com.example.myviews.adapters.ProductAdapter
import com.example.myviews.databinding.FragmentHomeBinding
import com.example.myviews.models.Product

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!

    private lateinit var homeViewModel: HomeViewModel
    private lateinit var productAdapter: ProductAdapter
    private lateinit var productList: MutableList<Product>

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        homeViewModel = ViewModelProvider(this).get(HomeViewModel::class.java)

        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        val root = binding.root

        // Setup RecyclerView
        setupRecyclerView()

        // Setup Filter Chips
        setupFilterChips()

        // Observe products
        observeProducts()

        // Load products
        homeViewModel.loadProducts()

        return root
    }

    private fun setupRecyclerView() {
        productList = mutableListOf()

        productAdapter = ProductAdapter(productList) { product ->
            productItemClicked(product)
        }

        binding.recyclerView.apply {
            layoutManager = GridLayoutManager(requireContext(), 2)
            adapter = productAdapter
            setHasFixedSize(true)
        }
    }

    private fun setupFilterChips() {
        binding.chipAll.setOnClickListener {
            homeViewModel.loadProducts()
            updateChipSelection(binding.chipAll)
        }

        binding.chipElectronics.setOnClickListener {
            homeViewModel.filterByCategory("Electronics")
            updateChipSelection(binding.chipElectronics)
        }

        binding.chipClothing.setOnClickListener {
            homeViewModel.filterByCategory("Clothing")
            updateChipSelection(binding.chipClothing)
        }

        binding.chipFreeShipping.setOnClickListener {
            homeViewModel.filterByFreeShipping()
            updateChipSelection(binding.chipFreeShipping)
        }

        binding.chipUnder50.setOnClickListener {
            homeViewModel.filterByPriceRange(0.0, 50.0)
            updateChipSelection(binding.chipUnder50)
        }
    }

    private fun updateChipSelection(selectedChip: com.google.android.material.chip.Chip) {
        val chips = listOf(
            binding.chipAll,
            binding.chipElectronics,
            binding.chipClothing,
            binding.chipFreeShipping,
            binding.chipUnder50
        )

        chips.forEach { chip ->
            chip.isChecked = false
            chip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
                android.graphics.Color.parseColor("#3A3A3F")
            )
        }

        selectedChip.isChecked = true
        selectedChip.chipBackgroundColor = android.content.res.ColorStateList.valueOf(
            android.graphics.Color.parseColor("#FF5722")
        )
    }

    private fun observeProducts() {
        homeViewModel.products.observe(viewLifecycleOwner) { products ->
            if (products != null) {
                productList.clear()
                productList.addAll(products)
                productAdapter.notifyDataSetChanged()

                if (products.isEmpty()) {
                    binding.recyclerView.visibility = View.GONE
                    binding.tvEmptyState.visibility = View.VISIBLE
                } else {
                    binding.recyclerView.visibility = View.VISIBLE
                    binding.tvEmptyState.visibility = View.GONE
                }
            }
        }

        homeViewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            if (isLoading) {
                binding.progressBar.visibility = View.VISIBLE
                binding.recyclerView.visibility = View.GONE
            } else {
                binding.progressBar.visibility = View.GONE
                binding.recyclerView.visibility = View.VISIBLE
            }
        }
    }

    private fun productItemClicked(product: Product) {
        // Navigate to Product Details
        val intent = Intent(requireContext(), ProductDetailsView::class.java)
        intent.putExtra("PRODUCT", product)
        startActivity(intent)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}