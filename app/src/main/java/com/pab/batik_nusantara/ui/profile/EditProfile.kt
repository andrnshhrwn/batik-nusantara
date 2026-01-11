package com.pab.batik_nusantara.ui.profile

import android.graphics.BitmapFactory
import android.net.Uri
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.button.MaterialButton
import com.google.android.material.imageview.ShapeableImageView
import com.pab.batik_nusantara.R
import com.pab.batik_nusantara.auth.SessionManager
import com.pab.batik_nusantara.data.UserRepository
import com.pab.batik_nusantara.data.db.AppDatabase
import com.pab.batik_nusantara.viewModel.UserViewModel
import com.pab.batik_nusantara.viewModel.UserViewModelFactory
import java.io.File
import java.io.FileOutputStream

class EditProfile : AppCompatActivity() {
    private lateinit var viewModel: UserViewModel
    private lateinit var sessionManager: SessionManager
    private lateinit var ivProfile: ShapeableImageView
    private var internalImagePath: String? = null

    private val getImageAction = registerForActivityResult(ActivityResultContracts.GetContent()) { uri ->
        uri?.let {
            ivProfile.setImageURI(it)
            internalImagePath = saveImageToInternalStorage(it)
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_edit_profile)

        sessionManager = SessionManager(this)
        val database = AppDatabase.getInstance(applicationContext)
        val repository = UserRepository(database.userDao())
        val factory = UserViewModelFactory(repository, sessionManager)
        viewModel = ViewModelProvider(this, factory)[UserViewModel::class.java]

        ivProfile = findViewById(R.id.ivProfilePicture)
        val etFName = findViewById<EditText>(R.id.etFName)
        val etEmail = findViewById<EditText>(R.id.etEmail)
        val btnSave = findViewById<MaterialButton>(R.id.btnChangePass)
        val btnEditPhoto = findViewById<TextView>(R.id.tvEditProfileImg)

        etFName.setText(sessionManager.getUserName())
        etEmail.setText(sessionManager.getUserEmail())
        loadProfileImage()

        btnEditPhoto.setOnClickListener { getImageAction.launch("image/*") }

        btnSave.setOnClickListener {
            val name = etFName.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val userId = sessionManager.getUserId()

            if (name.isNotEmpty() && email.isNotEmpty()) {
                viewModel.updateUser(name, email, userId, internalImagePath)
            }
        }

        viewModel.updateStatus.observe(this) { status ->
            if (status == "Data User Berhasil Diganti") {
                Toast.makeText(this, status, Toast.LENGTH_SHORT).show()
                finish()
            }
        }
    }

    private fun saveImageToInternalStorage(uri: Uri): String? {
        return try {
            val oldPath = sessionManager.getProfileImage()
            if (!oldPath.isNullOrEmpty()) File(oldPath).delete()

            val inputStream = contentResolver.openInputStream(uri)
            val fileName = "profile_${System.currentTimeMillis()}.jpg"
            val file = File(filesDir, fileName)
            val outputStream = FileOutputStream(file)

            inputStream?.copyTo(outputStream)
            inputStream?.close()
            outputStream.close()

            file.absolutePath
        } catch (e: Exception) {
            null
        }
    }

    private fun loadProfileImage() {
        val path = sessionManager.getProfileImage()
        if (!path.isNullOrEmpty()) {
            val imgFile = File(path)
            if (imgFile.exists()) {
                val bitmap = BitmapFactory.decodeFile(imgFile.absolutePath)
                ivProfile.setImageBitmap(bitmap)
            }
        }
    }
}