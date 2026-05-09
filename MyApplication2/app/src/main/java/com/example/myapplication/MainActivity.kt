package com.example.myapplication

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Hubungkan variabel dengan ID di XML
        val etUsername = findViewById<EditText>(R.id.etUsername)
        val etPassword = findViewById<EditText>(R.id.etPassword)
        val etConfirmPassword = findViewById<EditText>(R.id.etConfirmPassword)
        val etFullName = findViewById<EditText>(R.id.etFullName)
        val btnSubmit = findViewById<Button>(R.id.btnSubmit)

        btnSubmit.setOnClickListener {
            val username = etUsername.text.toString().trim()
            val password = etPassword.text.toString().trim()
            val confirm = etConfirmPassword.text.toString().trim()
            val fullName = etFullName.text.toString().trim()

            // 1. Proteksi Empty (Warning jika ada yang kosong)
            if (username.isEmpty() || password.isEmpty() || confirm.isEmpty() || fullName.isEmpty()) {
                if (username.isEmpty()) etUsername.error = "Harus diisi!"
                if (password.isEmpty()) etPassword.error = "Harus diisi!"
                if (confirm.isEmpty()) etConfirmPassword.error = "Harus diisi!"
                if (fullName.isEmpty()) etFullName.error = "Harus diisi!"

                Toast.makeText(this, "Lengkapi data kamu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 2. Validasi Password == Confirm Password
            if (password != confirm) {
                etConfirmPassword.error = "Password tidak sama"
                Toast.makeText(this, "Konfirmasi password salah!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            // 3. Jika Berhasil
            Toast.makeText(this, "Halo $fullName, Pendaftaran Berhasil!", Toast.LENGTH_LONG).show()
        }
    }
}