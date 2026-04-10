package com.example.myviews.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.RatingBar
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myviews.R
import com.example.myviews.models.Product

class ProductAdapter(
    private val productList: List<Product>,
    private val onItemClick: (Product) -> Unit
) : RecyclerView.Adapter<ProductAdapter.ProductViewHolder>() {

    class ProductViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProductImage: ImageView = itemView.findViewById(R.id.iv_product_image)
        val tvProductName: TextView = itemView.findViewById(R.id.tv_product_name)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        val tvCondition: TextView = itemView.findViewById(R.id.tv_condition)
        val tvSeller: TextView = itemView.findViewById(R.id.tv_seller)
        val rbRating: RatingBar = itemView.findViewById(R.id.rb_rating)

        fun bind(product: Product, onItemClick: (Product) -> Unit) {
            tvProductName.text = product.name
            tvPrice.text = "$${product.price}"
            tvCondition.text = product.condition
            tvSeller.text = product.seller
            rbRating.rating = product.rating

            // Set local image from drawable folder
            ivProductImage.setImageResource(product.imageResId)

            itemView.setOnClickListener {
                onItemClick(product)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ProductViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_product, parent, false)
        return ProductViewHolder(view)
    }

    override fun onBindViewHolder(holder: ProductViewHolder, position: Int) {
        holder.bind(productList[position], onItemClick)
    }

    override fun getItemCount(): Int = productList.size
}