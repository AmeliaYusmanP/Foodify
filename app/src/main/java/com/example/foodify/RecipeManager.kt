package com.example.foodify

import android.content.Context
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

object RecipeManager {
    private const val PREFS_NAME_PREFIX = "FoodifyRecipes_"
    private const val KEY_RECIPES = "recipes_list"

    private fun getPrefsName(context: Context): String {
        val activeUser = UserManager.getActiveUser(context)
        val email = activeUser?.email ?: "default"
        // Replace special characters in email to make a valid file name
        val sanitizedEmail = email.replace(".", "_").replace("@", "_")
        return PREFS_NAME_PREFIX + sanitizedEmail
    }

    fun saveRecipe(context: Context, recipe: FoodItem) {
        val recipes = getRecipes(context).toMutableList()
        val index = recipes.indexOfFirst { it.id == recipe.id }
        if (index != -1) {
            recipes[index] = recipe
        } else {
            recipes.add(recipe)
        }
        saveList(context, recipes)
    }

    fun deleteRecipe(context: Context, recipeId: Int) {
        val recipes = getRecipes(context).toMutableList()
        recipes.removeAll { it.id == recipeId }
        saveList(context, recipes)
    }

    fun toggleFavourite(context: Context, recipeId: Int) {
        val recipes = getRecipes(context).toMutableList()
        val index = recipes.indexOfFirst { it.id == recipeId }
        if (index != -1) {
            recipes[index].isFavourite = !recipes[index].isFavourite
            saveList(context, recipes)
        }
    }

    private fun saveList(context: Context, recipes: List<FoodItem>) {
        val sharedPref = context.getSharedPreferences(getPrefsName(context), Context.MODE_PRIVATE)
        val gson = Gson()
        val json = gson.toJson(recipes)
        sharedPref.edit().putString(KEY_RECIPES, json).apply()
    }

    fun getRecipes(context: Context): List<FoodItem> {
        val sharedPref = context.getSharedPreferences(getPrefsName(context), Context.MODE_PRIVATE)
        val json = sharedPref.getString(KEY_RECIPES, null) ?: return emptyList()
        
        return try {
            val gson = Gson()
            val type = object : TypeToken<List<FoodItem>>() {}.type
            gson.fromJson(json, type)
        } catch (e: Exception) {
            sharedPref.edit().remove(KEY_RECIPES).apply()
            emptyList()
        }
    }

    fun getFavouriteRecipes(context: Context): List<FoodItem> {
        return getRecipes(context).filter { it.isFavourite }
    }
}
