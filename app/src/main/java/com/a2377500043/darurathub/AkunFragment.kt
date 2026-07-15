package com.a2377500043.darurathub

import android.content.Intent
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class AkunFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_akun, container, false)

        // Mengambil referensi UI untuk Nama dan Nomor Telepon
        val tvName = view.findViewById<TextView>(R.id.tv_profile_name)
        val tvPhone = view.findViewById<TextView>(R.id.tv_profile_phone)

        // Mengambil data pendaftaran dari SharedPreferences
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", AppCompatActivity.MODE_PRIVATE)
        val registeredName = sharedPref.getString("fullName", "Gigis")
        val registeredEmail = sharedPref.getString("email", "gigis@example.com")
        
        // Memperbarui tampilan nama di halaman Akun
        tvName.text = registeredName
        
        // Menampilkan email di kolom telepon (sebagai identitas unik user)
        tvPhone.text = registeredEmail

        // AKSI 1: Fitur Keluar dari Akun (Logout)
        val btnLogout = view.findViewById<LinearLayout>(R.id.btn_logout)
        btnLogout.setOnClickListener {
            // Memberikan feedback berupa Toast saat berhasil keluar
            Toast.makeText(requireContext(), "Berhasil Keluar", Toast.LENGTH_SHORT).show()

            // AKSI 2: Navigasi kembali ke LoginActivity
            val intent = Intent(requireContext(), LoginActivity::class.java)
            
            // AKSI 3: Membersihkan backstack agar pengguna tidak bisa kembali ke menu utama setelah logout
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }

        return view
    }
}