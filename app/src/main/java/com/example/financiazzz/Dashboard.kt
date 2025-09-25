package com.example.financiazzz

import android.content.Intent
import android.os.Bundle
import android.text.InputType
import android.view.Gravity
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import com.google.android.material.card.MaterialCardView
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class Dashboard : AppCompatActivity() {

    private lateinit var tvBalance: TextView
    private var balanceActual: Double = 0.0 // inicia en cero

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_dashboard)

        val btnIngresos = findViewById<MaterialButton>(R.id.btnIngresos)
        val btnGastos = findViewById<MaterialButton>(R.id.btnGastos)
        val btnVerLibros: MaterialButton = findViewById(R.id.btnVerLibros)
        val btnVerPorcentaje: MaterialButton = findViewById(R.id.btnVerPorcentaje)

        tvBalance = findViewById(R.id.tvBalance)
        actualizarBalance()

        // Click en balance para abrir diálogo
        tvBalance.setOnClickListener {
            mostrarDialogoModificarBalance()
        }

        mostrarFragment(IngresosFragment())

        btnIngresos.setOnClickListener { mostrarFragment(IngresosFragment()) }
        btnGastos.setOnClickListener { mostrarFragment(GastosFragment()) }

        btnVerLibros.setOnClickListener {
            startActivity(Intent(this, Books::class.java))
        }

        btnVerPorcentaje.setOnClickListener {
            startActivity(Intent(this, Porcentaje::class.java))
        }
    }

    private fun actualizarBalance() {
        tvBalance.text = "$ %.2f".format(balanceActual)
    }

    private fun mostrarDialogoModificarBalance() {
        val builder = AlertDialog.Builder(this)
        builder.setTitle("Modificar Balance")

        // Contenedor principal
        val container = LinearLayout(this)
        container.orientation = LinearLayout.VERTICAL
        container.gravity = Gravity.CENTER
        container.setPadding(30, 30, 30, 30)

        // MaterialCardView redondo y profesional
        val card = MaterialCardView(this)
        val cardParams = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            LinearLayout.LayoutParams.WRAP_CONTENT
        )
        card.layoutParams = cardParams
        card.radius = 50f // redondeado total
        card.cardElevation = 20f
        card.setCardBackgroundColor(0xFFFFFFFF.toInt())
        card.setContentPadding(40, 40, 40, 40)
        card.strokeWidth = 4
        card.strokeColor = 0xFF3F51B5.toInt()

        // TextInputLayout para monto
        val inputLayout = TextInputLayout(this)
        inputLayout.boxBackgroundMode = TextInputLayout.BOX_BACKGROUND_FILLED
        inputLayout.boxBackgroundColor = 0xFFF5F5F5.toInt()
        inputLayout.setBoxCornerRadii(50f, 50f, 50f, 50f)

        val inputEditText = TextInputEditText(this)
        inputEditText.hint = "Ingresa la cantidad"
        inputEditText.inputType = InputType.TYPE_CLASS_NUMBER or InputType.TYPE_NUMBER_FLAG_DECIMAL
        inputEditText.textSize = 18f
        inputEditText.setTextColor(0xFF212121.toInt())
        inputEditText.gravity = Gravity.CENTER

        inputLayout.addView(inputEditText)
        card.addView(inputLayout)
        container.addView(card)
        builder.setView(container)

        // Botón Sumar
        builder.setPositiveButton("Sumar") { dialog, _ ->
            val texto = inputEditText.text.toString()
            if (texto.isNotEmpty()) {
                balanceActual += texto.toDouble()
                actualizarBalance()
            }
            dialog.dismiss()
        }

        // Botón Restar
        builder.setNeutralButton("Restar") { dialog, _ ->
            val texto = inputEditText.text.toString()
            if (texto.isNotEmpty()) {
                balanceActual -= texto.toDouble()
                if (balanceActual < 0) balanceActual = 0.0
                actualizarBalance()
            }
            dialog.dismiss()
        }

        // Botón Cancelar
        builder.setNegativeButton("Cancelar") { dialog, _ ->
            dialog.cancel()
        }

        builder.show()
    }

    private fun mostrarFragment(fragment: Fragment) {
        val fragmentManager: FragmentManager = supportFragmentManager
        val transaction = fragmentManager.beginTransaction()
        transaction.replace(R.id.contenedorFragmentDash, fragment)
        transaction.commit()
    }
}
