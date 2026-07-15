package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.ImageView
import androidx.fragment.app.Fragment

class RingkasanPembayaranFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_ringkasan_pembayaran, container, false)
        
        // Navigasi: Tombol kembali ke halaman sebelumnya
        view.findViewById<ImageView>(R.id.btn_back).setOnClickListener { parentFragmentManager.popBackStack() }
        
        // AKSI 1: Proses pembayaran
        view.findViewById<Button>(R.id.btn_pay_now).setOnClickListener {
            // Navigasi: Setelah bayar, pindah ke halaman konfirmasi Pembayaran Berhasil
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, PembayaranBerhasilFragment())
                .addToBackStack(null)
                .commit()
        }
        return view
    }
}