package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import android.widget.Toast
import androidx.appcompat.widget.SwitchCompat
import androidx.fragment.app.Fragment

class DetailPermintaanFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_detail_permintaan, container, false)
        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener { parentFragmentManager.popBackStack() }
        
        val btnNext = view.findViewById<Button>(R.id.btn_next)
        val switchUrgent = view.findViewById<SwitchCompat>(R.id.switch_urgent)
        
        // Menangani klik tombol Lanjutkan
        btnNext.setOnClickListener {
            // Validasi: Mengecek apakah pengguna sudah menyetujui prioritas permintaan (Switch dicentang)
            if (switchUrgent.isChecked) {
                // Jika sudah dicentang, pindah ke halaman Ringkasan Pembayaran
                parentFragmentManager.beginTransaction()
                    .replace(R.id.fragment_container, RingkasanPembayaranFragment())
                    .addToBackStack(null)
                    .commit()
            } else {
                // Jika belum dicentang, tampilkan pesan peringatan menggunakan Toast
                Toast.makeText(requireContext(), "Harap setujui prioritas permintaan Anda", Toast.LENGTH_SHORT).show()
            }
        }
        return view
    }
}