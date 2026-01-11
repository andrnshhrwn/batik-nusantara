package com.pab.batik_nusantara

import android.content.Intent
import android.os.Bundle
import android.widget.EditText
import android.widget.TextView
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

class Login : AppCompatActivity() {

    private lateinit var viewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_login)

        val database = AppDatabase.getInstance(applicationContext)
        val repository = UserRepository(database.userDao())
        val sessionManager = SessionManager(applicationContext)

        val factory = UserViewModelFactory(repository, sessionManager)
        viewModel = ViewModelProvider(this, factory)[UserViewModel::class.java]

        viewModel.loginStatus.observe(this) { pesan ->
            Toast.makeText(this, pesan, Toast.LENGTH_SHORT).show()
            if (pesan == "Berhasil") {
                startActivity(Intent(this, MainActivity::class.java))
                finish()
            }
        }

        val tvForPas: TextView = findViewById(R.id.tvForPas)
        tvForPas.setOnClickListener {
            startActivity(Intent(this, ForgotPass::class.java))
        }

        val etEmail: EditText = findViewById(R.id.etEmail)
        val etPassword: EditText = findViewById(R.id.etPass)
        val btnLogin: MaterialButton = findViewById(R.id.btnLogin)

        btnLogin.setOnClickListener {
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()

            if (email.isNotEmpty() && password.isNotEmpty()) {
                viewModel.login(email, password)
            } else {
                Toast.makeText(this, "Email dan Password harus diisi", Toast.LENGTH_SHORT).show()
            }
        }

        val tvRegist: TextView = findViewById(R.id.tvRegist)
        tvRegist.setOnClickListener {
            startActivity(Intent(this, Register::class.java))
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}