package com.example.myviews.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.myviews.R
import com.example.myviews.models.CartItem

class CartAdapter(
    private val cartItems: List<CartItem>,
    private val onQuantityChanged: (position: Int, newQuantity: Int) -> Unit,
    private val onRemoveItem: (position: Int) -> Unit
) : RecyclerView.Adapter<CartAdapter.CartViewHolder>() {

    class CartViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val ivProductImage: ImageView = itemView.findViewById(R.id.iv_product_image)
        val tvProductName: TextView = itemView.findViewById(R.id.tv_product_name)
        val tvPrice: TextView = itemView.findViewById(R.id.tv_price)
        val tvCondition: TextView = itemView.findViewById(R.id.tv_condition)
        val tvQuantity: TextView = itemView.findViewById(R.id.tv_quantity)
        val btnMinus: Button = itemView.findViewById(R.id.btn_minus)
        val btnPlus: Button = itemView.findViewById(R.id.btn_plus)
        val btnRemove: ImageView = itemView.findViewById(R.id.btn_remove)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CartViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_cart, parent, false)
        return CartViewHolder(view)
    }

    override fun onBindViewHolder(holder: CartViewHolder, position: Int) {
        val cartItem = cartItems[position]
        val product = cartItem.product

        // Set product details
        holder.ivProductImage.setImageResource(product.imageResId)
        holder.tvProductName.text = product.name
        holder.tvPrice.text = String.format("$%.2f", product.price)
        holder.tvCondition.text = product.condition
        holder.tvQuantity.text = cartItem.quantity.toString()

        // Minus button
        holder.btnMinus.setOnClickListener {
            val newQuantity = cartItem.quantity - 1
            onQuantityChanged(position, newQuantity)
        }

        // Plus button
        holder.btnPlus.setOnClickListener {
            val newQuantity = cartItem.quantity + 1
            onQuantityChanged(position, newQuantity)
        }

        // Remove button
        holder.btnRemove.setOnClickListener {
            onRemoveItem(position)
        }
    }

    override fun getItemCount(): Int = cartItems.size
}