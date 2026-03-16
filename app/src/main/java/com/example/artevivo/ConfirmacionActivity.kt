package com.example.artevivo

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class ConfirmacionActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_confirmacion)

        val tvDatos = findViewById<TextView>(R.id.tvDatos)

        val nombre = intent.getStringExtra("nombre")
        val edad = intent.getStringExtra("edad")
        val correo = intent.getStringExtra("correo")
        val ciudad = intent.getStringExtra("ciudad")
        val taller = intent.getStringExtra("taller")

        tvDatos.text = """
            Nombre: $nombre
            Edad: $edad
            Correo: $correo
            Ciudad: $ciudad
            Taller seleccionado: $taller
        """.trimIndent()
    }
}