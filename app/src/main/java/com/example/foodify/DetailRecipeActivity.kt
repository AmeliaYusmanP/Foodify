package com.example.foodify

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.foodify.databinding.ActivityDetailRecipeBinding

class DetailRecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityDetailRecipeBinding
    private var food: FoodItem? = null

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDetailRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Get updated data from manager to ensure isFavourite is correct
        val foodFromIntent = intent.getSerializableExtra("EXTRA_FOOD") as? FoodItem
        food = foodFromIntent?.let { intentFood ->
            RecipeManager.getRecipes(this).find { it.id == intentFood.id } ?: intentFood
        }

        food?.let {
            setupUI(it)
        }

        binding.btnBack.setOnClickListener {
            finish()
        }

        binding.btnDelete.setOnClickListener {
            food?.let {
                RecipeManager.deleteRecipe(this, it.id)
                PopupUtils.showSuccessPopup(this, "Recipe deleted successfully!") {
                    finish()
                }
            }
        }

        binding.btnEdit.setOnClickListener {
            food?.let {
                val intent = Intent(this, EditRecipeActivity::class.java)
                intent.putExtra("EXTRA_FOOD", it)
                startActivity(intent)
                finish()
            }
        }

        binding.btnFavourite.setOnClickListener {
            food?.let {
                // Visual feedback: Toggle state immediately
                it.isFavourite = !it.isFavourite
                updateFavouriteIcon(it.isFavourite)

                val message = if (it.isFavourite) "Added to Favourites" else "Removed from Favourites"

                // Add delay before saving to persistence for smooth experience
                Handler(Looper.getMainLooper()).postDelayed({
                    RecipeManager.toggleFavourite(this, it.id)
                    PopupUtils.showSuccessPopup(this, message)
                }, 300)
            }
        }
    }

    private fun setupUI(food: FoodItem) {
        // Load Image with neutral placeholder
        if (!food.imageUri.isNullOrEmpty()) {
            binding.ivFoodDetail.load(food.imageUri) {
                crossfade(true)
                placeholder(R.drawable.placeholder_bg)
                error(R.drawable.placeholder_bg)
            }
        } else {
            binding.ivFoodDetail.setImageResource(food.imageResId ?: R.drawable.placeholder_bg)
        }

        binding.tvRecipeDetail.text = food.recipe ?: "No recipe details provided."
        binding.tvDescriptionDetail.text = food.description
        updateFavouriteIcon(food.isFavourite)
    }

    private fun updateFavouriteIcon(isFav: Boolean) {
        if (isFav) {
            binding.btnFavourite.setIconResource(R.drawable.ic_favourite_filled)
        } else {
            binding.btnFavourite.setIconResource(R.drawable.ic_favourite)
        }
    }
}
