package com.example.financiazzz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Books : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_books)

        // Referencia al botón Volver
        val btnVolver: Button = findViewById(R.id.btnVolver)

        // Acción al presionar el botón
        btnVolver.setOnClickListener {
            val intent = Intent(this, Dashboard::class.java) // Cambia Dashboard si tu actividad tiene otro nombre
            startActivity(intent)
            finish() // cierra Books para que no quede en el stack
        }
    }
}
