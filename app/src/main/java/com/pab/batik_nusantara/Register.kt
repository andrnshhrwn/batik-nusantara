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

class Register : AppCompatActivity() {

    private lateinit var viewModel: UserViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_register)

        val database = AppDatabase.getInstance(applicationContext)
        val repository = UserRepository(database.userDao())
        val sessionManager = SessionManager(applicationContext)
        val factory = UserViewModelFactory(repository, sessionManager)
        viewModel = ViewModelProvider(this, factory)[UserViewModel::class.java]

        val etFname: EditText = findViewById(R.id.etFname)
        val etEmail: EditText = findViewById(R.id.etEmail)
        val etPass: EditText = findViewById(R.id.etPass)
        val btnRegister: MaterialButton = findViewById(R.id.btnRegister)
        val tvLogin: TextView = findViewById(R.id.tvLogin)

        tvLogin.setOnClickListener {
            startActivity(Intent(this, Login::class.java))
            finish()
        }

        btnRegister.setOnClickListener {
            val name = etFname.text.toString().trim()
            val email = etEmail.text.toString().trim()
            val pass = etPass.text.toString().trim()

            if (name.isNotEmpty() && email.isNotEmpty() && pass.isNotEmpty()) {
                viewModel.register(name, email, pass)
            } else {
                Toast.makeText(this, "Harap isi semua kolom", Toast.LENGTH_SHORT).show()
            }
        }

        viewModel.registStatus.observe(this) { status ->
            Toast.makeText(this, status, Toast.LENGTH_SHORT).show()
            if (status == "Registrasi Berhasil") {
                startActivity(Intent(this, Login::class.java))
                finish()
            }
        }

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }
    }
}