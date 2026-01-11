package com.pab.batik_nusantara

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.lifecycle.ViewModelProvider
import com.pab.batik_nusantara.auth.SessionManager
import com.pab.batik_nusantara.data.UserRepository
import com.pab.batik_nusantara.data.db.AppDatabase
import com.pab.batik_nusantara.viewModel.UserViewModel
import com.pab.batik_nusantara.viewModel.UserViewModelFactory

class ForgotPass : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_forgot_pass)

        // Inisialisasi Database dan Repository
        val dao = AppDatabase.getInstance(applicationContext).userDao()
        val repository = UserRepository(dao)
        val sessionManager = SessionManager(this)

        val factory = UserViewModelFactory(repository, sessionManager)
        val authViewModel = ViewModelProvider(this, factory).get(UserViewModel::class.java)

        // inisialisasi variable
        val inputEmail = findViewById<EditText>(R.id.etEmail)
        val btnCheckEmail: TextView = findViewById(R.id.btnCheckEmail)

        authViewModel.navigationEvent.observe(this) { userId ->
            userId?.let {
                val intent = Intent(this, ResetPass::class.java)
                intent.putExtra("EXTRA_USER_ID", it)
                startActivity(intent)

                authViewModel.onNavigated()
            }
        }

        // jika email tidak ditemukan
        authViewModel.checkEmailStatus.observe(this) { message ->
            message?.let {
                Toast.makeText(this, it, Toast.LENGTH_SHORT).show()

                authViewModel.checkEmailStatus.value = null
            }
        }

        btnCheckEmail.setOnClickListener {
            val email = inputEmail.text.toString().trim()

            if (email.isEmpty()) {
                inputEmail.error = "Email tidak boleh kosong"
                return@setOnClickListener
            }

            if (!email.contains("@")) {
                inputEmail.error = "Email tidak valid"
                return@setOnClickListener
            }

            authViewModel.forget(email)
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}