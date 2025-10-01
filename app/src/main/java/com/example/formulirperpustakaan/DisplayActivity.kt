package com.example.formulirperpustakaan // <- PASTIKAN NAMA PACKAGE SESUAI

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.appbar.MaterialToolbar

class DisplayActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_display)

        // Memberi fungsi pada tombol kembali di Toolbar
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar_display)
        toolbar.setNavigationOnClickListener {
            finish() // Menutup halaman ini dan kembali
        }

        // Mengambil data yang dikirim dari MainActivity
        val username = intent.getStringExtra("EXTRA_USERNAME")
        val jabatan = intent.getStringExtra("EXTRA_JABATAN")
        val gender = intent.getStringExtra("EXTRA_GENDER")
        val email = intent.getStringExtra("EXTRA_EMAIL")

        // Mencari komponen TextView dari layout
        val tvUsernameResult = findViewById<TextView>(R.id.tv_username_result)
        val tvJabatanResult = findViewById<TextView>(R.id.tv_jabatan_result)
        val tvGenderResult = findViewById<TextView>(R.id.tv_gender_result)
        val tvEmailResult = findViewById<TextView>(R.id.tv_email_result)

        // Menampilkan data yang diterima ke TextView yang sesuai
        tvUsernameResult.text = username
        tvJabatanResult.text = jabatan
        tvGenderResult.text = gender
        tvEmailResult.text = email
    }
}