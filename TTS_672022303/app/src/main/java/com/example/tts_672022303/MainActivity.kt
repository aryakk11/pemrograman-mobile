package com.example.tts_672022303

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.tts_672022303.model.Question

class MainActivity : AppCompatActivity() {

    companion object {
        val questions = listOf(
            Question(
                "Kapan negara Indonesia merdeka?",
                listOf("17 agustus 1945", "12 agustus 1945", "1 mei 1945", "21 April 1945"),
                "17 agustus 1945"
            ),
            Question(
                "Ibu kota negara Indonesia adalah?",
                listOf("jakarta", "kalimantan", "salatiga", "bandung"),
                "jakarta"
            ),
            Question(
                "Makanan khas Salatiga adalah?",
                listOf("enting - enting gepuk", "pempek", "siomay", "kerak telur"),
                "enting - enting gepuk"
            )
        )
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)
    }
}
