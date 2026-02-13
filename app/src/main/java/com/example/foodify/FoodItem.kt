package com.example.foodify

import java.io.Serializable

data class FoodItem(
    val id: Int,
    val name: String,
    val description: String,
    val price: Long,
    val recipe: String? = null,
    val imageResId: Int? = null,
    val imageUri: String? = null,
    var isFavourite: Boolean = false
) : Serializable
