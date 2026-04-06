package com.example.tugas3parcel

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var etNama: EditText
    private lateinit var etNim: EditText
    private lateinit var spinnerProdi: Spinner
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnSubmit: Button
    private lateinit var etHobiLain: EditText

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        etNama = findViewById(R.id.etNama)
        etNim = findViewById(R.id.etNim)
        spinnerProdi = findViewById(R.id.spinnerProdi)
        radioGroup = findViewById(R.id.radioGroup)
        btnSubmit = findViewById(R.id.btnSubmit)
        etHobiLain = findViewById(R.id.etHobiLain)

        // 🔥 Spinner Prodi
        val prodiList = arrayOf(
            "Informatika",
            "Elektro",
            "Sipil",
            "Mesin",
            "Industri",
            "Arsitek"
        )

        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, prodiList)
        spinnerProdi.adapter = adapter

        btnSubmit.setOnClickListener {

            val nama = etNama.text.toString()
            val nim = etNim.text.toString()
            val prodi = spinnerProdi.selectedItem.toString()

            if (nama.isEmpty()) {
                etNama.error = "Nama tidak boleh kosong"
                return@setOnClickListener
            }

            if (nim.isEmpty()) {
                etNim.error = "NIM tidak boleh kosong"
                return@setOnClickListener
            }

            val selectedGenderId = radioGroup.checkedRadioButtonId
            val gender = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                "Tidak dipilih"
            }

            // 🔥 HOBI MAX 2
            val selectedHobi = mutableListOf<String>()

            val checkboxes = listOf(
                R.id.h1, R.id.h2, R.id.h3,
                R.id.h4, R.id.h5, R.id.h6
            )

            for (id in checkboxes) {
                val cb = findViewById<CheckBox>(id)
                if (cb.isChecked) {
                    selectedHobi.add(cb.text.toString())
                }
            }

            if (selectedHobi.size > 2) {
                Toast.makeText(this, "Hobi maksimal 2!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val hobiLain = etHobiLain.text.toString()
            if (hobiLain.isNotEmpty()) {
                selectedHobi.add(hobiLain)
            }

            val hobi = if (selectedHobi.isNotEmpty())
                selectedHobi.joinToString(", ")
            else
                "Tidak ada"

            val user = User(nama, nim, prodi, gender, hobi)

            val intent = Intent(this, ProfileActivity::class.java)
            intent.putExtra("DATA_USER", user)
            startActivity(intent)
        }
    }
}