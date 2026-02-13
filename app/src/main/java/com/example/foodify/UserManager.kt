package com.example.foodify

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object UserManager {
    private const val GLOBAL_PREFS = "FoodifyGlobalPrefs"
    private const val SESSION_PREFS = "FoodifySession"
    private const val KEY_USER_LIST = "user_list"
    private const val KEY_ACTIVE_USER = "active_user_email"

    fun registerUser(context: Context, user: UserData): Boolean {
        val users = getAllUsers(context).toMutableList()
        if (users.any { it.email == user.email }) return false
        
        users.add(user)
        saveUserList(context, users)
        return true
    }

    fun loginUser(context: Context, email: String, password: String): UserData? {
        val user = getAllUsers(context).find { it.email == email && it.password == password }
        if (user != null) {
            val sessionPref = context.getSharedPreferences(SESSION_PREFS, Context.MODE_PRIVATE)
            sessionPref.edit().putString(KEY_ACTIVE_USER, email).apply()
        }
        return user
    }

    fun getActiveUser(context: Context): UserData? {
        val sessionPref = context.getSharedPreferences(SESSION_PREFS, Context.MODE_PRIVATE)
        val email = sessionPref.getString(KEY_ACTIVE_USER, null) ?: return null
        return getAllUsers(context).find { it.email == email }
    }

    fun updateActiveUser(context: Context, updatedUser: UserData) {
        val users = getAllUsers(context).toMutableList()
        val index = users.indexOfFirst { it.email == updatedUser.email }
        if (index != -1) {
            users[index] = updatedUser
            saveUserList(context, users)
        }
    }

    fun logout(context: Context) {
        val sessionPref = context.getSharedPreferences(SESSION_PREFS, Context.MODE_PRIVATE)
        sessionPref.edit().remove(KEY_ACTIVE_USER).apply()
    }

    private fun getAllUsers(context: Context): List<UserData> {
        val prefs = context.getSharedPreferences(GLOBAL_PREFS, Context.MODE_PRIVATE)
        val json = prefs.getString(KEY_USER_LIST, "[]")
        val type = object : TypeToken<List<UserData>>() {}.type
        return Gson().fromJson(json, type)
    }

    private fun saveUserList(context: Context, users: List<UserData>) {
        val prefs = context.getSharedPreferences(GLOBAL_PREFS, Context.MODE_PRIVATE)
        prefs.edit().putString(KEY_USER_LIST, Gson().toJson(users)).apply()
    }
}
