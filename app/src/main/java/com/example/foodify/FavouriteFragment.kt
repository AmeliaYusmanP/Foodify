package com.example.foodify

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodify.databinding.FragmentFavouriteBinding

class FavouriteFragment : Fragment() {

    private var _binding: FragmentFavouriteBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentFavouriteBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()

        binding.btnBack.setOnClickListener {
            (activity as? DashboardActivity)?.let {
                it.binding.navHome.performClick()
            }
        }
    }

    private fun setupRecyclerView() {
        val favList = RecipeManager.getFavouriteRecipes(requireContext())
        if (favList.isEmpty()) {
            binding.tvEmpty.visibility = View.VISIBLE
            binding.rvFavourite.visibility = View.GONE
        } else {
            binding.tvEmpty.visibility = View.GONE
            binding.rvFavourite.visibility = View.VISIBLE
            val adapter = FavouriteFoodAdapter(favList)
            binding.rvFavourite.layoutManager = LinearLayoutManager(requireContext())
            binding.rvFavourite.adapter = adapter
        }
    }

    override fun onResume() {
        super.onResume()
        setupRecyclerView()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
