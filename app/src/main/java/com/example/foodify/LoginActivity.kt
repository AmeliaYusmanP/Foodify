package com.example.foodify

import android.app.Dialog
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.foodify.databinding.ActivityLoginBinding
import com.google.android.material.button.MaterialButton

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnLogin.setOnClickListener {
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                val user = UserManager.loginUser(this, email, password)
                if (user != null) {
                    val dialog = Dialog(this)
                    dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
                    dialog.setCancelable(false)
                    dialog.setContentView(R.layout.layout_custom_popup)
                    dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

                    val tvTitle = dialog.findViewById<TextView>(R.id.tvPopupTitle)
                    val tvMessage = dialog.findViewById<TextView>(R.id.tvPopupMessage)
                    val btnOk = dialog.findViewById<MaterialButton>(R.id.btnPopupOk)

                    tvTitle.text = "Success"
                    tvMessage.text = "Login successful! Welcome back, ${user.username}"

                    btnOk.setOnClickListener {
                        dialog.dismiss()
                        startActivity(Intent(this, DashboardActivity::class.java))
                        finish()
                    }
                    dialog.show()
                } else {
                    showCustomDialog("Error", "Invalid email or password", false)
                }
            } else {
                showCustomDialog("Error", "Please fill all fields", false)
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }

    private fun showCustomDialog(title: String, message: String, isSuccess: Boolean) {
        val dialog = Dialog(this)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.layout_custom_popup)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val tvTitle = dialog.findViewById<TextView>(R.id.tvPopupTitle)
        val tvMessage = dialog.findViewById<TextView>(R.id.tvPopupMessage)
        val btnOk = dialog.findViewById<MaterialButton>(R.id.btnPopupOk)

        tvTitle.text = title
        tvMessage.text = message

        btnOk.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }
}
