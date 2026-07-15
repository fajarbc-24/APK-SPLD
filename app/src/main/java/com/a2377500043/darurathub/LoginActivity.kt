package com.a2377500043.darurathub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memaksa mode terang
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        setContentView(R.layout.activity_login)

        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val cbRemember = findViewById<CheckBox>(R.id.cb_remember)
        val btnLogin = findViewById<Button>(R.id.btn_login)
        val btnToRegister = findViewById<Button>(R.id.btn_to_register)

        // Menangani klik tombol Login
        btnLogin.setOnClickListener {
            val emailInput = etEmail.text.toString()
            val passwordInput = etPassword.text.toString()

            // AKSI 1: Validasi Input (Memastikan field tidak kosong)
            if (emailInput.isNotEmpty() && passwordInput.isNotEmpty()) {
                
                // AKSI 2: Menggunakan SharedPreferences untuk mengambil data user yang terdaftar
                val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
                val registeredEmail = sharedPref.getString("email", null)
                val registeredPassword = sharedPref.getString("password", null)

                // Validasi Checkbox Remember Me
                if (!cbRemember.isChecked) {
                    Toast.makeText(this, getString(R.string.check_remember_me), Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Mengecek apakah email dan password sesuai dengan yang tersimpan
                if (emailInput == registeredEmail && passwordInput == registeredPassword) {
                    // AKSI 3: Feedback Toast sukses dan Navigasi ke Halaman Utama (MainActivity)
                    Toast.makeText(this, getString(R.string.login_success), Toast.LENGTH_SHORT).show()
                    
                    val intent = Intent(this, MainActivity::class.java)
                    startActivity(intent)
                    finish() // Menutup LoginActivity agar tidak bisa kembali dengan tombol back
                } else {
                    // Feedback jika kredensial salah
                    Toast.makeText(this, getString(R.string.wrong_credentials), Toast.LENGTH_SHORT).show()
                }
            } else {
                // Feedback jika ada field yang kosong
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
            }
        }

        // Navigasi ke halaman pendaftaran (RegisterActivity)
        btnToRegister.setOnClickListener {
            val intent = Intent(this, RegisterActivity::class.java)
            startActivity(intent)
        }
    }
}