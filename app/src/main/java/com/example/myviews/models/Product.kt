package com.example.myviews.models

import java.io.Serializable

data class Product(
    val id: String,
    val name: String,
    val price: Double,
    val imageResId: Int,
    val condition: String,
    val seller: String,
    val rating: Float,
    val category: String = "Electronics"
) : Serializable
