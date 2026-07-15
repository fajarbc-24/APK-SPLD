package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class PembayaranBerhasilFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_pembayaran_berhasil, container, false)

        // AKSI 1: Menyelesaikan alur pembayaran
        val btnSelesai = view.findViewById<Button>(R.id.btn_selesai)
        btnSelesai.setOnClickListener {
            // Navigasi: Setelah bayar berhasil, sistem mulai mencari teknisi terdekat
            val transaction = parentFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, MencariFragment())
            transaction.addToBackStack(null)
            transaction.commit()
        }

        return view
    }
}