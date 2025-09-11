package com.example.financiazzz

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.appcompat.app.AppCompatActivity

class Dashboard : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_dashboard)

        val btnVerLibros: Button = findViewById(R.id.btnVerLibros)
        val btnVerPorcentaje: Button = findViewById(R.id.btnVerPorcentaje)

        btnVerLibros.setOnClickListener {
            val intent = Intent(this, Books::class.java)
            startActivity(intent)
        }

        btnVerPorcentaje.setOnClickListener {
            val intent = Intent(this, Porcentaje::class.java) // Asegúrate de tener Porcentaje.kt
            startActivity(intent)
        }
    }
}
