package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.fragment.app.Fragment

class KonfirmasiLokasiFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_konfirmasi_lokasi, container, false)
        
        // Navigasi: Tombol kembali ke halaman sebelumnya
        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener { parentFragmentManager.popBackStack() }
        
        // AKSI 1: Navigasi setelah konfirmasi lokasi
        view.findViewById<Button>(R.id.btn_use_location).setOnClickListener {
            // Pengguna menyetujui lokasi dan diarahkan ke Detail Permintaan
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, DetailPermintaanFragment())
                .addToBackStack(null)
                .commit()
        }
        return view
    }
}