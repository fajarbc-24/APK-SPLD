package com.a2377500043.darurathub

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.Button
import android.widget.EditText
import android.widget.ImageView
import android.widget.Toast
import androidx.fragment.app.Fragment

class BeriRatingFragment : Fragment() {

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View? {
        val view = inflater.inflate(R.layout.fragment_beri_rating, container, false)

        val etReview = view.findViewById<EditText>(R.id.et_review)
        val btnKirim = view.findViewById<Button>(R.id.btn_kirim_ulasan)
        val stars = view.findViewById<android.widget.LinearLayout>(R.id.ll_stars)

        // AKSI 1: Interaksi pemilihan rating bintang
        var selectedRating = 5 // Nilai default rating
        for (i in 0 until stars.childCount) {
            val star = stars.getChildAt(i) as ImageView
            star.setOnClickListener {
                // Mengatur rating berdasarkan bintang yang diklik
                selectedRating = i + 1
                // Feedback Toast kepada pengguna mengenai rating yang dipilih
                Toast.makeText(context, "Rating: $selectedRating Bintang", Toast.LENGTH_SHORT).show()
            }
        }

        btnKirim.setOnClickListener {
            val reviewText = etReview.text.toString()

            // AKSI 2: Validasi Input (Ulasan tidak boleh kosong)
            if (reviewText.isEmpty()) {
                // Menampilkan Toast jika user mencoba mengirim ulasan kosong
                Toast.makeText(context, "Harap tulis ulasan Anda", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // AKSI 3: Feedback sukses dan Navigasi kembali ke Riwayat
            Toast.makeText(context, "Terima kasih atas ulasan Anda!", Toast.LENGTH_LONG).show()

            val transaction = parentFragmentManager.beginTransaction()
            transaction.replace(R.id.fragment_container, RiwayatFragment())
            transaction.addToBackStack(null)
            transaction.commit()
        }

        return view
    }
}