package com.example.foodify

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.foodify.databinding.ItemFoodBinding
import java.text.NumberFormat
import java.util.Locale

class FoodAdapter(private var foodList: List<FoodItem>) :
    RecyclerView.Adapter<FoodAdapter.FoodViewHolder>() {

    private var filteredList: List<FoodItem> = foodList

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FoodViewHolder {
        val binding = ItemFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FoodViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FoodViewHolder, position: Int) {
        val food = filteredList[position]
        holder.bind(food)
        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, DetailRecipeActivity::class.java)
            intent.putExtra("EXTRA_FOOD", food)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = filteredList.size

    fun filter(query: String) {
        filteredList = if (query.isEmpty()) {
            foodList
        } else {
            foodList.filter {
                it.name.contains(query, ignoreCase = true) ||
                        it.description.contains(query, ignoreCase = true)
            }
        }
        notifyDataSetChanged()
    }

    fun updateData(newList: List<FoodItem>) {
        foodList = newList
        filteredList = newList
        notifyDataSetChanged()
    }

    class FoodViewHolder(private val binding: ItemFoodBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(food: FoodItem) {
            binding.tvFoodName.text = food.name
            binding.tvFoodDescription.text = food.description
            
            // Format Price
            val formatter = NumberFormat.getCurrencyInstance(Locale("in", "ID"))
            formatter.maximumFractionDigits = 0
            binding.tvFoodPrice.text = formatter.format(food.price).replace("Rp", "Rp ")

            // Load Image with neutral placeholder
            if (!food.imageUri.isNullOrEmpty()) {
                binding.ivFood.load(food.imageUri) {
                    crossfade(true)
                    placeholder(R.drawable.placeholder_bg)
                    error(R.drawable.placeholder_bg)
                }
            } else {
                binding.ivFood.setImageResource(food.imageResId ?: R.drawable.placeholder_bg)
            }
        }
    }
}
