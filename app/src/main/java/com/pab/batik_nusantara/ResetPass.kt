package com.pab.batik_nusantara

import android.content.Intent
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

class ResetPass : AppCompatActivity() {

    private lateinit var authViewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_reset_pass)

        val userId = intent.getIntExtra("EXTRA_USER_ID", -1)

        if (userId == -1) {
            Toast.makeText(this, "Terjadi kesalahan, silakan coba lagi", Toast.LENGTH_SHORT).show()
            finish()
        }

        val dao = AppDatabase.getInstance(applicationContext).userDao()
        val repository = UserRepository(dao)
        val sessionManager = SessionManager(this)
        val factory = UserViewModelFactory(repository, sessionManager)
        authViewModel = ViewModelProvider(this, factory).get(UserViewModel::class.java)

        val etNewPass = findViewById<EditText>(R.id.etNewPass)
        val etConfirmPass = findViewById<EditText>(R.id.etConfirmPass)
        val btnReset = findViewById<MaterialButton>(R.id.btnResetPass)

        authViewModel.resetStatus.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()
                if (it == "Password berhasil diganti") {
                    // Pindah ke Login dan bersihkan tumpukan activity
                    val intent = Intent(this, Login::class.java)
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
                    startActivity(intent)
                }
            }
        }

        btnReset.setOnClickListener {
            val newPass = etNewPass.text.toString().trim()
            val confirmPass = etConfirmPass.text.toString().trim()

            when {
                newPass.isEmpty() -> etNewPass.error = "Password baru tidak boleh kosong"
                newPass.length < 6 -> etNewPass.error = "Password minimal 6 karakter"
                newPass != confirmPass -> etConfirmPass.error = "Konfirmasi password tidak cocok"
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