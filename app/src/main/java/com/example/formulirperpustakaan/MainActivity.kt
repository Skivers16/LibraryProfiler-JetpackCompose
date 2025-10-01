package com.example.formulirperpustakaan // <- PASTIKAN NAMA PACKAGE INI SESUAI

import android.content.Intent
import android.os.Bundle
import android.widget.ArrayAdapter
import android.widget.AutoCompleteTextView
import android.widget.Button
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.textfield.TextInputEditText

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // 1. Menyiapkan dropdown untuk Jabatan
        setupJabatanDropdown()

        // 2. Menyiapkan dropdown untuk Gender (YANG BARU)
        setupGenderDropdown()

        // 3. Memberi fungsi pada tombol Simpan
        val btnSave = findViewById<Button>(R.id.btn_save)
        btnSave.setOnClickListener {
            collectAndSendData()
        }
    }

    private fun setupJabatanDropdown() {
        val jabatanOptions = listOf("Mahasiswa", "Dosen", "Staf", "Umum")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, jabatanOptions)
        findViewById<AutoCompleteTextView>(R.id.act_jabatan).setAdapter(adapter)
    }

    // FUNGSI BARU untuk dropdown Gender
    private fun setupGenderDropdown() {
        val genderOptions = listOf("Male", "Female")
        val adapter = ArrayAdapter(this, android.R.layout.simple_dropdown_item_1line, genderOptions)
        findViewById<AutoCompleteTextView>(R.id.act_gender).setAdapter(adapter)
    }

    private fun collectAndSendData() {
        // Ambil referensi ke semua komponen input
        val etUsername = findViewById<TextInputEditText>(R.id.et_username)
        val actJabatan = findViewById<AutoCompleteTextView>(R.id.act_jabatan)
        val actGender = findViewById<AutoCompleteTextView>(R.id.act_gender) // Ganti dari RadioGroup
        val etEmail = findViewById<TextInputEditText>(R.id.et_email)

        // Ambil data dari setiap komponen
        val username = etUsername.text.toString()
        val jabatan = actJabatan.text.toString()
        val gender = actGender.text.toString() // CARA PENGAMBILAN GENDER DIPERBARUI
        val email = etEmail.text.toString()

        // Validasi: Pastikan semua field terisi
        if (username.isBlank() || jabatan.isBlank() || gender.isBlank() || email.isBlank()) {
            Toast.makeText(this, "Harap isi semua data!", Toast.LENGTH_SHORT).show()
            return // Hentikan fungsi jika ada data yang kosong
        }

        // Membuat Intent untuk pindah ke DisplayActivity
        val intent = Intent(this, DisplayActivity::class.java)

        // Menambahkan data ke Intent
        intent.putExtra("EXTRA_USERNAME", username)
        intent.putExtra("EXTRA_JABATAN", jabatan)
        intent.putExtra("EXTRA_GENDER", gender)
        intent.putExtra("EXTRA_EMAIL", email)

        // Memulai activity baru
        startActivity(intent)
    }
}