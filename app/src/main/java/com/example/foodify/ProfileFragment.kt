package com.example.foodify

import android.app.Dialog
import android.content.Context
import android.content.Intent
import android.graphics.Color
import android.graphics.drawable.ColorDrawable
import android.net.Uri
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.view.Window
import android.widget.EditText
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.fragment.app.Fragment
import coil.load
import coil.transform.CircleCropTransformation
import com.example.foodify.databinding.FragmentProfileBinding
import com.google.android.material.button.MaterialButton
import java.io.File
import java.io.FileOutputStream

class ProfileFragment : Fragment() {

    private var _binding: FragmentProfileBinding? = null
    private val binding get() = _binding!!
    
    private val pickImage = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        if (uri != null) {
            val internalUri = copyImageToInternalStorage(uri)
            if (internalUri != null) {
                val activeUser = UserManager.getActiveUser(requireContext())
                activeUser?.let {
                    it.profileImageUri = internalUri
                    UserManager.updateActiveUser(requireContext(), it)
                    loadProfileImage(internalUri)
                    PopupUtils.showSuccessPopup(requireContext(), "Profile picture updated!")
                }
            }
        }
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentProfileBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        loadUserData()

        binding.btnBack.setOnClickListener {
            (activity as? DashboardActivity)?.binding?.navHome?.performClick()
        }

        binding.btnChangeImage.setOnClickListener {
            pickImage.launch("image/*")
        }

        binding.btnChangeName.setOnClickListener {
            showEditNameDialog()
        }

        binding.btnLogout.setOnClickListener {
            logout()
        }
    }

    private fun loadUserData() {
        val activeUser = UserManager.getActiveUser(requireContext())
        if (activeUser != null) {
            binding.tvUsername.text = activeUser.username
            binding.tvEmail.text = activeUser.email
            
            if (activeUser.profileImageUri != null) {
                loadProfileImage(activeUser.profileImageUri!!)
            } else {
                binding.ivProfile.setImageResource(R.drawable.ic_profile)
                binding.ivProfile.setPadding(40, 40, 40, 40)
            }
        }
    }

    private fun loadProfileImage(uriString: String) {
        binding.ivProfile.load(uriString) {
            crossfade(true)
            transformations(CircleCropTransformation())
            listener(onSuccess = { _, _ ->
                binding.ivProfile.imageTintList = null
                binding.ivProfile.setPadding(0, 0, 0, 0)
            })
        }
    }

    private fun showEditNameDialog() {
        val dialog = Dialog(requireContext())
        dialog.requestWindowFeature(Window.FEATURE_NO_TITLE)
        dialog.setCancelable(true)
        dialog.setContentView(R.layout.layout_edit_name_popup)
        dialog.window?.setBackgroundDrawable(ColorDrawable(Color.TRANSPARENT))

        val etNewName = dialog.findViewById<EditText>(R.id.etNewUsername)
        val btnSave = dialog.findViewById<MaterialButton>(R.id.btnSaveName)
        val btnCancel = dialog.findViewById<MaterialButton>(R.id.btnCancel)

        etNewName.setText(binding.tvUsername.text)

        btnSave.setOnClickListener {
            val newName = etNewName.text.toString()
            if (newName.isNotEmpty()) {
                val activeUser = UserManager.getActiveUser(requireContext())
                activeUser?.let {
                    val updatedUser = it.copy(username = newName)
                    UserManager.updateActiveUser(requireContext(), updatedUser)
                    binding.tvUsername.text = newName
                    dialog.dismiss()
                    PopupUtils.showSuccessPopup(requireContext(), "Username updated successfully!")
                }
            } else {
                Toast.makeText(requireContext(), "Please enter a username", Toast.LENGTH_SHORT).show()
            }
        }

        btnCancel.setOnClickListener {
            dialog.dismiss()
        }

        dialog.show()
    }

    private fun copyImageToInternalStorage(uri: Uri): String? {
        return try {
            val inputStream = requireContext().contentResolver.openInputStream(uri)
            val fileName = "profile_${System.currentTimeMillis()}.jpg"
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

    private fun logout() {
        UserManager.logout(requireContext())
        val intent = Intent(requireContext(), LoginActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        requireActivity().finish()
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
