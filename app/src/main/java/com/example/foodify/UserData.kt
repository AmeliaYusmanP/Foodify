package com.example.foodify

data class UserData(
    val username: String,
    val email: String,
    val password: String,
    var profileImageUri: String? = null
)
