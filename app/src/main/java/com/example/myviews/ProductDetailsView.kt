package com.example.myviews

import android.os.Bundle
import android.widget.Button
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.myviews.models.CartItem
import com.example.myviews.models.Product

class ProductDetailsView : AppCompatActivity() {

    private lateinit var ivProductImage: ImageView
    private lateinit var tvProductName: TextView
    private lateinit var tvPrice: TextView
    private lateinit var tvCondition: TextView
    private lateinit var tvSeller: TextView
    private lateinit var rbRating: RatingBar
    private lateinit var tvDescription: TextView
    private lateinit var tvShipping: TextView
    private lateinit var tvReturns: TextView
    private lateinit var btnAddToCart: Button
    private lateinit var btnBuyNow: Button
    private lateinit var btnBack: ImageView
    private lateinit var btnShare: ImageView
    private lateinit var btnWishlist: ImageView

    // Declare product variable at class level
    private lateinit var product: Product

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_view)

        // Initialize views
        initViews()

        // Get product data from intent
        product = intent.getSerializableExtra("PRODUCT") as? Product ?: run {
            Toast.makeText(this, "Product not found", Toast.LENGTH_SHORT).show()
            finish()
            return
        }

        // Display product details
        displayProductDetails()

        // Setup click listeners
        setupClickListeners()
    }

    private fun initViews() {
        ivProductImage = findViewById(R.id.iv_product_image)
        tvProductName = findViewById(R.id.tv_product_name)
        tvPrice = findViewById(R.id.tv_price)
        tvCondition = findViewById(R.id.tv_condition)
        tvSeller = findViewById(R.id.tv_seller)
        rbRating = findViewById(R.id.rb_rating)
        tvDescription = findViewById(R.id.tv_description)
        tvShipping = findViewById(R.id.tv_shipping)
        tvReturns = findViewById(R.id.tv_returns)
        btnAddToCart = findViewById(R.id.btn_add_to_cart)
        btnBuyNow = findViewById(R.id.btn_buy_now)
        btnBack = findViewById(R.id.btn_back)
        btnShare = findViewById(R.id.btn_share)
        btnWishlist = findViewById(R.id.btn_wishlist)
    }

    private fun displayProductDetails() {
        // Set product image (using local drawable)
        ivProductImage.setImageResource(product.imageResId)

        // Set text fields
        tvProductName.text = product.name
        tvPrice.text = "$${product.price}"
        tvCondition.text = product.condition
        tvSeller.text = "Seller: ${product.seller}"
        rbRating.rating = product.rating

        // Set description (sample description for demo)
        tvDescription.text = getProductDescription(product.name)

        // Set shipping info
        tvShipping.text = if (product.price > 50) {
            "Free Shipping"
        } else {
            "Shipping: $5.99"
        }

        // Set return policy
        tvReturns.text = "30-day returns accepted"
    }

    private fun getProductDescription(productName: String): String {
        return when {
            productName.contains("iPhone") -> "The iPhone 13 Pro features a Super Retina XDR display, A15 Bionic chip, and Pro camera system. Experience exceptional performance and battery life."
            productName.contains("Samsung") -> "The Samsung Galaxy S21 features a stunning display, powerful processor, and versatile camera system. Capture every moment in detail."
            productName.contains("Sony") -> "Sony WH-1000XM4 headphones deliver industry-leading noise cancellation and exceptional sound quality. Perfect for music lovers."
            productName.contains("Nike") -> "Nike Air Max 90 shoes combine style and comfort. The iconic design features visible Air cushioning for all-day comfort."
            productName.contains("MacBook") -> "MacBook Pro features the M1 chip for incredible performance and battery life. Perfect for professionals and creatives."
            else -> "This high-quality product offers exceptional value and performance. Trusted by customers worldwide."
        }
    }

    private fun setupClickListeners() {
        // Back button
        btnBack.setOnClickListener {
            finish()
        }

        // Share button
        btnShare.setOnClickListener {
            Toast.makeText(this, "Share product - Coming Soon", Toast.LENGTH_SHORT).show()
        }

        // Wishlist button
        btnWishlist.setOnClickListener {
            Toast.makeText(this, "Added to Watchlist!", Toast.LENGTH_SHORT).show()
        }

        // Add to Cart button - Now product is accessible
        btnAddToCart.setOnClickListener {
            // Check if product already exists in cart
            val existingItem = ShoppingCartView.cartItemsList.find { it.product.id == product.id }

            if (existingItem != null) {
                existingItem.quantity++
                Toast.makeText(this, "Quantity updated in Cart!", Toast.LENGTH_SHORT).show()
            } else {
                ShoppingCartView.cartItemsList.add(CartItem(product, 1))
                Toast.makeText(this, "Added to Cart!", Toast.LENGTH_SHORT).show()
            }
        }

        // Buy Now button
        btnBuyNow.setOnClickListener {
            Toast.makeText(this, "Proceed to Checkout", Toast.LENGTH_SHORT).show()
        }
    }
}