package com.pab.batik_nusantara

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.IntentCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.pab.batik_nusantara.data.models.BatikEntity

class DetailBatik : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_detail_batik)

        val dataBatik =
            IntentCompat.getParcelableExtra(intent, "EXTRA_BATIK", BatikEntity::class.java)

        val ivBatik = findViewById<ImageView>(R.id.ivDestination)
        val tvTitle = findViewById<TextView>(R.id.tvBatikTitle)
        val tvAsal = findViewById<TextView>(R.id.tvAsal)
        val tvDetailsFilosofi = findViewById<TextView>(R.id.tvDetailsFilosofi)

        dataBatik?.let {
            ivBatik.setImageResource(it.imgResource)
            tvTitle.text = it.nama
            tvAsal.text = it.asal
            tvDetailsFilosofi.text = it.filosofi

            ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
                val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
                v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
                insets
            }
        }
    }
}