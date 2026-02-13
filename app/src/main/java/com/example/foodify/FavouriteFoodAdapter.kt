package com.example.foodify

import android.content.Intent
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import coil.load
import com.example.foodify.databinding.ItemFavouriteFoodBinding

class FavouriteFoodAdapter(private val foodList: List<FoodItem>) :
    RecyclerView.Adapter<FavouriteFoodAdapter.FavouriteViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): FavouriteViewHolder {
        val binding = ItemFavouriteFoodBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return FavouriteViewHolder(binding)
    }

    override fun onBindViewHolder(holder: FavouriteViewHolder, position: Int) {
        val food = foodList[position]
        holder.bind(food)
        
        holder.binding.btnClickDetail.setOnClickListener {
            val intent = Intent(it.context, DetailRecipeActivity::class.java)
            intent.putExtra("EXTRA_FOOD", food)
            it.context.startActivity(intent)
        }
        
        holder.itemView.setOnClickListener {
            val intent = Intent(it.context, DetailRecipeActivity::class.java)
            intent.putExtra("EXTRA_FOOD", food)
            it.context.startActivity(intent)
        }
    }

    override fun getItemCount(): Int = foodList.size

    class FavouriteViewHolder(val binding: ItemFavouriteFoodBinding) : RecyclerView.ViewHolder(binding.root) {
        fun bind(food: FoodItem) {
            binding.tvFavFoodName.text = food.name
            binding.tvFavFoodDesc.text = food.description
            
            if (!food.imageUri.isNullOrEmpty()) {
                binding.ivFavFood.load(food.imageUri) {
                    crossfade(true)
                    placeholder(R.drawable.placeholder_bg)
                    error(R.drawable.placeholder_bg)
                }
            } else {
                binding.ivFavFood.setImageResource(food.imageResId ?: R.drawable.placeholder_bg)
            }
        }
    }
}
