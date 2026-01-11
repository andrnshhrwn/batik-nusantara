package com.pab.batik_nusantara

import android.os.Bundle
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.google.android.material.button.MaterialButton
import com.pab.batik_nusantara.auth.SessionManager
import com.pab.batik_nusantara.data.UserRepository
import com.pab.batik_nusantara.data.db.AppDatabase
import com.pab.batik_nusantara.viewModel.UserViewModel
import com.pab.batik_nusantara.viewModel.UserViewModelFactory

class ChangePass : AppCompatActivity() {

    private lateinit var authViewModel: UserViewModel
    private lateinit var sessionManager: SessionManager

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_change_pass)

        sessionManager = SessionManager(this)
        val dao = AppDatabase.getInstance(applicationContext).userDao()
        val repository = UserRepository(dao)
        val factory = UserViewModelFactory(repository, sessionManager)
        authViewModel = ViewModelProvider(this, factory).get(UserViewModel::class.java)

        val etNewPass = findViewById<EditText>(R.id.etNewPass)
        val etConfirmPass = findViewById<EditText>(R.id.etConfirmPass)
        val btnChange = findViewById<MaterialButton>(R.id.btnChangePass)

        authViewModel.resetStatus.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                if (it == "Password berhasil diganti") {
                    finish() // Tutup halaman dan kembali ke ProfileFragment
                }
            }
        }

        btnChange.setOnClickListener {
            val newPass = etNewPass.text.toString().trim()
            val confirmPass = etConfirmPass.text.toString().trim()

            val userId = sessionManager.getUserId()

            when {
                newPass.isEmpty() -> etNewPass.error = "Password tidak boleh kosong"
                newPass.length < 6 -> etNewPass.error = "Password minimal 6 karakter"
                newPass != confirmPass -> etConfirmPass.error = "Konfirmasi password tidak cocok"
                userId == -1 -> Toast.makeText(this, "Sesi tidak valid, silakan login ulang", Toast.LENGTH_SHORT).show()
                else -> {
                    authViewModel.reset(newPass, userId)
                }
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}