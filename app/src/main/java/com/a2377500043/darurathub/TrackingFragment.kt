package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import androidx.fragment.app.Fragment

class TrackingFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_tracking, container, false)
        
        // AKSI 1: Navigasi ke fitur Chat
        view.findViewById<Button>(R.id.btn_chat).setOnClickListener {
            // Pengguna ingin berkomunikasi dengan teknisi
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, PesananFragment())
                .addToBackStack(null)
                .commit()
        }

        // AKSI 2: Menyelesaikan pengerjaan layanan
        view.findViewById<Button>(R.id.btn_selesai).setOnClickListener {
            // Setelah layanan selesai, arahkan pengguna untuk memberikan rating
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, BeriRatingFragment())
                .addToBackStack(null)
                .commit()
        }
        return view
    }
}