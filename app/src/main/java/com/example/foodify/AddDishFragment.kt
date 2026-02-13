package com.example.foodify

import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import com.example.foodify.databinding.FragmentAddDishBinding
import java.io.File
import java.io.FileOutputStream

class AddDishFragment : Fragment() {

    private var _binding: FragmentAddDishBinding? = null
    private val binding get() = _binding!!
    private var selectedImageUri: Uri? = null

    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            selectedImageUri = uri
            binding.ivPreview.setImageURI(uri)
            binding.ivPreview.visibility = View.VISIBLE
            binding.layoutUploadHint.visibility = View.GONE
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentAddDishBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.btnUploadImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnBack.setOnClickListener {
            (activity as? DashboardActivity)?.binding?.navHome?.performClick()
        }

        binding.btnSave.setOnClickListener {
            val name = binding.etDishName.text.toString()
            val priceStr = binding.etPrice.text.toString()
            val recipe = binding.etDishRecipe.text.toString()
            val desc = binding.etDishDescription.text.toString()

            if (name.isNotEmpty() && priceStr.isNotEmpty()) {
                val price = priceStr.toLongOrNull() ?: 0L
                
                val internalImageUri = selectedImageUri?.let { uri ->
                    copyImageToInternalStorage(uri)
                }

                val newRecipe = FoodItem(
                    id = System.currentTimeMillis().toInt(),
                    name = name,
                    description = desc,
                    price = price,
                    recipe = recipe,
                    imageUri = internalImageUri,
                    imageResId = if (internalImageUri == null) R.drawable.fork_knife else null
                )
                RecipeManager.saveRecipe(requireContext(), newRecipe)
                
                PopupUtils.showSuccessPopup(requireContext(), "Recipe saved successfully!") {
                    (activity as? DashboardActivity)?.binding?.navHome?.performClick()
                }
            } else {
                Toast.makeText(requireContext(), "Please fill name and price", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun copyImageToInternalStorage(uri: Uri): String? {
        return try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            val fileName = "recipe_${System.currentTimeMillis()}.jpg"
            val file = File(requireContext().filesDir, fileName)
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

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
