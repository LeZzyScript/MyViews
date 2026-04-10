package com.example.myviews.ui.home

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myviews.R
import com.example.myviews.models.Product
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

class HomeViewModel : ViewModel() {

    private val _products = MutableLiveData<List<Product>>()
    val products: LiveData<List<Product>> = _products

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    private var allProducts: List<Product> = emptyList()

    init {
        loadProducts()
    }

    fun loadProducts() {
        viewModelScope.launch {
            _isLoading.value = true
            delay(500) // Simulate loading

            allProducts = getSampleProducts()
            _products.value = allProducts

            _isLoading.value = false
        }
    }

    fun searchProducts(query: String) {
        if (query.isEmpty()) {
            _products.value = allProducts
            return
        }

        val filtered = allProducts.filter { product ->
            product.name.contains(query, ignoreCase = true) ||
                    product.seller.contains(query, ignoreCase = true)
        }
        _products.value = filtered
    }

    fun filterByCategory(category: String) {
        val filtered = allProducts.filter { it.category == category }
        _products.value = filtered
    }

    fun filterByFreeShipping() {
        val filtered = allProducts.filter { it.price > 50.0 }
        _products.value = filtered
    }

    fun filterByPriceRange(min: Double, max: Double) {
        val filtered = allProducts.filter { it.price in min..max }
        _products.value = filtered
    }

    fun clearFilters() {
        _products.value = allProducts
    }

    private fun getSampleProducts(): List<Product> {
        return listOf(
            Product(
                id = "1",
                name = "iPhone 13 Pro",
                price = 999.99,
                imageResId = R.drawable.iphone13,  // Your image file name
                condition = "New",
                seller = "Apple Store",
                rating = 4.8f,
                category = "Electronics"
            ),
            Product(
                id = "2",
                name = "Samsung Galaxy S21",
                price = 799.99,
                imageResId = R.drawable.samsung,  // Your image file name
                condition = "New",
                seller = "Samsung Official",
                rating = 4.5f,
                category = "Electronics"
            ),
            Product(
                id = "3",
                name = "Sony WH-1000XM4",
                price = 349.99,
                imageResId = R.drawable.headphones,  // Your image file name
                condition = "New",
                seller = "Sony Store",
                rating = 4.7f,
                category = "Electronics"
            ),
            Product(
                id = "4",
                name = "Nike Air Max 90",
                price = 120.00,
                imageResId = R.drawable.nike,  // Your image file name
                condition = "New",
                seller = "Nike Store",
                rating = 4.6f,
                category = "Clothing"
            ),
            Product(
                id = "5",
                name = "MacBook Pro 14",
                price = 1999.99,
                imageResId = R.drawable.macbook,  // Your image file name
                condition = "New",
                seller = "Apple Store",
                rating = 4.9f,
                category = "Electronics"
            ),
            Product(
                id = "6",
                name = "Adidas Ultraboost",
                price = 180.00,
                imageResId = R.drawable.adidas,  // Your image file name
                condition = "New",
                seller = "Adidas Official",
                rating = 4.7f,
                category = "Clothing"
            )
            
        )
    }
}