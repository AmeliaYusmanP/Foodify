package com.example.foodify

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.foodify.databinding.FragmentHomeBinding

class HomeFragment : Fragment() {

    private var _binding: FragmentHomeBinding? = null
    private val binding get() = _binding!!
    private lateinit var foodAdapter: FoodAdapter

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentHomeBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val activeUser = UserManager.getActiveUser(requireContext())
        val username = activeUser?.username ?: "User"
        binding.tvWelcome.text = "Welcome, $username"

        setupRecyclerView()
        setupSearch()
    }

    private fun setupRecyclerView() {
        val foodList = RecipeManager.getRecipes(requireContext())
        foodAdapter = FoodAdapter(foodList)
        binding.rvFood.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = foodAdapter
        }
    }

    private fun setupSearch() {
        binding.etSearch.addTextChangedListener(object : TextWatcher {
            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}
            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {
                foodAdapter.filter(s.toString())
            }
            override fun afterTextChanged(s: Editable?) {}
        })
    }

    override fun onResume() {
        super.onResume()
        // Refresh data and welcome message when returning to home
        val activeUser = UserManager.getActiveUser(requireContext())
        binding.tvWelcome.text = "Welcome, ${activeUser?.username ?: "User"}"
        
        val foodList = RecipeManager.getRecipes(requireContext())
        foodAdapter.updateData(foodList)
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
