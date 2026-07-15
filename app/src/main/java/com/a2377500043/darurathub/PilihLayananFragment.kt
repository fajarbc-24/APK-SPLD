package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.LinearLayout
import androidx.fragment.app.Fragment

class PilihLayananFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_pilih_layanan, container, false)

        // Navigasi: Tombol kembali ke halaman sebelumnya
        val btnBack = view.findViewById<ImageView>(R.id.btn_back)
        btnBack.setOnClickListener {
            parentFragmentManager.popBackStack()
        }

        // Menangani pemilihan layanan "Aki Mati"
        val btnAki = view.findViewById<LinearLayout>(R.id.btn_layanan_aki)
        btnAki.setOnClickListener {
            // Navigasi: Setelah memilih layanan, pengguna diarahkan ke halaman Konfirmasi Lokasi
            val transaction = parentFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, KonfirmasiLokasiFragment())
            transaction.addToBackStack(null)
            transaction.commit()
        }

        return view
    }
}