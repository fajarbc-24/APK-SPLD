package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import androidx.fragment.app.Fragment

class MencariFragment : Fragment() {
    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View? {
        val view = inflater.inflate(R.layout.fragment_mencari, container, false)
        
        // AKSI 1: Simulasi pencarian teknisi via Radar
        view.findViewById<ImageView>(R.id.iv_radar).setOnClickListener {
            // Navigasi: Jika radar diklik, diasumsikan teknisi ditemukan dan masuk ke layar Tracking
            parentFragmentManager.beginTransaction()
                .replace(R.id.fragment_container, TrackingFragment())
                .addToBackStack(null)
                .commit()
        }
        return view
    }
}