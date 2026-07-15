package com.a2377500043.darurathub

import android.content.Intent // Tambahan import untuk Intent
import android.os.Bundle
import android.view.WindowManager // Tambahan import untuk WindowManager
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.constraintlayout.widget.ConstraintLayout // Tambahan import untuk ConstraintLayout

class SplashActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memaksa mode terang
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        setContentView(R.layout.activity_splash)

        // Ambil ID root layout ConstraintLayout dari XML Splash Anda
        val mainLayout = findViewById<ConstraintLayout>(R.id.main)

        // AKSI 1: Navigasi awal saat layar disentuh (Click to Start)
        mainLayout.setOnClickListener {
            // Berpindah dari layar Splash ke layar Login
            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Menutup SplashActivity agar tidak bisa kembali ke sini saat menekan tombol back
        }
    }
}