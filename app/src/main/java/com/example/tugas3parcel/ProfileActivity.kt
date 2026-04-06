package com.example.tugas3parcel

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ProfileActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_profile)

        val tvNama = findViewById<TextView>(R.id.tvNama)
        val tvNim = findViewById<TextView>(R.id.tvNim)
        val tvProdi = findViewById<TextView>(R.id.tvProdi)
        val tvGender = findViewById<TextView>(R.id.tvGender)
        val tvHobi = findViewById<TextView>(R.id.tvHobi)

        val user = if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("DATA_USER", User::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra<User>("DATA_USER")
        }

        if (user != null) {
            tvNama.text = "Nama: ${user.nama}"
            tvNim.text = "NIM: ${user.nim}"
            tvProdi.text = "Prodi: ${user.prodi}"
            tvGender.text = "Gender: ${user.gender}"
            tvHobi.text = "Hobi: ${user.hobi}"
        } else {
            tvNama.text = "Data tidak ditemukan"
        }

        user?.let {
            tvNama.text = "Nama: ${it.nama}"
            tvNim.text = "NIM: ${it.nim}"
            tvProdi.text = "Prodi: ${it.prodi}"
            tvGender.text = "Gender: ${it.gender}"
            tvHobi.text = "Hobi: ${it.hobi}"
        }
    }
}