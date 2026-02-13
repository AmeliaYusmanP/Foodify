package com.example.foodify

import android.app.Dialog
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.os.Bundle
import android.view.Window
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.foodify.databinding.ActivityRegisterBinding
import com.google.android.material.button.MaterialButton

class RegisterActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRegisterBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRegisterBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRegister.setOnClickListener {
            val username = binding.etUsername.text.toString()
            val email = binding.etEmail.text.toString()
            val password = binding.etPassword.text.toString()

            if (username.isNotEmpty() && email.isNotEmpty() && password.isNotEmpty()) {
                val success = UserManager.registerUser(this, UserData(username, email, password))
                if (success) {
                    showCustomDialog("Success", "Account registered successfully!", true)
                } else {
                    showCustomDialog("Error", "Email already registered!", false)
                }
            } else {
                showCustomDialog("Error", "Please fill all fields", false)
            }
        }

        binding.tvLogin.setOnClickListener {
            finish()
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
            if (isSuccess) {
                finish()
            }
        }

        dialog.show()
    }
}
