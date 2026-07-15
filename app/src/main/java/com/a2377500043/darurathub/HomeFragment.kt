package com.a2377500043.darurathub

import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.LinearLayout
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class HomeFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_home, container, false)

        // AKSI: Mengambil data nama pendaftaran dari SharedPreferences
        val tvGreeting = view.findViewById<TextView>(R.id.tv_greeting)
        val sharedPref = requireActivity().getSharedPreferences("UserPrefs", AppCompatActivity.MODE_PRIVATE)
        val registeredName = sharedPref.getString("fullName", "Gigis")
        
        // Memperbarui sapaan nama di halaman Home
        tvGreeting.text = "Hi, $registeredName"

        // Menangani klik pada menu "Mekanik"
        val btnMekanik = view.findViewById<LinearLayout>(R.id.btn_mekanik)
        btnMekanik.setOnClickListener {
            // Navigasi: Pindah ke halaman Pilih Layanan saat menu mekanik dipilih
            val transaction = parentFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, PilihLayananFragment())
            transaction.addToBackStack(null) // Menambahkan ke backstack agar bisa kembali
            transaction.commit()
        }

        return view
    }
}