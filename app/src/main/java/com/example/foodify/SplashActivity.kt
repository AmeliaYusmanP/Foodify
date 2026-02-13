package com.example.foodify

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_splash)

        // Cek apakah ada user yang sedang login (Session)
        val activeUser = UserManager.getActiveUser(this)

        Handler(Looper.getMainLooper()).postDelayed({
            if (activeUser != null) {
                // Jika sudah login, langsung ke Dashboard
                startActivity(Intent(this, DashboardActivity::class.java))
            } else {
                // Jika belum, ke halaman Onboarding
                startActivity(Intent(this, MainActivity::class.java))
            }
            finish()
        }, 2000)
    }
}
