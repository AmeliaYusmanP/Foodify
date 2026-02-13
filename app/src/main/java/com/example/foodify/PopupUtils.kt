package com.example.foodify

import android.app.Dialog
import android.content.Context
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.view.Window
import android.widget.TextView
import com.google.android.material.button.MaterialButton

object PopupUtils {
    fun showSuccessPopup(context: Context, message: String, onDismiss: (() -> Unit)? = null) {
        val dialog = Dialog(context)
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(false)
        dialog.setContentView(R.layout.layout_custom_popup)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val tvTitle = dialog.findViewById<TextView>(R.id.tvPopupTitle)
        val tvMessage = dialog.findViewById<TextView>(R.id.tvPopupMessage)
        val btnOk = dialog.findViewById<MaterialButton>(R.id.btnPopupOk)

        tvTitle.text = "Success"
        tvMessage.text = message

        btnOk.setOnClickListener {
            dialog.dismiss()
            onDismiss?.invoke()
        }

        dialog.show()
    }
}
