package com.example.myviews

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.myviews.adapters.CartAdapter
import com.example.myviews.models.CartItem
import com.example.myviews.models.Product

class ShoppingCartView : AppCompatActivity() {

    private lateinit var recyclerView: RecyclerView
    private lateinit var tvTotalAmount: TextView
    private lateinit var tvItemCount: TextView
    private lateinit var btnCheckout: Button
    private lateinit var btnBack: ImageView
    private lateinit var tvEmptyCart: TextView
    private lateinit var btnContinueShopping: Button

    private lateinit var cartAdapter: CartAdapter
    private lateinit var cartItems: MutableList<CartItem>

    companion object {
        // Singleton to hold cart items across activities
        val cartItemsList = mutableListOf<CartItem>()
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_shopping_cart)

        // Initialize views
        initViews()

        // Load cart items from the static list
        loadCartItems()

        // Setup click listeners
        setupClickListeners()
    }

    private fun initViews() {
        recyclerView = findViewById(R.id.recycler_view_cart)
        tvTotalAmount = findViewById(R.id.tv_total_amount)
        tvItemCount = findViewById(R.id.tv_item_count)
        btnCheckout = findViewById(R.id.btn_checkout)
        btnBack = findViewById(R.id.btn_back)
        tvEmptyCart = findViewById(R.id.tv_empty_cart)
        btnContinueShopping = findViewById(R.id.btn_continue_shopping)
    }

    private fun loadCartItems() {
        cartItems = cartItemsList

        if (cartItems.isEmpty()) {
            // Show empty cart UI
            recyclerView.visibility = android.view.View.GONE
            tvEmptyCart.visibility = android.view.View.VISIBLE
            btnContinueShopping.visibility = android.view.View.VISIBLE
            btnCheckout.isEnabled = false
            tvTotalAmount.text = "$0.00"
            tvItemCount.text = "0 items"
        } else {
            // Show cart with items
            recyclerView.visibility = android.view.View.VISIBLE
            tvEmptyCart.visibility = android.view.View.GONE
            btnContinueShopping.visibility = android.view.View.GONE
            btnCheckout.isEnabled = true

            setupRecyclerView()
            updateCartSummary()
        }
    }

    private fun setupRecyclerView() {
        cartAdapter = CartAdapter(cartItems,
            onQuantityChanged = { position, newQuantity ->
                updateItemQuantity(position, newQuantity)
            },
            onRemoveItem = { position ->
                removeItem(position)
            }
        )

        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = cartAdapter
    }

    private fun updateItemQuantity(position: Int, newQuantity: Int) {
        if (newQuantity > 0) {
            cartItems[position].quantity = newQuantity
            cartAdapter.notifyItemChanged(position)
            updateCartSummary()
        } else {
            removeItem(position)
        }
    }

    private fun removeItem(position: Int) {
        cartItems.removeAt(position)
        cartAdapter.notifyItemRemoved(position)
        cartAdapter.notifyItemRangeChanged(position, cartItems.size)

        if (cartItems.isEmpty()) {
            loadCartItems() // Reload to show empty state
        } else {
            updateCartSummary()
        }
    }

    private fun updateCartSummary() {
        var total = 0.0
        var itemCount = 0

        for (item in cartItems) {
            total += item.product.price * item.quantity
            itemCount += item.quantity
        }

        tvTotalAmount.text = String.format("$%.2f", total)
        tvItemCount.text = "$itemCount ${if (itemCount == 1) "item" else "items"}"
    }

    private fun setupClickListeners() {
        btnBack.setOnClickListener {
            finish()
        }

        btnCheckout.setOnClickListener {
            Toast.makeText(this, "Proceed to Checkout - Coming Soon", Toast.LENGTH_LONG).show()
        }

        btnContinueShopping.setOnClickListener {
            finish()
        }
    }

    override fun onBackPressed() {
        super.onBackPressed()
        finish()
    }
}