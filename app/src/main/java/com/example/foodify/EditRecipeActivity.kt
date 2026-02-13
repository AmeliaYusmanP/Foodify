package com.example.foodify

import android.net.Uri
import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import coil.load
import com.example.foodify.databinding.ActivityEditRecipeBinding
import java.io.File
import java.io.FileOutputStream

class EditRecipeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityEditRecipeBinding
    private var selectedImageUri: Uri? = null
    private var currentFood: FoodItem? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            binding.ivPreview.setImageURI(uri)
            binding.layoutUploadHint.visibility = View.GONE
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEditRecipeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        currentFood = intent.getSerializableExtra("EXTRA_FOOD") as? FoodItem

        currentFood?.let { setupData(it) }

        binding.btnBack.setOnClickListener { finish() }

        binding.btnUploadImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnUpdate.setOnClickListener {
            updateRecipe()
        }
    }

    private fun setupData(food: FoodItem) {
        binding.etDishName.setText(food.name)
        binding.etPrice.setText(food.price.toString())
        binding.etDishRecipe.setText(food.recipe)
        binding.etDishDescription.setText(food.description)

        if (!food.imageUri.isNullOrEmpty()) {
            binding.ivPreview.load(food.imageUri)
            binding.layoutUploadHint.visibility = View.GONE
        } else if (food.imageResId != null) {
            binding.ivPreview.setImageResource(food.imageResId)
            binding.layoutUploadHint.visibility = View.GONE
        }
    }

    private fun updateRecipe() {
        val name = binding.etDishName.text.toString()
        val priceStr = binding.etPrice.text.toString()
        val recipe = binding.etDishRecipe.text.toString()
        val desc = binding.etDishDescription.text.toString()

        if (name.isNotEmpty() && priceStr.isNotEmpty()) {
            val price = priceStr.toLongOrNull() ?: 0L
            
            val updatedImageUri = selectedImageUri?.let { uri ->
                copyImageToInternalStorage(uri)
            } ?: currentFood?.imageUri

            val updatedRecipe = currentFood?.copy(
                name = name,
                description = desc,
                price = price,
                recipe = recipe,
                imageUri = updatedImageUri,
                imageResId = if (updatedImageUri == null) currentFood?.imageResId else null
            )

            updatedRecipe?.let {
                RecipeManager.saveRecipe(this, it)
                PopupUtils.showSuccessPopup(this, "Recipe updated successfully!") {
                    finish()
                }
            }
        } else {
            Toast.makeText(this, "Please fill name and price", Toast.LENGTH_SHORT).show()
        }
    }

    private fun copyImageToInternalStorage(uri: Uri): String? {
        return try {
            val inputStream = contentResolver.openInputStream(uri)
            val fileName = "recipe_${System.currentTimeMillis()}.jpg"
            val file = File(filesDir, fileName)
            val outputStream = FileOutputStream(file)
            inputStream?.use { input ->
                outputStream.use { output ->
                    input.copyTo(output)
                }
            }
            Uri.fromFile(file).toString()
        } catch (e: Exception) {
            e.printStackTrace()
            null
        }
    }
}
