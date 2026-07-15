package com.a2377500043.darurathub

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memaksa aplikasi menggunakan mode terang agar teks tetap hitam
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        setContentView(R.layout.activity_main)

        val bottomNavigation = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // AKSI 1: Navigasi Utama menggunakan BottomNavigationView
        // Menampilkan HomeFragment sebagai halaman awal saat aplikasi dibuka
        if (savedInstanceState == null) {
            loadFragment(HomeFragment())
        }

        // Mengatur listener untuk perpindahan antar menu navigasi bawah
        bottomNavigation.setOnItemSelectedListener { item ->
            val fragment: Fragment = when (item.itemId) {
                R.id.nav_home -> HomeFragment()      // Menu Home
                R.id.nav_riwayat -> RiwayatFragment() // Menu Riwayat
                R.id.nav_pesan -> PesananFragment()   // Menu Pesan/Chat
                R.id.nav_akun -> AkunFragment()     // Menu Akun/Profil
                else -> HomeFragment()
            }
            loadFragment(fragment)
            true
        }
    }

    /**
     * Fungsi untuk mengganti fragment di dalam container
     * Kegunaan: Memudahkan manajemen pergantian layar tanpa menutup Activity utama
     */
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}