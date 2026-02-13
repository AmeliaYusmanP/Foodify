package com.example.foodify

import android.content.res.ColorStateList
import android.graphics.Color
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.foodify.databinding.ActivityDashboardBinding

class DashboardActivity : AppCompatActivity() {

    lateinit var binding: ActivityDashboardBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityDashboardBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set default fragment
        loadFragment(HomeFragment(), "HOME")

        setupBottomNavigation()
    }

    private fun setupBottomNavigation() {
        binding.navHome.setOnClickListener {
            loadFragment(HomeFragment(), "HOME")
            updateNavUI("HOME")
        }

        binding.navAdd.setOnClickListener {
            loadFragment(AddDishFragment(), "ADD")
            updateNavUI("ADD")
        }

        binding.navFavourite.setOnClickListener {
            loadFragment(FavouriteFragment(), "FAV")
            updateNavUI("FAV")
        }

        binding.navProfile.setOnClickListener {
            loadFragment(ProfileFragment(), "PROFILE")
            updateNavUI("PROFILE")
        }
    }

    fun loadFragment(fragment: Fragment, tag: String) {
        val currentFragment = supportFragmentManager.findFragmentByTag(tag)
        if (currentFragment != null && currentFragment.isVisible) return

        supportFragmentManager.beginTransaction()
            .setCustomAnimations(
                R.anim.fade_in,
                R.anim.fade_out
            )
            .replace(R.id.fragmentContainer, fragment, tag)
            .commit()
    }

    fun updateNavUI(activeTag: String) {
        // Reset all
        binding.indicatorHome.visibility = View.GONE
        binding.indicatorAdd.visibility = View.GONE
        binding.indicatorFavourite.visibility = View.GONE
        binding.indicatorProfile.visibility = View.GONE

        binding.ivHome.imageTintList = ColorStateList.valueOf(Color.WHITE)
        binding.ivAdd.imageTintList = ColorStateList.valueOf(Color.WHITE)
        binding.ivFavourite.imageTintList = ColorStateList.valueOf(Color.WHITE)
        binding.ivProfile.imageTintList = ColorStateList.valueOf(Color.WHITE)

        // Set active
        when (activeTag) {
            "HOME" -> {
                binding.indicatorHome.visibility = View.VISIBLE
                binding.ivHome.imageTintList = ColorStateList.valueOf(Color.parseColor("#3E4F39"))
            }
            "ADD" -> {
                binding.indicatorAdd.visibility = View.VISIBLE
                binding.ivAdd.imageTintList = ColorStateList.valueOf(Color.parseColor("#3E4F39"))
            }
            "FAV" -> {
                binding.indicatorFavourite.visibility = View.VISIBLE
                binding.ivFavourite.imageTintList = ColorStateList.valueOf(Color.parseColor("#3E4F39"))
            }
            "PROFILE" -> {
                binding.indicatorProfile.visibility = View.VISIBLE
                binding.ivProfile.imageTintList = ColorStateList.valueOf(Color.parseColor("#3E4F39"))
            }
        }
    }
}
