package com.a2377500043.darurathub

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.app.AppCompatDelegate

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Memaksa mode terang
        AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO)
        setContentView(R.layout.activity_register)

        val etFullName = findViewById<EditText>(R.id.et_full_name)
        val etEmail = findViewById<EditText>(R.id.et_email)
        val etPassword = findViewById<EditText>(R.id.et_password)
        val etConfirmPassword = findViewById<EditText>(R.id.et_confirm_password)
        val cbTerms = findViewById<CheckBox>(R.id.cb_terms)
        val btnRegister = findViewById<Button>(R.id.btn_register)

        // Menangani klik tombol Daftar (Register)
        btnRegister.setOnClickListener {
            val fullName = etFullName.text.toString()
            val email = etEmail.text.toString()
            val password = etPassword.text.toString()
            val confirmPassword = etConfirmPassword.text.toString()

            // AKSI 1: Validasi Input (Memastikan semua field terisi)
            if (fullName.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
                Toast.makeText(this, getString(R.string.fill_all_fields), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi: Memastikan password dan konfirmasi password sama
            if (password != confirmPassword) {
                Toast.makeText(this, getString(R.string.password_not_match), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // Validasi: Memastikan syarat dan ketentuan telah disetujui
            if (!cbTerms.isChecked) {
                Toast.makeText(this, getString(R.string.accept_terms), Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // AKSI 2: Menyimpan data pendaftaran pengguna ke SharedPreferences
            val sharedPref = getSharedPreferences("UserPrefs", MODE_PRIVATE)
            with(sharedPref.edit()) {
                putString("email", email)
                putString("password", password)
                putString("fullName", fullName)
                apply() // Menyimpan secara asynchronous
            }

            // AKSI 3: Memberikan feedback sukses dan Navigasi kembali ke halaman Login
            Toast.makeText(this, getString(R.string.register_success), Toast.LENGTH_SHORT).show()

            val intent = Intent(this, LoginActivity::class.java)
            startActivity(intent)
            finish() // Menutup halaman registrasi setelah selesai
        }
    }
}